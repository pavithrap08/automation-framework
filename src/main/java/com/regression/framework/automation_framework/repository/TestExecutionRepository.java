package com.regression.framework.automation_framework.repository;

import com.regression.framework.automation_framework.domain.TestExecutionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TestExecutionRepository extends JpaRepository<TestExecutionEntity, Long> {
    List<TestExecutionEntity> findBySuiteId(Long suiteId);
}
