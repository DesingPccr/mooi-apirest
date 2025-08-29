//package com.mooi.service.catalog.service;
//
//@Aspect
//@Component
//public class PreAuthorizeLoggerAspect {
//
//    private static final Logger logger = LogManager.getLogger(PreAuthorizeLoggerAspect.class);
//
//    @Before("@annotation(preAuth)")
//    public void logPreAuthorize(JoinPoint joinPoint, PreAuthorize preAuth) {
//        logger.info("Método: {} | Restricción: {}",
//                joinPoint.getSignature().toShortString(),
//                preAuth.value());
//    }
//}
