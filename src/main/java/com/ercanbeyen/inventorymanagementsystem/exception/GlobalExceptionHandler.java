package com.ercanbeyen.inventorymanagementsystem.exception;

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
        return GraphqlErrorBuilder.newError(environment)
                .errorType(ErrorType.NOT_FOUND)
                .message(exception.getMessage())
                .extensions(Map.of("code", "ENTITY_NOT_FOUND"))
                .build();
    }

    @GraphQlExceptionHandler(DataIntegrityViolationException.class)
    public GraphQLError handleConflict(DataIntegrityViolationException exception, DataFetchingEnvironment environment) {
        return GraphqlErrorBuilder.newError(environment)
                .errorType(ErrorType.BAD_REQUEST)
                .message("Violation of a registration constraint (unique field or related record error).")
                .extensions(Map.of("code", "DATA_INTEGRITY_VIOLATION"))
                .build();
    }

    @GraphQlExceptionHandler()
    public GraphQLError handleViolation(ConstraintViolationException exception, DataFetchingEnvironment environment) {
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

        return GraphqlErrorBuilder.newError(environment)
                .errorType(ErrorType.BAD_REQUEST)
                .message("Validation error")
                .extensions(extensions)
                .build();
    }

    @GraphQlExceptionHandler(Exception.class)
    public GraphQLError handleInternalServerError(Exception exception, DataFetchingEnvironment environment) {
        log.error("Unexpected error: {}", exception.getMessage());
        return GraphqlErrorBuilder.newError(environment)
                .errorType(ErrorType.INTERNAL_ERROR)
                .message("An unexpected error occurred on the server.")
                .extensions(Map.of("code", "INTERNAL_SERVER_ERROR"))
                .build();
    }
}
