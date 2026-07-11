package pe.tecsup.project.lms.payment_service.infrastructure.web.controller.exception;

public record ErrorResponse(int status, String message, long timestamp){}