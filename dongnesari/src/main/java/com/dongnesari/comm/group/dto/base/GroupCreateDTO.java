package com.dongnesari.comm.group.dto.base;

/**
 * 소모임 생성용 DTO
 * (GroupBaseDTO를 상속받아 공통 필드(name, category, description)를 재사용합니다.)
 * (파일 처리는 컨트롤러에서 담당합니다.)
 */
public class GroupCreateDTO extends GroupBaseDTO { // GroupBaseDTO를 상속받음

    private String leaderId; // <--- GroupCreateDTO에만 필요한 필드

    // ***** 필수: 기본 생성자 *****
    // 프레임워크가 객체를 생성할 때 주로 사용합니다.
    public GroupCreateDTO() {
        super(); // 부모 클래스의 기본 생성자 호출
    }



    // leaderId 필드에 대한 Getter
    public String getLeaderId() {
        return leaderId;
    }

    // leaderId 필드에 대한 Setter
    public void setLeaderId(String leaderId) {
        this.leaderId = leaderId;
    }

    // ***** 필수: 객체 상태를 문자열로 표현하기 위한 toString() 메서드 *****
    // 디버깅 시 매우 유용합니다. 부모 필드는 부모의 getter를 통해 접근합니다.
    @Override
    public String toString() {
        return "GroupCreateDTO{" +
               "name='" + getName() + '\'' + // 부모 필드는 getter로 접근
               ", category='" + getCategory() + '\'' +
               ", description='" + getDescription() + '\'' +
               ", leaderId='" + leaderId + '\'' +
               '}';
    }

    // hashCode()와 equals() 메서드는 객체 비교가 필요한 경우 추가합니다.
    // (예: Set에 넣거나 Map의 키로 사용할 때)
    // 현재 DTO의 주 목적이 데이터 전달이라면 필수는 아닙니다.
}