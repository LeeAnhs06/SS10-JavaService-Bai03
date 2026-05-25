package org.example.ss10javaservicebai03.aspect;

import java.util.concurrent.TimeUnit;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.hibernate.exception.LockTimeoutException;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class PerformanceAspect {

    @Around("execution(* org.example.ss10javaservicebai03.service.InventoryService.*(..))")
    public Object monitor(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.nanoTime();
        try {
            Object result = joinPoint.proceed();
            long time = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - start);
            if (time > 500) {
                log.warn("[Performance Alert] Hàm {} quá chậm ({} ms)", joinPoint.getSignature().getName(), time);
            } else {
                log.info("Hàm {} chạy mất {} ms", joinPoint.getSignature().getName(), time);
            }
            return result;
        } catch (DataAccessException | LockTimeoutException ex) {
            log.error("Lỗi hệ thống ở hàm {}: {}", joinPoint.getSignature().getName(), ex.getMessage(), ex);
            throw ex;
        } catch (RuntimeException ex) {
            log.warn("Lỗi nghiệp vụ ở hàm {}: {}", joinPoint.getSignature().getName(), ex.getMessage());
            throw ex;
        }
    }
}

