package com.ercanbeyen.inventorymanagementsystem.exception.advice;

import com.ercanbeyen.inventorymanagementsystem.exception.EntityExistsException;
import com.ercanbeyen.inventorymanagementsystem.exception.EntityNotFoundException;
import graphql.GraphQLError;
import graphql.GraphqlErrorBuilder;
import graphql.schema.DataFetchingEnvironment;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.graphql.data.method.annotation.GraphQlExceptionHandler;
import org.springframework.graphql.execution.ErrorType;
import org.springframework.web.bind.annotation.ControllerAdvice;

import java.util.List;
import java.util.Map;

@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {
    @GraphQlExceptionHandler(EntityNotFoundException.class)
    public GraphQLError handleNotFound(EntityNotFoundException exception, DataFetchingEnvironment environment) {
        return constructErrorResponse(
                ErrorType.NOT_FOUND,
                exception.getMessage(),
                Map.of("code", "ENTITY_NOT_FOUND"),
                environment
        );
    }

    @GraphQlExceptionHandler(EntityExistsException.class)
    public GraphQLError handleEntityExists(EntityExistsException exception, DataFetchingEnvironment environment) {
        return constructErrorResponse(
                ErrorType.BAD_REQUEST,
                exception.getMessage(),
                Map.of("code", "ENTITY_ALREADY_EXISTS"),
                environment
        );
    }

    @GraphQlExceptionHandler(DataIntegrityViolationException.class)
    public GraphQLError handleDataIntegrityViolation(DataIntegrityViolationException exception, DataFetchingEnvironment environment) {
        log.error("Violation error: {}",exception.getMessage());

        return constructErrorResponse(
                ErrorType.BAD_REQUEST,
                "Violation of a registration constraint (unique field or related record error).",
                Map.of("code", "DATA_INTEGRITY_VIOLATION"),
                environment
        );
    }

    @GraphQlExceptionHandler(ConstraintViolationException.class)
    public GraphQLError handleConstraintViolation(ConstraintViolationException exception, DataFetchingEnvironment environment) {
        List<Map<String, String>> violations = exception.getConstraintViolations()
                .stream()
                .map(constraintViolation -> Map.of(
                        "field", constraintViolation.getPropertyPath().toString(),
                        "message", constraintViolation.getMessage()
                )).toList();

        Map<String, Object> extensions = Map.of(
                "code", "VALIDATION_ERROR",
                "violations", violations
        );

        return constructErrorResponse(
                ErrorType.BAD_REQUEST,
                "Validation error",
                extensions,
                environment
        );
    }

    @GraphQlExceptionHandler(Exception.class)
    public GraphQLError handleInternalServerError(Exception exception, DataFetchingEnvironment environment) {
        log.error("Unexpected error: {}", exception.getMessage());

        Map<String, Object> extensions = Map.of("code", "INTERNAL_SERVER_ERROR");

        return constructErrorResponse(
                ErrorType.INTERNAL_ERROR,
                "An unexpected error occurred on the server.",
                extensions,
                environment
        );
    }

    private static GraphQLError constructErrorResponse(ErrorType errorType, String message, Map<String, Object> extensions, DataFetchingEnvironment environment) {
        return GraphqlErrorBuilder.newError(environment)
                .errorType(errorType)
                .message(message)
                .extensions(extensions)
                .build();
    }
}
