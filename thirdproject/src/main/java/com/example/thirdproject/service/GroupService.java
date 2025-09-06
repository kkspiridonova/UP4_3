package com.example.thirdproject.service;

import com.example.thirdproject.model.GroupModel;
import java.util.List;

public interface GroupService {
    List<GroupModel> findAllGroups();
    GroupModel createGroup(GroupModel group);
    GroupModel updateGroup(GroupModel group);
    GroupModel findGroupById(Long id);
    void deleteGroup(Long id);
}
