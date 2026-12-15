package com.educenter.group.service;

import com.educenter.group.dto.GroupRequest;
import com.educenter.group.dto.GroupResponse;
import com.educenter.group.enums.GroupStatus;

import java.util.List;

/** Guruh bo'yicha biznes-mantiq. */
public interface GroupService {

    void create(GroupRequest request);

    GroupResponse getById(Integer id);

    List<GroupResponse> getAll();

    List<GroupResponse> getByCourseId(Integer courseId);

    List<GroupResponse> getByTeacherId(Integer teacherId);

    void update(Integer id, GroupRequest request);

    void changeStatus(Integer id, GroupStatus status);

    void delete(Integer id);
}
