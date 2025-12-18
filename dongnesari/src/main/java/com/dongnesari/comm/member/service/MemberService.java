package com.dongnesari.comm.member.service;


import java.io.File;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.UUID;

import javax.mail.AuthenticationFailedException;
import javax.mail.internet.AddressException;

import org.apache.ibatis.exceptions.PersistenceException;

import com.dongnesari.comm.admin.dto.MemberSearchDTO;
import com.dongnesari.comm.boardGeneral.vo.PostVO;
import com.dongnesari.comm.common.dao.CommonDAO;
import com.dongnesari.comm.common.exception.회원예외;
import com.dongnesari.comm.common.exception.회원예외.회원예외원인;
import com.dongnesari.comm.common.service.LocationService;
import com.dongnesari.comm.common.vo.AddressVO;
import com.dongnesari.comm.file.dto.PictureDTO;
import com.dongnesari.comm.file.service.FileServiceImpl; // 추가
import com.dongnesari.comm.file.service.IFileService; // 추가
import com.dongnesari.comm.member.dao.MemberDAO;
import com.dongnesari.comm.member.dto.ChangePasswordDTO;
import com.dongnesari.comm.member.dto.LoginDTO;
import com.dongnesari.comm.member.dto.ProfileImageDTO;
import com.dongnesari.comm.member.dto.PwResetDTO;
import com.dongnesari.comm.member.dto.SessionDTO;
import com.dongnesari.comm.member.dto.UserProfileDTO;
import com.dongnesari.comm.member.vo.EmailAuthVO;
import com.dongnesari.comm.member.vo.MemberVO;
import com.dongnesari.comm.member.vo.NeighborVO;
import com.dongnesari.comm.util.EmailSender;
import com.dongnesari.comm.util.하드코딩방지.어트리븉;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part; // 추가

public class MemberService {
	
	private static MemberService instance;
	

	private IFileService fileService = FileServiceImpl.getInstance();
	private LocationService locService = LocationService.getInstance();
	
	private MemberDAO dao = MemberDAO.getInstance();
	private CommonDAO commonDAO = CommonDAO.getInstance();
	
	public static MemberService getInstance() {
		if(instance == null) instance = new MemberService();
		return instance;
		
		
	}
	
	
	
	/**
	 * 로그인 여부 판단하는 메서드.
	 * @param loginData
	 * @throws 회원예외 loginData가 null일 때.
	 */
	public void isLogined(SessionDTO loginData) throws 회원예외 {
		if (loginData == null) throw new 회원예외(회원예외.회원예외원인.로그인필요);
	}
	
	/**
	 * 회원 테이블, 탈퇴회원 테이블에서 로그인 ID 중복확인.
	 * @param loginId 중복체크해서 사용가능여부 확인받을 로그인용 ID 
	 * @return 사용 가능 여부
	 */
	public boolean isAvailableId(String loginId) {
		MemberVO activeMem = dao.getMemByLoginId(loginId);
		MemberVO quittedMem = dao.getQuitMemByLoginId(loginId);
		
		if(activeMem== null) System.err.println("그런 회원은 없음.");
		if(quittedMem== null) System.err.println("그런 탈퇴회원은 없음.");
		
		if(activeMem == null && quittedMem == null) return true;
		else return false;
	}
	
	
	/**
	 * 회원 테이블에서 닉네임 중복확인.
	 * @param nickname 중복체크할 닉네임
	 * @return
	 */
	public boolean isAvailableNickname(String nickname) {
		MemberVO mem = dao.getMemByNickname(nickname);
		return (mem == null) ? true : false;
	}
	
	/**
	 * @param email 코드를 보낼 이메일 주소
	 * @return 만들어서 보낸 코드
	 * @throws AddressException 주소가 잘못되어서 이메일을 보내지 못했을 경우
	 */
	public String sendCodeToThisEmail(String email) throws AddressException {
		String code = EmailSender.generateCode();
		EmailSender.sendEmail(code, email);
		return code;
	}
	
	public void storeEmailAuthRecrod(String email, String code, String uuid) throws 회원예외 {
		EmailAuthVO vo = new EmailAuthVO(email, code, uuid);
		if(dao.storeEmailAuth(vo) == 0) throw new 회원예외(회원예외.회원예외원인.몰루);
	}
	
	/**
	 * 
	 * EmailAuthVO로 전달한 "입력한 이메일", "입력한 랜덤 코드", "세션에서 가져온 코드" 와
	 * "현재 시간이 만료 시간보다 전인지", "아직 인증에 사용되지 않았는지" 여부를 모두 만족하는 행이 있는지 검사하여
	 * 있으면 true, 없으면 false 를 반환하는 메서드. 
	 * 
	 * @author 송태호
	 * @param vo email, code, authToken이 채워진 EmailAuthVO
	 * @return "email_auth_test 테이블" 에서 조건 만족하는 행 발견 시 true, 아니면 false
	 * @throws DB 연결이 안되어있으면 에러 던질듯?
	 */
	public boolean checkThisEmailData(EmailAuthVO vo) {
		boolean result = dao.checkEmailAuth(vo);
		if(result) dao.recordEmailAuth(vo);
		return result;
	}
	
	
	public boolean registerThisMan(MemberVO memberVO, AddressVO addressVO, String verifiedEmail) throws 회원예외 { 		
		System.err.println(memberVO.toString());
		String loginId = memberVO.getLoginId(); // 아이디 유효성 검사 : 영어+숫자 6~20자
		boolean idOK = false;
		if(loginId.matches("^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{6,20}$")) {
			idOK = true;
		}
		
		String password = memberVO.getPassword(); // 비밀번호 유효성 검사 : 영어+숫자 8~20자
		boolean pwOK = false;
		if(password.matches("^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{8,20}$")) {
			pwOK = true;
		}
		
		String name = memberVO.getName(); // 이름 유효성 검사: 한글 2~17자
		boolean nameOK = false;
		if(name.matches("^[가-힣]{2,17}$")) {
			nameOK = true;
		}
		
		String nickname = memberVO.getNickname(); // 닉네임 유효성 검사: 한글/영문/숫자 2~10자
		boolean nicknameOK = false;
	    if(nickname.matches("^[가-힣a-zA-Z0-9]{2,10}$")) {
	    	nicknameOK = true;
	    }
	    
	    if(!memberVO.getEmail().equals(verifiedEmail)) {
	    	throw new 회원예외(회원예외원인.인증안된이메일);
	    }
	    
	    if(!idOK || !pwOK || !nameOK || !nicknameOK) throw new 회원예외(회원예외원인.회원가입유효성검사실패);

	    int addrId = 0;
	    try {
	    	addrId = locService.storeThisAddressAndGetAddrId(addressVO);
	    } catch(Exception e) {
	    	e.printStackTrace();
	    	System.err.println("주소를 저장하지 못했습니다.");
	    }
		
		if(addrId == 0) throw new 회원예외(회원예외원인.주소지저장실패);
		
		memberVO.setAddrId(addrId);
		
		boolean result = dao.insertMember(memberVO); // 회원가입 시키고
		try {
			if(result) dao.insertDefaultProfile(memberVO); // 성공했으면 그걸로 기본프로필
		} catch(PersistenceException e) {
			System.err.println("기본 프로필 생성 실패.");
		}
		
		return result;
	}
	
	
	// 로그인 + 주소정보 가져오기(없으면 만들어서 가져옴)
	public SessionDTO login(LoginDTO dto) throws 회원예외 {
		Gson gson = new Gson();
		SessionDTO loginData = dao.login(dto);
		if(loginData == null) throw new 회원예외(회원예외.회원예외원인.로그인실패);
		
		Integer addrId = loginData.getAddrId();
		if(addrId == null) { // 예외 잡아라
			System.err.println("주소 정보가 없는 회원!");
		}
		
		try {	
			// addrId 로 addressVO 가져오고, 필드 district가 없으면 업데이트 해줘
			AddressVO addressVO = commonDAO.getAddrById(addrId);
			String address = addressVO.getBaseAddr() + addressVO.getPlusAddr();
			if(addressVO.getDistrict() == null) {
				String district = locService.address2District(address); // <- Exception 발생하는 메서드
				addressVO.setDistrict(district);
				commonDAO.updateDistrict(addressVO);
			}
			loginData.setAddressVO(addressVO);
			
			// mem_id로 mem_neighbor 검색해서, 있으면 가져오고
			NeighborVO neighbor = commonDAO.getNeighbor(loginData.getMemId());
			if(neighbor == null) {
				double[] myCoord = locService.getCoordsByAddress(address);
				List<double[]> points = locService.getSurroundingPoints(myCoord[1], myCoord[0], 750, 16);
				Set<String> neighborSet = locService.getNeighborDistrictSet(points);
				System.err.println(neighborSet);
				List<double[]> points2 = locService.getSurroundingPoints(myCoord[1], myCoord[0], 1250, 16);
				Set<String> neighborSet2 = locService.getNeighborDistrictSet(points2);
				System.err.println(neighborSet2);
				neighborSet.addAll(neighborSet2);
				neighborSet.add(addressVO.getDistrict());
				
				String neighborJson = gson.toJson(neighborSet);
				NeighborVO naverVO = new NeighborVO();
				naverVO.setMemId(loginData.getMemId());
				naverVO.setNeighborJson(neighborJson);
				
				commonDAO.insertNeighbor(naverVO);
				loginData.setNeighborSet(neighborSet);
			} else {
				String json = neighbor.getNeighborJson();
				Type setType = new TypeToken<Set<String>>() {}.getType();
				Set<String> set = gson.fromJson(json, setType);
				loginData.setNeighborSet(set);
			}
			
			// 없으면 여기서 만들어서 꽂아주기.
			
			return loginData;
		} catch (Exception e) {
			System.err.println("스파게티에서 벌레나옴");
			return null;
		}
		
	}
	
	 public boolean verifyEmailAuth(EmailAuthVO vo) {
	        return checkThisEmailData(vo);
	    }

	
	
	/**
	 * @param id찾기용 코드를 보낼 이메일 주소
	 * @return 만들어서 보낸 코드
	 * @throws AddressException 주소가 잘못되어서 이메일을 보내지 못했을 경우
	 * @throws IllegalArgumentException 해당 주소로 가입한 회원이 없는 경우
	 * @author 송태호
	 */
	public String sendIdCodeToThisEmail(String email) throws 회원예외, AddressException, AuthenticationFailedException {
		List<MemberVO> targets = dao.getMemListByEmail(email);
		
		if(targets.size() == 0) throw new 회원예외(회원예외.회원예외원인.일치하는이메일보유자없음);
		
		String code = EmailSender.generateCode();
		EmailSender.sendEmailForIdFind(code, email);
		return code;
	}
	
	/**
	 * @param 아이디찾기에 입력한, 인증 성공한 email 주소 
	 * @return 첫 2글자, 뒤 2글자를 제외한 모든 글자를 *로 치환한 아이디들의 목록
	 * @throws DB 연결 실패 시 persi... 예외 예상
	 * @author 송태호
	 */
	public List<String> showMeAllLoginIdsByEmail(String email) {
	    List<MemberVO> targets = dao.getMemListByEmail(email); 
	    List<String> maskedIds = new ArrayList<>();

	    for (MemberVO target : targets) {
	    	String id = target.getLoginId();
	        if (id.length() >= 6) {
	            String head = id.substring(0, 2);
	            String tail = id.substring(id.length() - 2);
	            String mask = "*".repeat(id.length() - 4);
	            maskedIds.add(head + mask + tail);
	        } else {
	            // 이 조건은 필요 없지만 혹시 예외 처리하고 싶다면
	            maskedIds.add(id); // 또는 throw 예외
	        }
	    }

	    return maskedIds;
	}
	
	/**
	 * 
	 * 모든 회원 정보를 담아서 List<MemberVO> 로 반환하는 메서드.
	 * 정렬 방식은 없음.
	 * 
	 * @author 송태호, 윤성한
	 * @return List<MemberVO> 모든 회원 정보가 담겨있음
	 * @throws DB 연결이 안되어있으면 에러 던질듯?
	 */
	public List<MemberVO> getAllMember() {
		return dao.getAllMember();
	}
	
	public MemberVO getMemberDetail(String loginId) {
		return dao.getMemByLoginId(loginId);
	}
	
	public boolean isThisInfoExistInOurSite(PwResetDTO dto) {
		MemberVO target = dao.getMemByLoginIdAndPw(dto);
		return (target != null);
	}
	
	public boolean updatePw(LoginDTO dto) throws IllegalArgumentException {
	    String password = dto.getPassword();
	    System.err.println(password);

	    if (!password.matches("^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{8,20}$")) {
	        throw new IllegalArgumentException();
	    }
	    
	    return dao.updatePw(dto);
	}
	
	/**
	 * [회원 검색 기능]
	 * 검색 조건이 담긴 Map을 DAO로 전달해서 조건에 맞는 회원 리스트를 받아오는 서비스 메서드.
	 *
	 * @author 윤성한
	 * @param paramMap keyword, searchField, memberType, startDate, endDate 포함
	 * @return List<MemberVO> 검색 결과 리스트
	 */
	public List<MemberVO> searchMembers(MemberSearchDTO dto) {
	    return dao.searchMembers(dto);
	}
	
	// --- 카카오 로그인/회원가입 통합을 위한 새로운 메서드 ---

    /**
     * 카카오 ID를 기반으로 회원을 조회하고, 없으면 회원가입 처리 후 MemberVO를 반환합니다.
     * 이 메서드는 MEMBER_KAKAO_TEST 테이블을 대상으로 합니다.
     *
     * @param kakaoId 카카오 고유 ID
     * @param email 카카오 계정 이메일 (동의하지 않거나 없을 수 있음)
     * @param nickname 카카오 프로필 닉네임 (동의하지 않거나 없을 수 있음)
     * @param profileImg 카카오 프로필 이미지 URL (없을 수 있음)
     * @return 처리된 MemberVO 객체 (기존 회원 또는 새로 가입된 회원)
     * @throws Exception 비즈니스 로직 처리 중 발생하는 예외
     */
    public MemberVO findOrCreateKakaoMember(String kakaoId, String email, String nickname, String profileImg) throws Exception {
        // 1. 카카오 ID로 회원 조회 (MEMBER_KAKAO_TEST 테이블에서)
        MemberVO member = dao.selectMemberByKakaoId(kakaoId);

        if (member == null) {
            // 2. 신규 회원: MEMBER_KAKAO_TEST 테이블에 회원가입 처리
            member = new MemberVO();
            member.setKakaoId(kakaoId); // 카카오 고유 ID 설정
            member.setAuthProvider("KAKAO"); // 인증 제공자를 "KAKAO"로 설정

            // 임시 로그인 ID 생성 (중복되지 않도록)
            // MEM-REGI-02: ID는 영문/숫자 혼합 6~20글자
            String tempLoginId = generateUniqueKakaoLoginId(nickname);
            member.setLoginId(tempLoginId);

            // 임시 비밀번호 생성 (MEM-REGI-03: 영문/숫자/특수문자 혼합 8~20글자)
            String tempPassword = generateRandomSecurePassword(); // 보안 강화된 임시 비밀번호 생성
            member.setPassword(tempPassword); // 비밀번호는 실제 DB 저장 시 암호화 필요!

            // 카카오 정보 활용 또는 기본값 설정
            member.setEmail(email != null ? email : tempLoginId + "@kakao.temp"); // 이메일이 없으면 임시 이메일
            member.setNickname(nickname != null ? nickname : "카카오_" + UUID.randomUUID().toString().substring(0, 6)); // 닉네임이 없으면 임시 닉네임

            // 주소 및 전화번호는 카카오 로그인 시 제공되지 않으므로, 기본값(0 또는 null) 설정
            // 이 부분을 회원가입 완료 후 '내 정보 수정'에서 입력하도록 유도하는 것이 일반적입니다.
            member.setAddrId(0); // 예시: 기본 주소 ID, 또는 NULL 가능하도록 DB 컬럼 변경
            member.setPhoneNum(null); // 예시: 전화번호는 일단 NULL로 설정

            // MEMBER_KAKAO_TEST 테이블에 삽입
            boolean insertResult = dao.insertKakaoMember(member); // MemberDAO의 insertKakaoMember 사용
            if (!insertResult) {
                throw new Exception("카카오 회원 정보 저장에 실패했습니다.");
            }
            
            return member;

        } else {


            return member; // 기존 회원 정보 반환
        }
    }
    
    public AddressVO getAddrById(int addrId) {
        return commonDAO.getAddrById(addrId);
    }

    // --- 카카오 회원가입을 위한 헬퍼 메서드 (중복되지 않는 ID/PW 생성) ---
    // 기존 isLoginIdValid(), isPasswordValid() 정규식을 고려하여 생성

    private String generateUniqueKakaoLoginId(String baseNickname) {
        String base = (baseNickname != null && !baseNickname.isEmpty()) ?
                      baseNickname.replaceAll("[^a-zA-Z0-9]", "") : "kakaoUser";
        if (base.length() > 10) base = base.substring(0, 10); // 너무 길면 자름
        
        String generatedId;
        do {
            generatedId = base + "_" + UUID.randomUUID().toString().substring(0, 5); // 6~20자 맞추기 위해 조절
            // 영문+숫자 혼합 보장
            if (!generatedId.matches("^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{6,20}$")) {
                 generatedId = "k" + generateRandomAlphanumeric(4) + "_" + UUID.randomUUID().toString().substring(0, 3); // 최소 6자 보장 및 영문/숫자 포함
            }
        } while (!isAvailableId(generatedId)); // MemberDAO의 checkIdFromMember/MemQuit 사용
        return generatedId;
    }

    private String generateRandomSecurePassword() {
        // MEM-REGI-03: PW는 영문/숫자/특수문자 혼합하여 8~20글자
        String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String lower = "abcdefghijklmnopqrstuvwxyz";
        String digits = "0123456789";
        String specialChars = "!@#$%^&*()_+-=[]{}|;:,.<>/?";
        String allChars = upper + lower + digits + specialChars;
        Random random = new Random();
        StringBuilder sb = new StringBuilder();

        // 각 필수 카테고리에서 최소 1자씩 포함
        sb.append(upper.charAt(random.nextInt(upper.length())));
        sb.append(lower.charAt(random.nextInt(lower.length())));
        sb.append(digits.charAt(random.nextInt(digits.length())));
        sb.append(specialChars.charAt(random.nextInt(specialChars.length())));

        // 나머지 길이를 무작위로 채움
        for (int i = 4; i < 12; i++) { // 최소 12자로 시작, 필요에 따라 더 길게
            sb.append(allChars.charAt(random.nextInt(allChars.length())));
        }

        // 최종 길이 섞기
        String password = sb.toString();
        List<Character> pwdChars = new ArrayList<>();
        for (char c : password.toCharArray()) {
            pwdChars.add(c);
        }
        java.util.Collections.shuffle(pwdChars);
        
        StringBuilder shuffledPw = new StringBuilder();
        for (char c : pwdChars) {
            shuffledPw.append(c);
        }
        return shuffledPw.toString();
    }
    
    // generateRandomSecurePassword에 사용되는 헬퍼 (필요시)
    private String generateRandomAlphanumeric(int length) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }
        return sb.toString();
    }
    
    /**
     * 마이페이지용 DTO 조회
     */
    public UserProfileDTO getMyPageInfo(String memId) {
        UserProfileDTO dto = dao.getUserProfileById(memId);
        if (dto == null) {
            throw new IllegalStateException("ID [" + memId + "] 의 회원 정보를 찾을 수 없습니다.");
        }
        return dto;
    }
    
    /**
     * memId를 사용하여 사용자의 프로필 정보를 조회합니다.
     * @param memId 조회할 사용자의 고유 ID
     * @return 조회된 프로필 정보가 담긴 ProfileDTO
     * @throws IllegalStateException 해당 ID의 사용자를 찾을 수 없을 경우
     */
    public ProfileImageDTO  getProfileByMemId(String memId) {
        // DAO에 이미 있는 getProfileByMemId 메소드를 그대로 호출합니다.
    	ProfileImageDTO profile = dao.getProfileByMemId(memId);

        if (profile == null) {
            throw new IllegalStateException("ID [" + memId + "] 에 해당하는 프로필을 찾을 수 없습니다.");
        }
        return profile;
    }



    /**
     * 통합 프로필/주소 수정 처리
     * @param dto        사용자 입력 DTO
     * @param imagePart  업로드된 이미지 Part
     * @param servletContext 서블릿 컨텍스트 (실제 경로를 얻기 위함)
     */
    public void updateProfileAndAddress(UserProfileDTO dto,
                                        Part imagePart,
                                        ServletContext servletContext) throws Exception { // <-- ServletContext 파라미터 추가
        // 1) 기본정보
        dao.updateMemberInfo(dto);

        // **여기 수정!** uploadDir을 실제 웹앱 경로로 전달
        String uploadDir = servletContext.getRealPath("/resources/img"); // <-- 여기가 중요!
        File uploadPath = new File(uploadDir);
        if (!uploadPath.exists()) {
            uploadPath.mkdirs(); // 폴더가 없으면 생성
        }

        // 2) 프로필 이미지 처리
        processProfileImage(dto.getProfile(), imagePart, uploadDir); // <-- uploadDir 전달
        dao.upsertProfileInfo(dto);

        // 3) 주소 변경
        if (dto.isAddressChanged()) {
            dao.updateMemberAddress(dto);
        }
    }

    /**
     * 프로필 이미지 처리
     * - DB에는 웹 접근 가능한 완전한 경로(예: /resources/img/파일명)를 저장
     */
    private void processProfileImage(ProfileImageDTO img,
                                     Part part,
                                     String uploadDir) throws Exception { // uploadDir 파라미터 유지
        String action = img.getPicAction();

        if ("upload".equals(action) && part != null && part.getSize() > 0) {
            // 파일 저장 (FileServiceImpl이 DB에 완전 경로를 저장할 것)
            PictureDTO pic = fileService.uploadSingleFile(part, uploadDir); // <-- uploadDir 전달
            img.setPicOrder(pic.getPicOrder());
            img.setPicDir(pic.getPicDir()); // <-- FileServiceImpl에서 반환한 완전 경로를 그대로 받음
        }
        else if ("default".equals(action)) {
            img.setPicOrder(1);
            // **** 여기가 핵심 수정 ****
            // DB에 저장될 기본 이미지 경로를 완전한 웹 접근 가능한 경로로 설정
            img.setPicDir("/resources/img/default_profile.webp"); // <-- 이렇게 변경
        }
        else if ("delete".equals(action)) {
            img.setPicOrder(null);
            img.setPicDir(null);
        }
        // keep 은 그대로
    }


    
    /**
     * 비밀번호 찾기용 아이디 조회 및 마스킹
     * @param dto PwResetDTO 객체(이메일 포함)
     * @return 마스킹된 로그인 ID 목록
     */
    public List<String> findLoginIds(PwResetDTO dto) {
        return showMeAllLoginIdsByEmail(dto.getEmail());
    }
    
    /**
     * 기존 비밀번호 입력하여 새 비밀번호로 변경
     * @param dto memId, oldPassword, newPassword 포함
     * @throws IllegalArgumentException 검증 실패 시
     */
    public void changePassword(ChangePasswordDTO dto, HttpSession session) {
        // 1. 세션에서 로그인 정보를 가져옵니다.
        SessionDTO loginData = (SessionDTO) session.getAttribute(어트리븉.로그인데이터.get());

        if (loginData == null) {
            throw new IllegalArgumentException("로그인 정보가 세션에 없습니다.");
        }
        
        // 2. 세션 정보에서 필요한 ID들을 모두 꺼냅니다.
        String memId = loginData.getMemId();
        String loginId = loginData.getLoginId(); // ◀-- loginId도 여기서 가져옵니다.

        // 3. DAO를 통해 DB에서 저장된 비밀번호를 조회합니다.
        String dbPassword = dao.findHashedPasswordById(memId);

        // 4. 입력값과 DB 값이 동일한지 비교합니다. (공백 제거 후 비교)
        if (dbPassword == null || !dbPassword.trim().equals(dto.getOldPassword().trim())) {
            System.out.println("--- 비밀번호 비교 실패 ---");
            System.out.println("사용자 입력값: [" + dto.getOldPassword() + "]");
            System.out.println("DB 저장값:    [" + dbPassword + "]");
            System.out.println("--------------------------");
            throw new IllegalArgumentException("기존 비밀번호가 일치하지 않습니다.");
        }

        // 5. 새 비밀번호 패턴 검증
        if (!dto.getNewPassword().matches("^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{8,20}$")) {
            throw new IllegalArgumentException("새 비밀번호 형식이 올바르지 않습니다.");
        }

        // 6. 기존과 동일한 비밀번호인지 확인
        if (dto.getOldPassword().equals(dto.getNewPassword())) {
            throw new IllegalArgumentException("기존 비밀번호와 동일할 수 없습니다.");
        }

        // 7. 실제 업데이트
        LoginDTO loginDto = new LoginDTO();
        loginDto.setLoginId(loginId);  // ◀-- 위에서 가져온 loginId 변수를 사용
        loginDto.setPassword(dto.getNewPassword());
        dao.updatePw(loginDto);
    }
    
    /** 
     * 로그인 아이디에 해당하는 사용자의 이메일을 변경합니다.
     * @param loginId 세션에서 꺼낸 로그인 아이디
     * @param newEmail 인증된 새 이메일
     */
    /** 로그인 아이디에 해당하는 회원의 이메일을 변경합니다. */
    public void changeEmail(String loginId, String newEmail) {
        int updated = dao.updateEmailByLoginId(loginId, newEmail);
        if (updated != 1) {
            throw new IllegalStateException("이메일 변경 실패: 업데이트된 행 수 = " + updated);
        }
    }
    
    /**
    * 해당 회원이 작성한 글 목록 조회
    * @param memId 회원 고유 ID
    * @return 작성한 글 목록
    */
   public List<PostVO> getMyPosts(String memId) {
       return dao.findPostsByMemberId(memId);
   }
   
    


}