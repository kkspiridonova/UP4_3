package com.example.thirdproject.service;

import com.example.thirdproject.model.GroupModel;
import com.example.thirdproject.repository.GroupRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GroupServiceImpl implements GroupService {

    private final GroupRepository groupRepository;

    public GroupServiceImpl(GroupRepository groupRepository) {
        this.groupRepository = groupRepository;
    }

    @Override
    public List<GroupModel> findAllGroups() {
        return groupRepository.findAll();
    }

    @Override
    public GroupModel createGroup(GroupModel group) {
        return groupRepository.save(group);
    }

    @Override
    public GroupModel updateGroup(GroupModel group) {
        return groupRepository.save(group);
    }

    @Override
    public GroupModel findGroupById(Long id) {
        return groupRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteGroup(Long id) {
        groupRepository.deleteById(id);
    }
}
