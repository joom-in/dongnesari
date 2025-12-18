package com.dongnesari.comm.pic.dao;

import com.dongnesari.comm.pic.vo.PictureVO;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import com.dongnesari.comm.util.MybatisUtil; // MybatisUtil 임포트 확인

public class PicDAO {
    private SqlSessionFactory ssf;
    private SqlSession ss;

    private static PicDAO instance;

    // 생성자 (SqlSessionFactory 초기화)
    private PicDAO() {
        ssf = MybatisUtil.getSqlSessionFactory();
    }

    public static PicDAO getInstance() {
        if (instance == null) instance = new PicDAO();
        return instance;
    }

    /**
     * PIC_ORDER를 기준으로 프로필 사진 경로를 조회합니다.
     * (PICTURE 테이블의 PK인 PIC_ORDER와 일치)
     *
     * @author 윤현준
     * @param picOrder PICTURE 테이블의 PIC_ORDER (PK)
     * @return 조회된 PictureVO (PIC_DIR 포함) 또는 없을 경우 null
     */
    public PictureVO selectPicDirByPicOrder(int picOrder) {
        ss = ssf.openSession(true); // auto-commit
        try {
            return ss.selectOne("pic.selectPicDirByPicOrder", picOrder);
        } finally {
            ss.close();
        }
    }

    /**
     * 특정 PIC_BUNDLE_ID의 첫 번째 사진 정보 조회 (게시글 썸네일용).
     * (PostDAO에서 호출되던 메서드)
     *
     * @author 윤현준
     * @param picBundleId 조회할 사진 묶음 ID
     * @return 조회된 PictureVO (PIC_DIR 포함) 또는 없을 경우 null
     */
    public PictureVO selectFirstPictureInBundle(String picBundleId) {
        ss = ssf.openSession(true);
        try {
            return ss.selectOne("pic.selectFirstPictureInBundle", picBundleId);
        } finally {
            ss.close();
        }
    }
}