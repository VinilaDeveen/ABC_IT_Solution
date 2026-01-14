package com.edu.abc_it_solution.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.edu.abc_it_solution.model.Depertment;

@Repository
public interface DepertmentRepository extends JpaRepository<Depertment, Long> {
    boolean existsByDeptName(String deptName);
}
