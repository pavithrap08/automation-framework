package com.regression.framework.automation_framework.service;

import com.regression.framework.automation_framework.domain.TestCaseEntity;
import com.regression.framework.automation_framework.dto.TestCreateRequest;
import com.regression.framework.automation_framework.dto.TestResponse;
import com.regression.framework.automation_framework.exception.NotFoundException;
import com.regression.framework.automation_framework.repository.TestCaseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TestCaseService {

    private final TestCaseRepository repo;

    public TestCaseService(TestCaseRepository repo) {
        this.repo = repo;
    }

    public TestResponse integrate(TestCreateRequest req) {
        TestCaseEntity e = new TestCaseEntity();
        e.setName(req.getName());
        e.setType(req.getType());
        e.setClassName(req.getClassName());
        e.setMethodName(req.getMethodName());
        e.setEndpoint(req.getEndpoint());
        e.setEnabled(req.getEnabled() == null || req.getEnabled());

        TestCaseEntity saved = repo.save(e);
        return toResponse(saved);
    }

    public TestResponse getById(Long id) {
        TestCaseEntity e = repo.findById(id).orElseThrow(() -> new NotFoundException("Test not found: " + id));
        return toResponse(e);
    }

    public List<TestResponse> listAll() {
        return repo.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(Long id) {
        if (!repo.existsById(id)) throw new NotFoundException("Test not found: " + id);
        repo.deleteById(id);
    }

    private TestResponse toResponse(TestCaseEntity e) {
        TestResponse r = new TestResponse();
        r.setId(e.getId());
        r.setName(e.getName());
        r.setType(e.getType());
        r.setClassName(e.getClassName());
        r.setMethodName(e.getMethodName());
        r.setEndpoint(e.getEndpoint());
        r.setEnabled(e.isEnabled());
        r.setCreatedAt(e.getCreatedAt());
        return r;
    }
}
