package com.example.thirdproject.repository;

import com.example.thirdproject.model.GroupModel;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

public class InMemoryGroup {

    private final List<GroupModel> GROUPS = new ArrayList<>();

    public List<GroupModel> findAllGroups() {
        return GROUPS;
    }

    public GroupModel findGroupById(Long id) {
        return GROUPS.stream()
                .filter(group -> group.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public GroupModel createGroup(GroupModel group) {
        GROUPS.add(group);
        return group;
    }

    public GroupModel updateGroup(GroupModel group) {
        var index = IntStream.range(0, GROUPS.size())
                .filter(i -> GROUPS.get(i).getId().equals(group.getId()))
                .findFirst()
                .orElse(-1);

        if (index == -1) {
            return null;
        }

        GROUPS.set(index, group);
        return group;
    }

    public void deleteGroup(Long id) {
        var group = findGroupById(id);
        if (group != null) {
            GROUPS.remove(group);
        }
    }
}
