package com.dongnesari.comm.util;

import java.io.IOException;

import com.dongnesari.comm.file.service.FileServiceImpl;
import com.dongnesari.comm.file.service.IFileService;

import jakarta.servlet.ServletException;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/image/view")
public class ImageViewServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    private IFileService fileService = FileServiceImpl.getInstance();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String picOrderStr = req.getParameter("picOrder");
        if (picOrderStr == null) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        try {
            int picOrder = Integer.parseInt(picOrderStr);
            byte[] imageData = fileService.getImageDataByPicOrder(picOrder); // DB에서 BLOB 읽기

            if (imageData == null || imageData.length == 0) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }

            resp.setContentType("image/jpeg");  // 이미지 타입에 맞게 변경 필요 (jpg/png 등)
            resp.setContentLength(imageData.length);

            ServletOutputStream out = resp.getOutputStream();
            out.write(imageData);
            out.flush();

        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
        } catch (Exception e) {
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }
}
