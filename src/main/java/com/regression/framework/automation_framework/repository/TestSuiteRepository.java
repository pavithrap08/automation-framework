package com.regression.framework.automation_framework.repository;

import com.regression.framework.automation_framework.domain.TestSuiteEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TestSuiteRepository extends JpaRepository<TestSuiteEntity, Long> {
}
