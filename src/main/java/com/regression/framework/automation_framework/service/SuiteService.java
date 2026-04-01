package com.regression.framework.automation_framework.service;

import com.regression.framework.automation_framework.domain.TestCaseEntity;
import com.regression.framework.automation_framework.domain.TestSuiteEntity;
import com.regression.framework.automation_framework.dto.SuiteCreateRequest;
import com.regression.framework.automation_framework.exception.NotFoundException;
import com.regression.framework.automation_framework.repository.TestCaseRepository;
import com.regression.framework.automation_framework.repository.TestSuiteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SuiteService {

    private final TestSuiteRepository suiteRepo;
    private final TestCaseRepository testRepo;

    public SuiteService(TestSuiteRepository suiteRepo, TestCaseRepository testRepo) {
        this.suiteRepo = suiteRepo;
        this.testRepo = testRepo;
    }

    public TestSuiteEntity createSuite(SuiteCreateRequest req) {
        TestSuiteEntity s = new TestSuiteEntity();
        s.setName(req.getName());
        s.setDescription(req.getDescription());
        return suiteRepo.save(s);
    }

    public List<TestSuiteEntity> listSuites() {
        return suiteRepo.findAll();
    }

    public TestSuiteEntity getSuite(Long id) {
        return suiteRepo.findById(id).orElseThrow(() -> new NotFoundException("Suite not found: " + id));
    }

    @Transactional
    public TestSuiteEntity addTestToSuite(Long suiteId, Long testId) {
        TestSuiteEntity suite = suiteRepo.findById(suiteId)
                .orElseThrow(() -> new NotFoundException("Suite not found: " + suiteId));
        TestCaseEntity test = testRepo.findById(testId)
                .orElseThrow(() -> new NotFoundException("Test not found: " + testId));

        suite.getTestCases().add(test);
        return suite;
    }
}
