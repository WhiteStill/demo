package com.example.demo.controller;

import java.security.Principal;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*; // PostMapping, RequestMapping, RequestParam, RestController
import com.example.demo.model.service.EnrollmentService;

@RestController // [13주차] 단계1 : 신청API (Postman · 동시신청실험용)
@RequestMapping("/api/enrollments")
public class EnrollmentApiController {
    @Autowired
    private EnrollmentService enrollmentService;

    @PostMapping // POST /api/enrollments?postIds=3 (여러개는3,4) —7주차Basic 인증으로로그인
    public Map<String, Object> enroll(@RequestParam List<Long> postIds, Principal principal) {
        int count = enrollmentService.confirm(principal.getName(), postIds); // 11주차신청확정그대로
        return Map.of("username", principal.getName(), "message", count + "개모집글신청이확정되었습니다.");
    }
}