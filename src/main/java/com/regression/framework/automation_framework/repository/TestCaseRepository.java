package com.regression.framework.automation_framework.repository;

import com.regression.framework.automation_framework.domain.TestCaseEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TestCaseRepository extends JpaRepository<TestCaseEntity, Long> {
}
