package com.educenter.group.repository;

import com.educenter.group.entity.Group;
import org.springframework.data.jpa.repository.JpaRepository;

/** Group uchun baza so'rovlari. JpaRepository'dan meros oladi. */
public interface GroupRepository extends JpaRepository<Group, Integer> {
}
