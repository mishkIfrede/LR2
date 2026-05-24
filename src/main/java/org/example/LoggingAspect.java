package org.example;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;
@Component // превращение в spring bean
@Aspect // обработка файла как аспект
// Класс - аспект для логирования некоторых методов.
public class LoggingAspect {
    // Логирование после исполнения метода отрисовки панели.
    @AfterReturning("execution(public void org.example.ControlPanel.render())")
    public void afterReturningRenderAdvice() {
        System.out.println("=== afterReturningRenderAdvice: Control panel has rendered successfully. ===");
    }
    // Логирование в течение всего исполнения метода выполнения команды проверки кнопок.
    @Around("execution(public void org.example.ButtonCheckCommand.execute())")
    public Object aroundReturningButtonCheckCommandAdvice(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        System.out.println();
        System.out.println("aroundButtonCheckCommandAdvice: Button check process is starting...");
        System.out.println("_".repeat(80));
        Object targetMethodResult = proceedingJoinPoint.proceed();
        System.out.println("_".repeat(80));
        System.out.println("aroundReturningButtonCheckCommandAdvice: Button check has finished successfully.");
        return targetMethodResult;
    }
}
