package com.dongnesari.comm.group.dao;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.dongnesari.comm.group.dto.GroupCommentDTO;
import com.dongnesari.comm.group.dto.GroupDTO;
import com.dongnesari.comm.group.dto.GroupMemberDTO;
import com.dongnesari.comm.group.dto.GroupPostDTO;
import com.dongnesari.comm.group.dto.GroupScheduleDTO;
import com.dongnesari.comm.group.dto.GroupSummaryDTO;
import com.dongnesari.comm.group.dto.detail.GroupDetailDTO;
import com.dongnesari.comm.group.dto.filter.CategoryDTO;
import com.dongnesari.comm.group.dto.filter.GroupFilterDTO;
import com.dongnesari.comm.group.vo.GroupAlbumPhotoVO;
import com.dongnesari.comm.group.vo.GroupCommentVO;
import com.dongnesari.comm.group.vo.GroupPostVO;

public interface GroupDAO {
    // ─── 그룹 관리 ────────────────────────────────────────
    List<GroupSummaryDTO> selectGroupSummaries(GroupFilterDTO filter);
    GroupDetailDTO       selectGroupDetail(@Param("groupId") String groupId);
    int                  insertGroup(GroupDTO dto);
    int                  updateGroup(GroupDTO dto);
    int                  deleteGroup(@Param("groupId") String groupId);
    int                  updateGroupThumbnail(@Param("groupId") String groupId,
                                              @Param("webPath") String webPath);

    // ─── 카테고리 ────────────────────────────────────────
    List<CategoryDTO>    selectAllCategories();

    // ─── 앨범 사진 ───────────────────────────────────────
    List<GroupAlbumPhotoVO> selectAlbumPhotosByGroup(@Param("groupId") String groupId);
    List<GroupAlbumPhotoVO> selectImagesByBundle(@Param("picBundleId") int picBundleId);

    // ─── 멤버 관리 ───────────────────────────────────────
    List<GroupMemberDTO>    selectMembersByGroup(@Param("groupId") String groupId);
    int                     insertGroupMember(@Param("groupId") String groupId,
                                              @Param("memberId") String memberId,
                                              @Param("role")     String role);
    int                     deleteGroupMember(@Param("groupId") String groupId,
                                              @Param("memberId") String memberId);
    String                  selectMembershipStatus(@Param("groupId")  String groupId,
                                                   @Param("memberId") String memberId);

    // ─── 일정 관리 ───────────────────────────────────────
    List<GroupScheduleDTO>  selectSchedulesByGroup(@Param("groupId") String groupId);
    int                     insertSchedule(GroupScheduleDTO dto);
    int                     deleteSchedule(@Param("scheduleId") String scheduleId);

    // ─── 게시글 관리 ─────────────────────────────────────
    // 1) VO 전체 목록 (썸네일 등 간단 조회용)
    List<GroupPostVO>       selectPostsByGroup(@Param("groupId") String groupId);

    // 2) DTO 페이징 목록
    List<GroupPostDTO>      selectPostsByGroupPaged(@Param("groupId") String groupId,
                                                    @Param("offset")  int offset,
                                                    @Param("limit")   int limit);

    // 3) 단건 조회
    GroupPostDTO            selectPostById(@Param("postId") String postId);

    // 4) C/U/D
    int                     insertPost(GroupPostDTO dto);
    int                     updatePost(GroupPostDTO dto);
    int                     deletePost(@Param("postId") String postId);

    // ─── 통계 ───────────────────────────────────────────
    int                     countPostsByGroupId(@Param("groupId") String groupId);
    
    /** 9) 그룹 멤버 목록 조회 */
    List<GroupMemberDTO> selectMembersByGroupId(@Param("groupId") String groupId);
    
    /** 12) 일정 목록 조회 */
    List<GroupScheduleDTO> selectSchedulesByGroupId(@Param("groupId") String groupId);
    
    /** 15) 게시글 목록 조회 (VO) */
    List<GroupPostVO> selectPostsByGroupId(@Param("groupId") String groupId);

    /** 8) 앨범 사진 목록 (for 리스트 페이지) */
    List<GroupAlbumPhotoVO> selectAlbumPhotosByGroupId(@Param("groupId") String groupId);
    
    int updateGroupPicBundle(Map<String, Object> params);
    
    int updateGroupThumbnail(Map<String, Object> params);
    
    int insertComment(GroupCommentDTO dto);
    int deleteComment(String commentId);
    
    /**
     * 게시글(postId)에 달린 댓글 목록 조회
     */
    List<GroupCommentVO> selectCommentsByPostId(String postId);
    
    
}
