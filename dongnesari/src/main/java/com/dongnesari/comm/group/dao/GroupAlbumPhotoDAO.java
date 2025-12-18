package com.dongnesari.comm.group.dao;

import java.util.List;
import com.dongnesari.comm.group.vo.GroupAlbumPhotoVO;

public interface GroupAlbumPhotoDAO {
    // 그룹별 전체 사진 조회
    List<GroupAlbumPhotoVO> selectAlbumPhotosByGroupId(String groupId);

    // 앨범 사진 1장 등록
    int insertAlbumPhoto(GroupAlbumPhotoVO vo);

    // 사진 1장 조회 (by photoId)
    GroupAlbumPhotoVO selectAlbumPhotoById(int photoId);

    // 사진 1장 삭제 (by photoId)
    int deleteAlbumPhotoById(int photoId);
}