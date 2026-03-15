package com.cfs.JPA02.Repo;

import com.cfs.JPA02.Entity.Students;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepo extends JpaRepository<Students, Integer> {
}
