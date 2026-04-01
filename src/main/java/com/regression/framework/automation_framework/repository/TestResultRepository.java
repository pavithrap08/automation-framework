package com.regression.framework.automation_framework.repository;

import com.regression.framework.automation_framework.domain.TestResultEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TestResultRepository extends JpaRepository<TestResultEntity, Long> {
    List<TestResultEntity> findByTestCaseId(Long testCaseId);
}
