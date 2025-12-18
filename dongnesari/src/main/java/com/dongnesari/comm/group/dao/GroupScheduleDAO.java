package com.dongnesari.comm.group.dao;

import java.util.List;
import com.dongnesari.comm.group.dto.GroupScheduleDTO;

/**
 * 모임 일정 정보 관련 DAO 인터페이스
 */
public interface GroupScheduleDAO {
    List<GroupScheduleDTO> selectByGroup(String groupId);
    int insertSchedule(GroupScheduleDTO dto);
    int deleteSchedule(String scheduleId);
    
    List<GroupScheduleDTO> selectSchedulesByGroupId(String groupId);
    
  
}
