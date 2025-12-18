package com.dongnesari.comm.file.controller;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.dongnesari.comm.file.dto.PicBundleDTO;
import com.dongnesari.comm.file.service.FileServiceImpl;
import com.dongnesari.comm.file.service.IFileService;
import com.google.gson.Gson;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/file/*")
@MultipartConfig
public class FileController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private IFileService fileService = FileServiceImpl.getInstance();

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String action = request.getPathInfo();

		switch (action) {
		case "/form":
			request.getRequestDispatcher("/WEB-INF/views/common/file/fileUpload.jsp").forward(request, response);
			break;
		case "/list":
            handleGetImageList(request, response);
            break;
		default:
			response.sendError(HttpServletResponse.SC_NOT_FOUND);
		}
	}
	
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String action = request.getPathInfo();
		
		switch (action) {
		case "/upload":
			//이미지 업로드 처리
			handleUpload(request, response);
			break;
		default:
			response.sendError(HttpServletResponse.SC_NOT_FOUND);
		}
	}

	/**
	 * 파일 업로드 처리
	 * - pic_bundle_id 시퀀스 미리 뽑고, pic_bundle 테이블에 insert
	 * - 각 파일은 picture 테이블에 저장
	 * - 저장된 파일명과 pic_bundle_id를 JSON 응답으로 반환
	 */
	private void handleUpload(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		try {
			int bundleId = fileService.getNextPicBundleId();     //번들 ID 시퀀스 미리 발급
			PicBundleDTO bundleDTO = new PicBundleDTO();         // 1. 비어있는 DTO 객체 만듦
			bundleDTO.setPicBundleId(bundleId);                  // 2. 거기에 bundleId 값을 넣음
			fileService.insertPicBundle(bundleDTO);              // 3. 서비스에 넘김

			List<String> fileNames = fileService.uploadFiles(req, bundleId);

			//클라이언트에 응답할 JSON 구성
			Map<String, Object> result = new HashMap<>();
			result.put("fileNames", fileNames);                  //저장된 파일명 리스트
			result.put("picBundleId", bundleId);                 //해당 묶음 ID

			res.setContentType("application/json;charset=UTF-8");
			res.getWriter().write(new Gson().toJson(result));

		} catch (Exception e) {
			e.printStackTrace();
			res.setStatus(500);
			res.setContentType("application/json;charset=UTF-8");
			res.getWriter().write("{\"error\": \"" + e.getMessage() + "\"}");
		}
	}
	
	/**
	 * 업로드된 이미지 목록을 반환하는 메서드
	 * - 클라이언트가 picBundleId로 요청하면, 해당 묶음에 포함된 이미지 URL 목록을 JSON으로 응답
	 */
	private void handleGetImageList(HttpServletRequest req, HttpServletResponse res)
	        throws ServletException, IOException {
	    String strBundleId = req.getParameter("picBundleId");

	    if (strBundleId == null || strBundleId.trim().isEmpty()) {
	        res.setStatus(HttpServletResponse.SC_BAD_REQUEST);
	        res.setContentType("application/json;charset=UTF-8");
	        res.getWriter().write("{\"error\": \"picBundleId는 필수입니다.\"}");
	        return;
	    }

	    try {
	        int bundleId = Integer.parseInt(strBundleId);
	        List<String> imageUrls = fileService.getImageUrlsByBundle(bundleId);  // 서비스에서 URL 목록 받기

	        Map<String, Object> result = new HashMap<>();
	        result.put("imageUrls", imageUrls);

	        res.setContentType("application/json;charset=UTF-8");
	        res.getWriter().write(new Gson().toJson(result));

	    } catch (NumberFormatException e) {
	        res.setStatus(HttpServletResponse.SC_BAD_REQUEST);
	        res.setContentType("application/json;charset=UTF-8");
	        res.getWriter().write("{\"error\": \"picBundleId는 숫자여야 합니다.\"}");
	    } catch (Exception e) {
	        res.setStatus(500);
	        res.setContentType("application/json;charset=UTF-8");
	        res.getWriter().write("{\"error\": \"" + e.getMessage() + "\"}");
	    }
	}
}
