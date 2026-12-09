package com.codingshuttle.spring_boot_practice.excercises.module5.repository;

import com.codingshuttle.spring_boot_practice.excercises.module5.entity.Session;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SessionRepository extends JpaRepository<Session, Long> {
}
