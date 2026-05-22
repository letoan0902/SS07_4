package org.example.ss7_04.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.util.Arrays;

@Aspect
@Component
public class ExceptionLoggingAspect {

    private static final String LOG_FILE = "error-audit.log";

    @AfterThrowing(pointcut = "execution(* org.example.ss7_04.service..*(..))", throwing = "ex")
    public void logServiceException(JoinPoint joinPoint, Exception ex) {
        String methodName = joinPoint.getSignature().toShortString();
        String args = Arrays.toString(joinPoint.getArgs());
        String timestamp = LocalDateTime.now().toString();

        String logEntry = String.format("[%s] METHOD: %s | ARGS: %s | EXCEPTION: %s - %s",
                timestamp, methodName, args, ex.getClass().getSimpleName(), ex.getMessage());

        try (PrintWriter writer = new PrintWriter(new FileWriter(LOG_FILE, true))) {
            writer.println(logEntry);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
