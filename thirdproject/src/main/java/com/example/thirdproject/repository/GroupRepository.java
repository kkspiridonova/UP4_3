package com.example.thirdproject.repository;

import com.example.thirdproject.model.GroupModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GroupRepository extends JpaRepository<GroupModel,Long> {
}
