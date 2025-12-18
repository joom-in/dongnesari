package com.dongnesari.comm.group.dto.base;

public class GroupBaseDTO {
    private String id; // 그룹의 고유 식별자 (id로 통일)
    // private String GroupId; // <--- 이 필드를 삭제합니다.
    
    private String description; //
    private String name; //
    private String category; //
    
    public GroupBaseDTO() {}

    // 필요하다면 모든 필드를 받는 생성자 추가 (선택 사항)
    public GroupBaseDTO(String id, String name, String category, String description) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.description = description;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    // GroupId getter/setter는 id 필드를 사용하도록 변경
    public String getGroupId() { return id; } // <--- id 필드를 반환하도록
    public void setGroupId(String groupId) { this.id = groupId; } // <--- id 필드를 설정하도록

    @Override
    public String toString() {
        return "GroupBaseDTO{" +
               "id='" + id + '\'' +
               ", name='" + name + '\'' +
               ", category='" + category + '\'' +
               ", description='" + description + '\'' +
               '}';
    }
}