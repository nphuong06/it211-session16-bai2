package com.example.bai2.aspect;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.aspectj.lang.JoinPoint;

import java.time.LocalDateTime;

@Component
@Aspect
public class AuditLogAspect {
    @After("execution(* com.example.bai2.controller.EmployeeController.getEmployees(..))")
    public void logEmployeeAccess(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();

        String username = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        String time = LocalDateTime.now().toString();

        System.out.println(
                "[AUDIT LOG] Tài khoản '" + username +
                        "' đã gọi hàm '" + methodName +
                        "' vào lúc " + time
        );
    }
}
