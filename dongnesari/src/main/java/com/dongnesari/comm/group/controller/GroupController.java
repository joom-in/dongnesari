package com.dongnesari.comm.group.controller;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.dongnesari.comm.common.exception.그룹예외;
import com.dongnesari.comm.file.dto.PicBundleDTO;
import com.dongnesari.comm.file.service.FileServiceImpl;
import com.dongnesari.comm.file.service.IFileService;
import com.dongnesari.comm.group.dto.GroupCommentDTO;
import com.dongnesari.comm.group.dto.GroupMemberDTO;
import com.dongnesari.comm.group.dto.GroupPostDTO;
import com.dongnesari.comm.group.dto.GroupScheduleDTO;
import com.dongnesari.comm.group.dto.GroupSummaryDTO;
import com.dongnesari.comm.group.dto.base.GroupBaseDTO;
import com.dongnesari.comm.group.dto.base.GroupCreateDTO;
import com.dongnesari.comm.group.dto.detail.GroupDetailDTO;
import com.dongnesari.comm.group.dto.filter.CategoryDTO;
import com.dongnesari.comm.group.dto.filter.GroupFilterDTO;
import com.dongnesari.comm.group.service.GroupService;
import com.dongnesari.comm.group.vo.GroupAlbumPhotoVO;
import com.dongnesari.comm.group.vo.GroupCommentVO;
import com.dongnesari.comm.group.vo.GroupPostVO;
import com.dongnesari.comm.member.dto.SessionDTO;
import com.dongnesari.comm.util.ServletUtil;
import com.dongnesari.comm.util.하드코딩방지.어트리븉;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;

@WebServlet("/group/*")
@MultipartConfig(fileSizeThreshold = 1024 * 1024, maxFileSize = 5 * 1024 * 1024, maxRequestSize = 10 * 1024 * 1024)
public class GroupController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Logger logger = LogManager.getLogger(GroupController.class);
    private final GroupService service = GroupService.getInstance();

    // DTO 바인딩 메소드
    private GroupBaseDTO bindDto(HttpServletRequest req) {
        GroupBaseDTO dto = new GroupBaseDTO();
        dto.setName(req.getParameter("name"));
        dto.setCategory(req.getParameter("category"));
        dto.setDescription(req.getParameter("description"));
        return dto;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getPathInfo();
        logger.info("GET Action: {}, query: {}", action, req.getQueryString());

        try {
            switch (action) {
                case "/list":
                    handleList(req, resp);
                    break;
                case "/info":
                    handleInfo(req, resp);
                    break;
                case "/create":
                    handleCreateGet(req, resp);
                    break;
                case "/members":
                    handleMembers(req, resp);
                    break;
                case "/join":
                    handleJoinGet(req, resp);
                    break;
                case "/leave":
                    handleLeaveGet(req, resp);
                    break;
                case "/posts/list":
                    handlePostList(req, resp);
                    break;
                case "/posts/view":
                    handlePostView(req, resp);
                    break;
                case "/posts/create":
                    handlePostCreateGet(req, resp);
                    break;
                case "/schedules/list":
                    handleScheduleList(req, resp);
                    break;
                case "/album/list":
                    handleAlbumList(req, resp);
                    break;
                case "/comments/list":
                    handleCommentList(req, resp);
                    break;         
                case "/edit":
                    handleEditGet(req, resp);
                    break;
                case "/album/upload":
                    handleAlbumUploadGet(req, resp);
                    break;
                default:
                    resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (그룹예외 e) {
            logger.error("오류 발생: {}", e.getMessage(), e);
            ServletUtil.throwToErrorPage(e.getMessage(), req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getPathInfo();
        logger.info("POST Action: {}", action);

        HttpSession session = req.getSession(false);
        SessionDTO loginUser = session == null ? null : (SessionDTO) session.getAttribute(어트리븉.로그인데이터.get());
        if (loginUser == null || loginUser.getMemId() == null) {
            ServletUtil.returnToBackPageWithMsg("로그인이 필요한 서비스입니다.", req, resp);
            return;
        }

        try {
            switch (action) {
                case "/create":
                    handleCreatePost(req, resp);
                    break;
                case "/join":
                    service.joinGroup(req.getParameter("groupId"), loginUser.getMemId(), "MEMBER");
                    resp.sendRedirect(req.getContextPath() + "/group/info?groupId=" + req.getParameter("groupId"));
                    break;
                case "/leave":
                    service.leaveGroup(req.getParameter("groupId"), loginUser.getMemId());
                    resp.sendRedirect(req.getContextPath() + "/group/info?groupId=" + req.getParameter("groupId"));
                    break;
                case "/posts/create":
                    handlePostCreatePost(req, resp);
                    break;
                case "/schedules/create":
                    handleScheduleCreatePost(req, resp);
                    break;
                case "/album/upload":
                    handleAlbumUploadPost(req, resp);
                    break;
                case "/comments/create":
                    handleCommentCreatePost(req, resp);
                    break;
                case "/edit":
                    handleEditPost(req, resp);
                    break;
                default:
                    resp.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
            }
        } catch (그룹예외 e) {
            logger.error("오류 발생: {}", e.getMessage(), e);
            ServletUtil.throwToErrorPage(e.getMessage(), req, resp);
        }
    }

    /** 그룹 리스트 */
    private void handleList(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        GroupFilterDTO filter = new GroupFilterDTO(req.getParameter("category"));
        List<GroupSummaryDTO> groups = service.getGroupSummaries(filter);
        List<CategoryDTO> categories = service.getAllCategories();
        req.setAttribute("groups", groups);
        req.setAttribute("categories", categories);
        req.getRequestDispatcher("/WEB-INF/views/group/list.jsp").forward(req, resp);
    }

    /** 그룹 상세 */
    private void handleInfo(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String gid = req.getParameter("groupId");
        if (gid == null || gid.isBlank()) {
            ServletUtil.throwToErrorPage("잘못된 그룹 ID입니다.", req, resp);
            return;
        }

        // 1) 그룹 기본 상세 정보
        GroupDetailDTO detail = service.getGroupDetail(gid);
        req.setAttribute("detail", detail);

        // 로그인 정보
        HttpSession session = req.getSession(false);
        SessionDTO loginUser = session != null
            ? (SessionDTO) session.getAttribute(어트리븉.로그인데이터.get())
            : null;
        req.setAttribute("loginUser", loginUser);

        // 가입 상태 (MEMBER, PENDING, 또는 null)
        String membershipStatus = service.getMembershipStatus(
            gid,
            loginUser != null ? loginUser.getMemId() : null
        );
        req.setAttribute("membershipStatus", membershipStatus);

        // 2) 앨범 URL 리스트
        Integer bundleId = detail.getPicBundleId();
        List<String> albumUrls = bundleId == null
            ? Collections.emptyList()
            : FileServiceImpl.getInstance().getImageUrlsByBundle(bundleId);
        req.setAttribute("albumUrls", albumUrls);

        // 3) 나머지 리스트들
        List<GroupMemberDTO> members = service.getMembers(gid);
        req.setAttribute("members", members);

        List<GroupScheduleDTO> schedules = service.getSchedulesByGroupId(gid);
        req.setAttribute("schedules", schedules);

        // 게시글
        List<GroupPostVO> posts = service.getPostsByGroupId(gid);
        req.setAttribute("posts", posts);

        // 전체 게시글 수
        int postCount = service.countPostsByGroupId(gid);
        req.setAttribute("postCount", postCount);


        String currentCat = req.getParameter("cat");
        req.setAttribute("currentCat", currentCat);

        // (필요시) 페이징 HTML
        String pagingHtml = service.makePagingHtml(gid, currentCat, req.getParameter("page"));
        req.setAttribute("pagingHtml", pagingHtml);

        // JSP 포워드
        req.getRequestDispatcher("/WEB-INF/views/group/info.jsp")
           .forward(req, resp);
    }

    /** 멤버 JSON */
    private void handleMembers(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, 그룹예외 {
        List<GroupMemberDTO> list = service.getMembers(req.getParameter("groupId"));
        resp.setContentType("application/json;charset=UTF-8");
        resp.getWriter().write(new com.google.gson.Gson().toJson(list));
    }

    /** 가입(redirect) */
    private void handleJoinGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {
        HttpSession session = req.getSession(false);
        SessionDTO user = null;
        if (session != null) {
            user = (SessionDTO) session.getAttribute(어트리븉.로그인데이터.get());
        }

        // 1) 로그인 여부 확인
        if (user == null) {
            // 로그인 페이지로 리다이렉트 (원래 요청 경로는 파라미터로 넘겨줘도 좋습니다)
            resp.sendRedirect(req.getContextPath() + "/member/login");
            return;
        }

        // 2) 로그인 돼 있으면 가입 처리
        service.joinGroup(
            req.getParameter("groupId"),
            user.getMemId(),
            "MEMBER"
        );

        // 3) 가입 후 그룹 정보 페이지로
        resp.sendRedirect(
            req.getContextPath() + "/group/info?groupId=" + req.getParameter("groupId")
        );
    }

    /** 탈퇴(redirect) */
    private void handleLeaveGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {
        service.leaveGroup(req.getParameter("groupId"),
                           ((SessionDTO)req.getSession(false)
                                         .getAttribute(어트리븉.로그인데이터.get()))
                                         .getMemId());
        resp.sendRedirect(req.getContextPath()
                         + "/group/info?groupId=" + req.getParameter("groupId"));
    }

    /** 생성 폼 */
    private void handleCreateGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("categories", service.getAllCategories());
        req.getRequestDispatcher("/WEB-INF/views/group/create.jsp").forward(req, resp);
    }

    /** 생성 처리 */
    private void handleCreatePost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        
        // 1. 세션 및 파라미터 바인딩 (기존과 동일)
        SessionDTO user = (SessionDTO) req.getSession().getAttribute(어트리븉.로그인데이터.get());
        GroupCreateDTO dto = new GroupCreateDTO();
        dto.setName(req.getParameter("name"));
        dto.setCategory(req.getParameter("category"));
        dto.setDescription(req.getParameter("description"));
        dto.setLeaderId(user.getMemId());

        // 2. 모임 생성 및 개설자 멤버 추가 (기존과 동일)
        String newGroupId = service.createGroup(dto);

        // 3. 썸네일 처리 로직 (가장 중요)
        Part thumb = req.getPart("thumbnail");
        if (thumb != null && thumb.getSize() > 0) {
            try {
                // 파일 서비스 인스턴스 가져오기
                IFileService fileService = FileServiceImpl.getInstance();
                
                // 새로운 bundleId 발급 및 DB에 pic_bundle 등록
                int bundleId = fileService.getNextPicBundleId();
                fileService.insertPicBundle(new PicBundleDTO(bundleId));

                // 실제 파일 저장 및 picture/picture_private 테이블에 insert
                fileService.uploadFiles(req, bundleId);

                // ★★★ 생성된 모임에 pic_bundle_id를 업데이트하는 서비스 호출 ★★★
                // 이 코드가 GROUPS 테이블의 PIC_BUNDLE_ID를 채워주는 핵심입니다.
                service.updateGroupPicBundle(newGroupId, bundleId);

            } catch (Exception e) {
                e.printStackTrace();
                // 에러 처리 로직
                ServletUtil.throwToErrorPage("썸네일 업로드 중 오류가 발생했습니다.", req, resp);
                return;
            }
        }

        // 4. 목록 페이지로 리다이렉트 (기존과 동일)
        resp.sendRedirect(req.getContextPath() + "/group/list");
    }
    /** 게시글 목록 */
    private void handlePostList(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String gid = req.getParameter("groupId");
        req.setAttribute("posts",   service.getPostsByGroupId(gid));
        req.setAttribute("groupId", gid);
        req.getRequestDispatcher("/WEB-INF/views/group/postList.jsp")
           .forward(req, resp);
    }

    /** 게시글 상세 */
 // GroupController.java 파일 내 handlePostView 메서드
    private void handlePostView(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
    	String groupId = req.getParameter("groupId");
        String postId  = req.getParameter("postId");
        if (groupId == null || postId == null) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }
        
        HttpSession session = req.getSession(false);
        SessionDTO loginUser = null;
        if (session != null) {
            // 여기에 로그인 시 세션에 올려둔 키를 정확히 써주세요
            loginUser = (SessionDTO) session.getAttribute("loginUser");
        }
        // JSP 에서는 ${loginUserId} 만 쓰면 되도록 편의 속성으로 올려주기
        if (loginUser != null) {
            req.setAttribute("loginUserId", loginUser.getMemId());
        }

        // 1) 게시글 조회
        GroupPostDTO post = service.getPostById(postId);
        if (post == null) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        // 2) 댓글 조회
        List<GroupCommentVO> commentList = service.getCommentsByPostId(postId);

        // 3) 이미지 URL 조회
        List<String> imageList = Collections.emptyList();
        Integer bundleId = post.getPicBundleId();
        if (bundleId != null && bundleId > 0) {
            imageList = FileServiceImpl.getInstance()
                         .getImageUrlsByBundle(bundleId);
        }

        // 4) 날짜 포맷팅을 위한 코드 수정 (오류 유발 코드 제거)
        // post.getCreatedAt()은 이미 java.util.Date 타입이므로 추가 변환이 필요 없습니다.
        // Date createdDate = Date.from(post.getCreatedAt().atZone(ZoneId.systemDefault()).toInstant()); // 이 줄을 삭제하거나 주석 처리

        // 5) JSP로 전달
        req.setAttribute("post",         post);
        req.setAttribute("createdDate",  post.getCreatedAt()); // ★★★ post.getCreatedAt() (java.util.Date)를 직접 사용 ★★★
        req.setAttribute("commentList",  commentList);
        req.setAttribute("imageList",    imageList);
        req.setAttribute("groupId",      groupId);
        req.setAttribute("postId",       postId);

        req.getRequestDispatcher("/WEB-INF/views/group/postView.jsp")
           .forward(req, resp);
    }

    /** 게시글 작성 폼 */
    private void handlePostCreateGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("groupId", req.getParameter("groupId"));
        req.getRequestDispatcher("/WEB-INF/views/group/postCreateForm.jsp")
           .forward(req, resp);
    }

    private void handlePostCreatePost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // (1) 파일 서비스 인스턴스
        IFileService fileService = FileServiceImpl.getInstance();

        // (2) 번들 ID 발급 및 pic_bundle 등록
        int bundleId = fileService.getNextPicBundleId();
        PicBundleDTO b = new PicBundleDTO();
        b.setPicBundleId(bundleId);
        fileService.insertPicBundle(b);

        // (3) 실제 파일 업로드
        List<String> saved = null;
        try {
            saved = fileService.uploadFiles(req, bundleId);
        } catch (Exception e) {
            throw new ServletException("파일 업로드 실패", e);
        }

        // (4) 게시글 DTO 바인딩
        GroupPostDTO post = new GroupPostDTO();
        post.setGroupId(req.getParameter("groupId"));
        SessionDTO loginUser = (SessionDTO) req.getSession(false)
            .getAttribute(어트리븉.로그인데이터.get());
        post.setAuthorId(loginUser.getMemId());

        // ★ 제목(title) 파라미터 바인딩
        post.setTitle(req.getParameter("title"));

        post.setContent(req.getParameter("content"));
        post.setPicBundleId(bundleId);

        // (5) DB에 저장
        service.createPost(post);

     // ★★★ 모임 상세 페이지로 리다이렉트 하도록 주소 변경 ★★★
        resp.sendRedirect(
          req.getContextPath()
          + "/group/info?groupId=" // <-- '모임 상세' 페이지로 이동하도록 수정
          + req.getParameter("groupId")
        );
    }

    /** 일정 목록 */
    private void handleScheduleList(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String gid = req.getParameter("groupId");
        req.setAttribute("schedules", service.getSchedulesByGroupId(gid));
        req.setAttribute("groupId", gid);
        req.getRequestDispatcher("/WEB-INF/views/group/scheduleList.jsp")
           .forward(req, resp);
    }

    /** 일정 등록 */
    private void handleScheduleCreatePost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        GroupScheduleDTO dto = new GroupScheduleDTO();
        dto.setGroupId(req.getParameter("groupId"));
        dto.setTitle(req.getParameter("title"));
        // ISO-8601 파싱 예시
        dto.setStartTime(LocalDateTime.parse(req.getParameter("startTime")));
        dto.setEndTime(LocalDateTime.parse(req.getParameter("endTime")));
        dto.setLocation(req.getParameter("location"));
        dto.setCapacity(Integer.parseInt(req.getParameter("capacity")));
        service.createSchedule(dto);
        resp.sendRedirect(req.getContextPath()
                         + "/group/schedules/list?groupId="
                         + req.getParameter("groupId"));
    }
    
    /** 앨범 업로드 폼을 보여주는 메서드 (GET) */
    private void handleAlbumUploadGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // URL의 groupId 파라미터를 받아서 JSP로 넘겨줍니다.
        req.setAttribute("groupId", req.getParameter("groupId"));
        req.getRequestDispatcher("/WEB-INF/views/group/albumUploadForm.jsp").forward(req, resp);
    }

 // 앨범 목록
    private void handleAlbumList(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String groupId = req.getParameter("groupId");
        
        // 서비스에서 앨범 사진 목록을 가져옵니다. 
        // 각 photo 객체에는 picOrder, uploaderId, description 등이 포함되어야 합니다.
        List<GroupAlbumPhotoVO> albumList = service.getAlbumPhotosByGroupId(groupId); 

        // JSP에 데이터 전달
        req.setAttribute("albumList", albumList);
        req.setAttribute("groupId", groupId);

        req.getRequestDispatcher("/WEB-INF/views/group/albumList.jsp").forward(req, resp);
    }

    /** 앨범 업로드를 처리하는 메서드 (POST) */
    private void handleAlbumUploadPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        
        String groupId = req.getParameter("groupId");

        try {
            // 파일 서비스 인스턴스 가져오기
            IFileService fileService = FileServiceImpl.getInstance();
            
            // 새로운 bundleId 발급 및 DB에 pic_bundle 등록
            int bundleId = fileService.getNextPicBundleId();
            fileService.insertPicBundle(new PicBundleDTO(bundleId));

            // 실제 파일 저장 및 picture/picture_private 테이블에 insert
            fileService.uploadFiles(req, bundleId);

            // ★★★ 그룹의 앨범용 pic_bundle_id를 업데이트 ★★★
            // 이 부분은 그룹의 대표 썸네일이 아닌, 앨범 게시물 자체의 사진 묶음을 의미합니다.
            // 필요에 따라 별도의 테이블(예: GROUP_ALBUM)에 저장할 수도 있습니다.
            // 여기서는 간단하게 그룹의 pic_bundle_id를 업데이트하는 것으로 가정합니다.
           // service.updateGroupPicBundle(groupId, bundleId);

        } catch (Exception e) {
            e.printStackTrace();
            ServletUtil.throwToErrorPage("앨범 업로드 중 오류가 발생했습니다.", req, resp);
            return;
        }

        // 업로드 완료 후, 모임 상세 페이지로 리다이렉트
        resp.sendRedirect(req.getContextPath() + "/group/info?groupId=" + groupId);
    }

    /** 댓글 목록 */
    private void handleCommentList(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String pid = req.getParameter("postId");
        req.setAttribute("comments", service.getCommentsByPostId(pid));
        req.setAttribute("postId", pid);
        req.getRequestDispatcher("/WEB-INF/views/group/commentList.jsp")
           .forward(req, resp);
    }

    private void handleCommentCreatePost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String groupId = req.getParameter("groupId");
        String postId  = req.getParameter("postId");

        GroupCommentDTO dto = new GroupCommentDTO();
        dto.setPostId(postId);
        dto.setContent(req.getParameter("content"));
        dto.setAuthorId(((SessionDTO)req.getSession(false)
                                         .getAttribute(어트리븉.로그인데이터.get()))
                                         .getMemId());
        service.createComment(dto);

        // ← 여기서 댓글만 보여주는 list가 아니라, 다시 포스트 상세 페이지로 리다이렉트
        resp.sendRedirect(req.getContextPath()
                         + "/group/posts/view?groupId="
                         + groupId
                         + "&postId=" + postId);
    }
    
    /** 모임 수정 폼 */
    private void handleEditGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException, 그룹예외 {
        String gid = req.getParameter("groupId");
        if (gid == null || gid.isBlank()) {
            ServletUtil.throwToErrorPage("잘못된 그룹 ID입니다.", req, resp);
            return;
        }

        // 1) 기존 그룹 정보 로드
        GroupDetailDTO detail = service.getGroupDetail(gid);
        req.setAttribute("detail", detail);

        // 2) 카테고리 목록
        List<CategoryDTO> categories = service.getAllCategories();
        req.setAttribute("categories", categories);

        // 3) 수정 폼 JSP 로 포워드
        req.getRequestDispatcher("/WEB-INF/views/group/edit.jsp")
           .forward(req, resp);
    }
    
    /** 모임 수정 처리 */
    private void handleEditPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException, 그룹예외 {
        String gid = req.getParameter("groupId");
        if (gid == null || gid.isBlank()) {
            ServletUtil.throwToErrorPage("잘못된 그룹 ID입니다.", req, resp);
            return;
        }

        // DTO 바인딩
        GroupBaseDTO dto = bindDto(req);
        dto.setId(gid);

        // ★★★ 업로드된 썸네일 파일 정보를 가져옵니다. ★★★
        Part thumb = req.getPart("thumbnail");

        // ★★★ 서비스 호출 시 썸네일 파일(Part)도 함께 전달합니다. ★★★
        service.updateGroup(dto, thumb, req.getServletContext());

        // 수정 완료 후 상세 페이지로 리다이렉트
        resp.sendRedirect(req.getContextPath() + "/group/info?groupId=" + gid);
    }
}