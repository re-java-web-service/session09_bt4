package com.bai1;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Aspect
@Component
@Slf4j
public class SystemFailureMonitorAspect {

    @AfterThrowing(
            pointcut = "execution(* com.bai1.service.OrderService.*(..))",
            throwing = "ex"
    )
    public void monitorFailure(Exception ex) {

        try {

            String requestId = UUID.randomUUID().toString();

            MDC.put("requestId", requestId);

            log.error(
                    "System failure detected. requestId={}",
                    requestId,
                    ex
            );

        } finally {

            MDC.clear();

        }
    }
}