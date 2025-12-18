package com.dongnesari.comm.group.service;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;

import com.dongnesari.comm.common.exception.그룹예외;
import com.dongnesari.comm.common.exception.그룹예외.그룹예외원인;
import com.dongnesari.comm.file.service.FileServiceImpl;
import com.dongnesari.comm.group.dao.GroupAlbumPhotoDAO;
import com.dongnesari.comm.group.dao.GroupDAO;
import com.dongnesari.comm.group.dto.GroupCommentDTO;
import com.dongnesari.comm.group.dto.GroupDTO;
import com.dongnesari.comm.group.dto.GroupMemberDTO;
import com.dongnesari.comm.group.dto.GroupPostDTO;
import com.dongnesari.comm.group.dto.GroupScheduleDTO;
import com.dongnesari.comm.group.dto.GroupSummaryDTO;
import com.dongnesari.comm.group.dto.base.GroupBaseDTO;
import com.dongnesari.comm.group.dto.base.GroupCreateDTO;
import com.dongnesari.comm.group.dto.detail.GroupDetailDTO;
import com.dongnesari.comm.group.dto.filter.CategoryDTO;
import com.dongnesari.comm.group.dto.filter.GroupFilterDTO;
import com.dongnesari.comm.group.dto.summary.MemberSummaryDTO;
import com.dongnesari.comm.group.vo.GroupAlbumPhotoVO;
import com.dongnesari.comm.group.vo.GroupCommentVO;
import com.dongnesari.comm.group.vo.GroupPostVO;
import com.dongnesari.comm.member.dao.MemberDAO;
import com.dongnesari.comm.util.MybatisUtil;

import jakarta.servlet.ServletContext;
import jakarta.servlet.http.Part;

public class GroupService {
    private static final GroupService INSTANCE = new GroupService();
    public static GroupService getInstance() { return INSTANCE; }
    private GroupService() {}

    /** 1) 그룹 리스트 조회 */
    public List<GroupSummaryDTO> getGroupSummaries(GroupFilterDTO filter) {
        try (SqlSession s = MybatisUtil.getSqlSession()) {
            return s.getMapper(GroupDAO.class).selectGroupSummaries(filter);
        }
    }

    /** 2) 그룹 상세 조회 */
    public GroupDetailDTO getGroupDetail(String groupId) {
        try (SqlSession s = MybatisUtil.getSqlSession()) {
            GroupDetailDTO dto = s.getMapper(GroupDAO.class).selectGroupDetail(groupId);
            if (dto == null) throw new 그룹예외(그룹예외원인.모임없음);
            return dto;
        }
    }

    /** 3) 그룹 생성 */
    public String createGroup(GroupCreateDTO in) {
        try (SqlSession s = MybatisUtil.getSqlSession()) {
            
            // 1. 모임 DTO 준비
            GroupDTO dto = new GroupDTO();
            dto.setName(in.getName());
            dto.setCategory(in.getCategory());
            dto.setDescription(in.getDescription());
            dto.setLeaderId(in.getLeaderId());
            
            // 2. 모임 생성
            int groupResult = s.getMapper(GroupDAO.class).insertGroup(dto);
            if (groupResult == 0) {
                throw new 그룹예외(그룹예외원인.생성실패);
            }

            // ★★★ 3. 개설자를 멤버로 추가하는 로직 (수정된 부분) ★★★
            // Map을 사용하는 대신, DAO 메서드가 요구하는 파라미터를 순서대로 직접 전달합니다.
            int memberResult = s.getMapper(GroupDAO.class).insertGroupMember(
                dto.getGroupId(),  // 첫 번째 파라미터: groupId (String)
                dto.getLeaderId(), // 두 번째 파라미터: memberId (String)
                "LEADER"           // 세 번째 파라미터: role (String)
            );
            if (memberResult == 0) {
                throw new 그룹예외(그룹예외원인.생성실패);
            }
            
            // 4. 모든 작업이 성공했을 때만 최종적으로 commit
            s.commit();
            
            // 5. 생성된 모임 ID 반환
            return dto.getGroupId();
        }
    }
    
    public void updateGroupPicBundle(String groupId, int picBundleId) {
        try (SqlSession s = MybatisUtil.getSqlSession()) {
            Map<String, Object> params = new HashMap<>();
            params.put("groupId", groupId);
            params.put("picBundleId", picBundleId);
            s.getMapper(GroupDAO.class).updateGroupPicBundle(params);
            s.commit();
        }
    }
    
    public void updateGroup(GroupBaseDTO in, Part thumbnail, ServletContext context) {
        if (in.getId() == null || in.getId().isBlank()) {
            throw new 그룹예외(그룹예외원인.수정실패);
        }
        SqlSession s = MybatisUtil.getSqlSession();
        try {
            // ★★★ DAO에 전달하기 전에 GroupBaseDTO를 GroupDTO로 변환합니다 ★★★
            GroupDTO dtoToUpdate = new GroupDTO();
            dtoToUpdate.setGroupId(in.getId());
            dtoToUpdate.setName(in.getName());
            dtoToUpdate.setCategory(in.getCategory());
            dtoToUpdate.setDescription(in.getDescription());

            // 1. 기본 정보 업데이트 (변환된 dtoToUpdate 객체를 전달)
            s.getMapper(GroupDAO.class).updateGroup(dtoToUpdate);

            // 2. 새로운 썸네일 파일이 있다면 저장하고, DB 경로를 업데이트합니다.
            if (thumbnail != null && thumbnail.getSize() > 0) {
                String webPath = saveThumbnail(thumbnail, in.getId(), context);
                
                Map<String, Object> params = new HashMap<>();
                params.put("groupId", in.getId());
                params.put("webPath", webPath);
                s.getMapper(GroupDAO.class).updateGroupThumbnail(params);
            }
            
            s.commit();
        } catch (Exception e) {
            s.rollback();
            throw new 그룹예외(그룹예외원인.수정실패, e);
        } finally {
            s.close();
        }
    }

    // 파일 저장을 위한 private 헬퍼 메서드 (GroupService 클래스 내부에 있어야 함)
    private String saveThumbnail(Part thumb, String groupId, ServletContext context) throws IOException {
        String origName = Paths.get(thumb.getSubmittedFileName()).getFileName().toString();
        String ext = origName.substring(origName.lastIndexOf("."));
        String filename = groupId + ext;
        
        // 웹에서 접근 가능한 경로
        String webPath = "/resources/img/group/" + groupId + "/" + filename;
        // 서버의 실제 디스크 경로
        String realPath = context.getRealPath("/resources/img/group/" + groupId);
        
        File dir = new File(realPath);
        if (!dir.exists()) dir.mkdirs();
        
        File dest = new File(dir, filename);
        try (InputStream in = thumb.getInputStream();
             FileOutputStream out = new FileOutputStream(dest)) {
            in.transferTo(out);
        }
        
        return webPath;
    }

    /** 5) 그룹 삭제 */
    public void removeGroup(String groupId) {
        try (SqlSession s = MybatisUtil.getSqlSession()) {
            int n = s.getMapper(GroupDAO.class).deleteGroup(groupId);
            if (n == 0) throw new 그룹예외(그룹예외원인.삭제실패);
            s.commit();
        }
    }

    /** 6) 썸네일 업데이트 */
    public void updateThumbnailPath(String groupId, String webPath) {
        try (SqlSession s = MybatisUtil.getSqlSession()) {
            s.getMapper(GroupDAO.class).updateGroupThumbnail(groupId, webPath);
            s.commit();
        }
    }

    /** 7) 카테고리 목록 */
    public List<CategoryDTO> getAllCategories() {
        try (SqlSession s = MybatisUtil.getSqlSession()) {
            return s.getMapper(GroupDAO.class).selectAllCategories();
        }
    }

    /** 8) 멤버 리스트 */
    public List<GroupMemberDTO> getMembers(String groupId) {
        try (SqlSession s = MybatisUtil.getSqlSession()) {
            return s.getMapper(GroupDAO.class).selectMembersByGroupId(groupId);
        }
    }

    /** 9) 멤버 가입 */
    public void joinGroup(String groupId, String memberId, String role) {
        try (SqlSession s = MybatisUtil.getSqlSession()) {
            int n = s.getMapper(GroupDAO.class).insertGroupMember(groupId, memberId, role);
            if (n == 0) throw new 그룹예외(그룹예외원인.가입실패);
            s.commit();
        }
    }

    /** 10) 멤버 탈퇴 */
    public void leaveGroup(String groupId, String memberId) {
        try (SqlSession s = MybatisUtil.getSqlSession()) {
            int n = s.getMapper(GroupDAO.class).deleteGroupMember(groupId, memberId);
            if (n == 0) throw new 그룹예외(그룹예외원인.탈퇴실패);
            s.commit();
        }
    }

    /** 11) 내 가입 상태 조회 */
    public String getMembershipStatus(String groupId, String memberId) {
        if (memberId == null) return null;
        try (SqlSession s = MybatisUtil.getSqlSession()) {
            return s.getMapper(GroupDAO.class)
                    .selectMembershipStatus(groupId, memberId);
        }
    }

    /** 12) 일정 리스트 */
    public List<GroupScheduleDTO> getSchedulesByGroupId(String groupId) {
        try (SqlSession s = MybatisUtil.getSqlSession()) {
            return s.getMapper(GroupDAO.class).selectSchedulesByGroupId(groupId);
        }
    }

    /** 13) 일정 등록 */
    public void createSchedule(GroupScheduleDTO dto) {
        try (SqlSession s = MybatisUtil.getSqlSession()) {
            int n = s.getMapper(GroupDAO.class).insertSchedule(dto);
            if (n == 0) throw new 그룹예외(그룹예외원인.일정등록실패);
            s.commit();
        }
    }

    /** 14) 일정 삭제 */
    public void removeSchedule(String scheduleId) {
        try (SqlSession s = MybatisUtil.getSqlSession()) {
            int n = s.getMapper(GroupDAO.class).deleteSchedule(scheduleId);
            if (n == 0) throw new 그룹예외(그룹예외원인.일정삭제실패);
            s.commit();
        }
    }

    /** 15) 게시글 리스트 (VO) */
    public List<GroupPostVO> getPostsByGroupId(String groupId) {
        try (SqlSession s = MybatisUtil.getSqlSession()) {
            return s.getMapper(GroupDAO.class).selectPostsByGroupId(groupId);
        }
    }

    /** 16) 게시글 단건 조회 (핵심 수정 부분) */
    public GroupPostDTO getPostById(String postId) {
        try (SqlSession s = MybatisUtil.getSqlSession()) {
            GroupPostDTO post = s.getMapper(GroupDAO.class).selectPostById(postId);

            if (post != null) {
                String authorId = post.getAuthorId();

                // ★★★ MemberDAO의 인스턴스를 가져와서 메서드 호출 ★★★
                MemberDAO memberDAO = MemberDAO.getInstance(); // MemberDAO는 싱글톤 패턴으로 구현됨
                
                MemberSummaryDTO authorSummary = memberDAO.getMemberSummaryById(authorId); 

                if (authorSummary != null) {
                    post.setAuthorNickname(authorSummary.getNickname());
                }
            }
            return post;
        }
    }
    /** 17) 게시글 작성 */
    public void createPost(GroupPostDTO dto) {
        try (SqlSession s = MybatisUtil.getSqlSession()) {
            int n = s.getMapper(GroupDAO.class).insertPost(dto);
            if (n == 0) throw new 그룹예외(그룹예외원인.게시글작성실패);
            s.commit();
        }
    }

    /** 18) 게시글 수정 */
    public void editPost(GroupPostDTO dto) {
        try (SqlSession s = MybatisUtil.getSqlSession()) {
            int n = s.getMapper(GroupDAO.class).updatePost(dto);
            if (n == 0) throw new 그룹예외(그룹예외원인.게시글수정실패);
            s.commit();
        }
    }

    /** 19) 게시글 삭제 */
    public void removePost(String postId) {
        try (SqlSession s = MybatisUtil.getSqlSession()) {
            int n = s.getMapper(GroupDAO.class).deletePost(postId);
            if (n == 0) throw new 그룹예외(그룹예외원인.게시글삭제실패);
            s.commit();
        }
    }

    /** 20) 게시글 총 개수 */
    public int countPostsByGroupId(String groupId) {
        try (SqlSession s = MybatisUtil.getSqlSession()) {
            return s.getMapper(GroupDAO.class).countPostsByGroupId(groupId);
        }
    }

    /** 21) 페이징 HTML 생성 */
    public String makePagingHtml(String groupId, String currentCat, String pageParam) {
        int total = countPostsByGroupId(groupId);
        int page  = pageParam == null ? 1 : Integer.parseInt(pageParam);
        int size  = 10;
        int totalPages = (total + size - 1) / size;
        StringBuilder sb = new StringBuilder();
        for (int p = 1; p <= totalPages; p++) {
            if (p == page) {
                sb.append("<span class=\"current\">").append(p).append("</span>");
            } else {
                sb.append("<a href=\"?groupId=").append(groupId)
                  .append("&cat=").append(currentCat == null ? "" : currentCat)
                  .append("&page=").append(p).append("\">")
                  .append(p).append("</a>");
            }
        }
        return sb.toString();
    }

    /** 22) 댓글 리스트 */
    public List<GroupCommentVO> getCommentsByPostId(String postId) {
        try (SqlSession session = MybatisUtil.getSqlSession()) {
            GroupDAO dao = session.getMapper(GroupDAO.class);
            return dao.selectCommentsByPostId(postId);
        }
    }

    /** 23) 댓글 작성 */
    public void createComment(GroupCommentDTO dto) {
        try (SqlSession s = MybatisUtil.getSqlSession()) {
            int n = s.getMapper(GroupDAO.class).insertComment(dto);
            if (n == 0) throw new 그룹예외(그룹예외원인.댓글작성실패);
            s.commit();
        }
    }

    /** 24) 댓글 삭제 */
    public void removeComment(String commentId) {
        try (SqlSession s = MybatisUtil.getSqlSession()) {
            int n = s.getMapper(GroupDAO.class).deleteComment(commentId);
            if (n == 0) throw new 그룹예외(그룹예외원인.댓글삭제실패);
            s.commit();
        }
    }

    /** 25) 앨범 사진 리스트 */
    public List<GroupAlbumPhotoVO> getAlbumPhotosByGroupId(String groupId) {
        try (SqlSession s = MybatisUtil.getSqlSession()) {
            return s.getMapper(GroupDAO.class).selectAlbumPhotosByGroupId(groupId);
        }
    }

    /** 26) 앨범 사진 등록 */
    public void registerAlbumPhotos(String groupId, int bundleId, List<String> files) {
        try (SqlSession s = MybatisUtil.getSqlSession()) {
            GroupAlbumPhotoDAO dao = s.getMapper(GroupAlbumPhotoDAO.class);
            for (String fn : files) {
                GroupAlbumPhotoVO vo = new GroupAlbumPhotoVO();
                vo.setGroupId(groupId);
                vo.setFilename(fn);
                vo.setPicBundleId(bundleId);
                dao.insertAlbumPhoto(vo);
            }
            s.commit();
        }
    }

    /** 27) 앨범 URL 리스트 */
    public List<String> getAlbumPhotoUrls(String groupId) {
        GroupDetailDTO d = getGroupDetail(groupId);
        Integer b = d.getPicBundleId();
        if (b == null) return Collections.emptyList();
        return FileServiceImpl.getInstance().getImageUrlsByBundle(b);
    }
    
    public List<GroupAlbumPhotoVO> getAlbumPhotosByBundle(int bundleId) {
        try (SqlSession session = MybatisUtil.getSqlSession()) {
            GroupDAO dao = session.getMapper(GroupDAO.class);
            return dao.selectImagesByBundle(bundleId);
        }
    } 
    
    
}