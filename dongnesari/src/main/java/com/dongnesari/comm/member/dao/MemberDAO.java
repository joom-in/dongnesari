package com.dongnesari.comm.member.dao;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import com.dongnesari.comm.admin.dto.MemberSearchDTO;
import com.dongnesari.comm.boardGeneral.vo.PostVO;
import com.dongnesari.comm.group.dto.summary.MemberSummaryDTO;
import com.dongnesari.comm.member.dto.LoginDTO;
import com.dongnesari.comm.member.dto.ProfileImageDTO;
import com.dongnesari.comm.member.dto.PwResetDTO;
import com.dongnesari.comm.member.dto.SessionDTO;
import com.dongnesari.comm.member.dto.UserProfileDTO;
import com.dongnesari.comm.member.vo.EmailAuthVO;
import com.dongnesari.comm.member.vo.MemberVO;
import com.dongnesari.comm.util.MybatisUtil;

public class MemberDAO {
    private SqlSessionFactory ssf; // SqlSessionFactory는 생성자에서 초기화
    private SqlSession ss;         // SqlSession은 메서드 실행 시점에 생성

    private static MemberDAO instance;
    private MemberDAO() {
        ssf = MybatisUtil.getSqlSessionFactory();
    }
    public static MemberDAO getInstance() {
        if (instance == null) instance = new MemberDAO();
        return instance;
    }
    /**
     * 회원 고유번호로 탈퇴 처리되지 않은 회원 엔티티를 확인.<br>
     * 존재하지 않을 경우 null 반환.
     * 
     * @param memId 회원 고유번호 ( mem + 숫자 형식)
     * @return 회원 정보
     */
    public MemberVO getMemByMemId(String memId) {
    	try(SqlSession session = ssf.openSession(true)) {
    		return session.selectOne("member.getMemByMemId", memId);
    	}
    }
    
    /**
     * 회원 로그인 아이디로 탈퇴 처리되지 않은 회원 엔티티를 확인.<br>
     * 존재하지 않을 경우 null 반환.
     * 
     * @param loginId 회원의 로그인 ID
     * @return 회원 정보
     */
    public MemberVO getMemByLoginId(String loginId) {
    	try(SqlSession session = ssf.openSession(true)) {
    		return session.selectOne("member.getMemByLoginId", loginId);
    	}
    }
    
    /**
     * 회원 로그인 아이디로 탈퇴 처리된 회원 엔티티를 확인.<br>
     * 존재하지 않을 경우 null 반환.
     * 
     * @param loginId 탈퇴한 회원의 로그인 ID
     * @return 회원 정보
     */
    public MemberVO getQuitMemByLoginId(String loginId) {
    	try(SqlSession session = ssf.openSession(true)) {
    		return session.selectOne("member.getQuitMemByLoginId", loginId);
    	}
    }

    /**
     * 회원 닉네임로 탈퇴 처리되지 않은 회원 엔티티를 확인.<br>
     * 존재하지 않을 경우 null 반환.
     * 
     * @param nickname 회원이 설정한 닉네임
     * @return
     */
    public MemberVO getMemByNickname(String nickname) {
    	try(SqlSession session = ssf.openSession(true)) {
    		return session.selectOne("member.getMemByNickname", nickname);
    	}
    }
    
    /**
     * 이용자가 이메일 인증 코드를 발급했을 때<br>
     * 이메일 인증 코드(email, code, authToken)를 저장.
     *
     * @param vo EmailAuthVO 객체 (email, code, authToken 포함)
     * @return 저장 성공 시 true, 실패 시 false
     */
    public int storeEmailAuth(EmailAuthVO vo) {
    	try(SqlSession session = ssf.openSession(true)) {
            return session.insert("member.storeEmailAuth", vo);
        }
    }
    
    /**
     * 이용자가 이메일 인증 코드를 확인 후 입력해 인증 시도했을 때<br>
     * 저장된 이메일 인증 데이터와 비교해 검증.<br>
     * 리팩토링 : DB에서 만료되지 않았고, 인증에도 사용되지 않은 값만 골라서 가져오고 있음.<br>
     * 제대로 하려면 vo에 담은 3개의 파라미터와 일치하는 데이터를 직접 가져온 다음<br>
     * 만료 여부, 인증 사용 여부에 따라 서비스에서 다른 예외를 던져야 함.
     *
     * @param vo EmailAuthVO 객체 (email, code, authToken 포함)
     * @return 조건에 맞는 인증 정보가 있으면 true, 아니면 false
     * @throws RuntimeException DB 연결 실패 시 예외 발생
     * @author 송태호
     */
    public boolean checkEmailAuth(EmailAuthVO vo) {
    	try(SqlSession session = ssf.openSession(true)) {
            int count = session.selectOne("member.checkEmailAuth", vo);
            return count > 0;
        }
    }
    
    /**
     * 저장한 인증 데이터가 인증에 사용되었을 때 사용 완료를 기록.
     *
     * @param vo EmailAuthVO 객체 (email, authToken 포함)
     * @return 업데이트 성공 시 true, 실패 시 false
     * @throws RuntimeException DB 연결 실패 시 예외 발생
     * @author 송태호
     */
    public boolean recordEmailAuth(EmailAuthVO vo) {
    	try(SqlSession session = ssf.openSession(true)) {
            return session.update("member.recordEmailAuth", vo) > 0;
        }
    }
    
    /**
     * 새 회원 정보를 등록하고, 파라미터인 vo에 생성된 회원고유번호를 저장하여 반환.
     *
     * @param vo MemberVO 객체 (loginId, password, name, nickname, email, addrId 등 포함)
     * @return 등록 성공 시 true, 실패 시 false
     * @author 송태호
     */
    public boolean insertMember(MemberVO vo) {
    	try(SqlSession session = ssf.openSession(true)) {
            return session.insert("member.insertMember", vo) > 0;
        }
    }
    
    /**
     * 로그인 정보를 검증하고 SessionDTO를 반환.<br>
     * DTO에 저장될 필드 : memId, loginId, name, nickname
     *
     * @param dto LoginDTO 객체 (loginId, password 포함)
     * @return 일치하는 경우 SessionDTO 반환, 없으면 null 반환
     * @author 송태호
     */
    public SessionDTO login(LoginDTO dto) {
    	try(SqlSession session = ssf.openSession(true)) {
            return session.selectOne("member.login", dto); 
        }
    }
    
    /**
     * 이메일에 기반한 회원 목록 조회.<br>
     * 이메일로 아이디 찾기 기능에 사용.
     *
     * @param email 조회할 이메일
     * @return 입력한 이메일과 일치하는 회원 목록.
     * @author 송태호
     */
    public List<MemberVO> getMemListByEmail(String email) {
    	try(SqlSession session = ssf.openSession(true)) {
            return session.selectList("member.getMemListByEmail", email);
        }
    }
    
    /**
     * PwResetDTO에 포함된 로그인 ID와 이메일의 일치 여부 검사 후<br>
     * 일치하는 회원 정보를 MemberVO에 담아 반환.
     *
     * @param dto PwResetDTO 객체 (loginId, email 포함)
     * @return 일치하는 회원 있을 때 MemberVO, 없으면 null
     * @author 송태호
     */
    public MemberVO getMemByLoginIdAndPw(PwResetDTO dto) {
    	try(SqlSession session = ssf.openSession(true)) {
            return session.selectOne("member.getMemByLoginIdAndPw", dto);
        }
    }
    
    /**
     * 비밀번호 변경.
     *
     * @param dto LoginDTO 객체 (loginId, newPassword 포함)
     * @return 업데이트 성공 시 true, 실패 시 false
     * @author 송태호
     */
    public boolean updatePw(LoginDTO dto) {
    	try(SqlSession session = ssf.openSession(true)) {
            return session.update("member.updatePw", dto) > 0;
        }
    }
    
    // 위쪽 메서드들은 STH에 의해 리팩토링 거침.
    
    
    

    /**
     * 모든 회원 정보를 조회합니다.
     *
     * @return MemberVO 리스트
     * @throws RuntimeException DB 연결 실패 시 예외 발생
     * @author 송태호, 윤성한
     */
    public List<MemberVO> getAllMember() {
        ss = ssf.openSession(true);
        try {
            return ss.selectList("member.getAllMember");
        } finally {
            ss.close();
        }
    }

    /**
     * 회원 검색 기능을 수행합니다.
     *
     * @param dto MemberSearchDTO 객체 (검색 조건 포함)
     * @return 검색 결과 MemberVO 리스트
     * @throws RuntimeException DB 연결 실패 시 예외 발생
     * @author 윤성한
     */
    public List<MemberVO> searchMembers(MemberSearchDTO dto) {
        ss = ssf.openSession(true);
        try {
            return ss.selectList("member.searchMemberList", dto);
        } finally {
            ss.close();
        }
    }

    /**
     * 카카오 ID로 회원 정보를 조회합니다.
     *
     * @param kakaoId 카카오 고유 ID
     * @return 해당 회원의 MemberVO, 없으면 null
     * @throws RuntimeException DB 연결 실패 시 예외 발생
     * @author 송태호
     */
    public MemberVO selectMemberByKakaoId(String kakaoId) {
        ss = ssf.openSession(true);
        try {
            return ss.selectOne("test_member_kakao.selectMemberByKakaoId", kakaoId);
        } finally {
            ss.close();
        }
    }

    /**
     * 새로운 카카오 회원 정보를 저장합니다.
     *
     * @param member MemberVO 객체
     * @return 저장 성공 시 true, 실패 시 false
     * @throws RuntimeException DB 연결 실패 시 예외 발생
     * @author 송태호
     */
    public boolean insertKakaoMember(MemberVO member) {
        ss = ssf.openSession(true);
        try {
            return ss.insert("test_member_kakao.insertKakaoMember", member) > 0;
        } finally {
            ss.close();
        }
    }

    /**
     * 사용자 프로필 정보를 조회합니다.
     *
     * @param memId 프로필을 가져올 회원의 고유 ID
     * @return UserProfileDTO 객체, 없으면 null
     * @throws RuntimeException DB 연결 실패 시 예외 발생
     * @author 송태호
     */
    public UserProfileDTO getUserProfileById(String memId) {
        ss = ssf.openSession(true);
        try {
            return ss.selectOne("member.findUserProfileById", memId);
        } finally {
            ss.close();
        }
    }

    /**
     * 사용자 기본 정보(닉네임/이메일)를 업데이트합니다.
     *
     * @param dto UserProfileDTO 객체 (memId, nickname, email 포함)
     * @return 업데이트 처리된 행 수
     * @throws RuntimeException DB 연결 실패 시 예외 발생
     * @author 윤현준
     */
    public int updateMemberInfo(UserProfileDTO dto) {
    	try (SqlSession ss = ssf.openSession(true)) {
            return ss.update("member.updateMemberInfo", dto);
        }
    }

    /**
     * 프로필 정보(소개말/이미지)를 upsert 합니다.
     *
     * @param dto UserProfileDTO 객체 (memId, bio, profile 정보 포함)
     * @return upsert 처리된 행 수
     * @throws RuntimeException DB 연결 실패 시 예외 발생
     * @author 윤현준
     */
    public int upsertProfileInfo(UserProfileDTO dto) {
    	try (SqlSession ss = ssf.openSession(true)) {
            return ss.update("member.upsertProfileInfo", dto);
        }
    }

    /**
     * 주소 정보를 업데이트합니다.
     *
     * @param dto UserProfileDTO 객체 (memId, zipcode, baseAddr, plusAddr 포함)
     * @return 업데이트 처리된 행 수
     * @throws RuntimeException DB 연결 실패 시 예외 발생
     * @author 윤현준
     */
    public int updateMemberAddress(UserProfileDTO dto) {
    	try (SqlSession ss = ssf.openSession(true)) {
            return ss.update("member.updateMemberAddress", dto);
        }
    }
    
    /**
     * 회원가입 성공 시 기본 프로필을 등록하는 메서드.
     * @param vo 회원 고유 ID가 담긴 MemberVO
     * @return 성공 시 true
     * @author 송태호
     */
    public boolean insertDefaultProfile(MemberVO vo) {
    	try (SqlSession ss = ssf.openSession(true)) {
            return ss.insert("member.insertDefaultProfile", vo) > 0;
        }
    }
    

    /**
     * 회원 고유 ID(memId)로 프로필 이미지 정보를 조회합니다.
     * MEMBER 프로파일 테이블에서 picDir, picOrder, picAction 을 꺼낸 뒤
     * uploadDirPath 는 자바 코드에서 설정합니다.
     *
     * @param memId 조회할 회원의 고유 ID
     * @return 조회된 프로필 이미지 정보가 담긴 ProfileImageDTO, 없으면 null
     */
    public ProfileImageDTO getProfileByMemId(String memId) {
        try (SqlSession ss = ssf.openSession(true)) {
            ProfileImageDTO dto = ss.selectOne("member.getProfileByMemId", memId);
            return dto;
        }
    }
    
    /** 기존 비밀번호가 맞는지 확인 */
    public boolean checkPassword(String memId, String oldPassword) {
        try (SqlSession ss = ssf.openSession(true)) {
            Map<String, Object> params = new HashMap<>();
            params.put("memId", memId);
            params.put("oldPassword", oldPassword);

            Integer count = ss.selectOne("member.checkPassword", params);
            return count != null && count == 1;
        }
    }
    
    /**
     * 회원 고유 ID(memId)로 해당 회원의 암호화된 비밀번호를 조회합니다.
     * @param memId 회원의 고유 ID
     * @return 암호화된 비밀번호 문자열
     */
    public String findHashedPasswordById(String memId) { // <--- public 키워드와 {} 몸통 추가
        try(SqlSession session = ssf.openSession(true)) {
            return session.selectOne("member.findHashedPasswordById", memId);
    
        }
    }
    
    /** 로그인 아이디로 이메일을 업데이트합니다. */
    public int updateEmailByLoginId(String loginId, String newEmail) {
        // SqlSessionFactory 인스턴스 필드 ssf를 사용하도록 수정
        try (SqlSession session = ssf.openSession(true)) {
            Map<String, Object> params = new HashMap<>();
            params.put("loginId", loginId);
            params.put("newEmail", newEmail);

            int cnt = session.update("member.updateEmailByLoginId", params);
            // autoCommit=true 이므로 commit 호출 불필요
            return cnt;
        }
    }

    /**
     * 회원 ID로 해당 회원이 작성한 글 목록 조회
     * @param memId 회원 고유 ID
     * @return 작성한 글 목록
     */
    public List<PostVO> findPostsByMemberId(String memId) {
        try (SqlSession session = ssf.openSession(true)) {
            // 네임스페이스.member에 정의된 findPostsByMemberId 쿼리를 호출
            return session.selectList("member.findPostsByMemberId", memId);
        }
    }
    
    /**
     * 회원 ID로 회원의 닉네임 요약 정보를 조회합니다.
     * (GroupPostDTO에 작성자 닉네임을 설정하기 위해 사용)
     * @param memberId 조회할 회원의 ID (mem_id)
     * @return MemberSummaryDTO 객체, 없으면 null 반환.
     */
    public MemberSummaryDTO getMemberSummaryById(String memberId) { // ★★★ 이 메서드를 추가하세요 ★★★
        try (SqlSession session = ssf.openSession(true)) { // autoCommit=true
            return session.selectOne("member.getMemberSummaryById", memberId);
        }
    }
    

}