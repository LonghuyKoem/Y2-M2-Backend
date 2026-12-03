    package kh.edu.istad.rest_api.exception;


    import org.springframework.http.ResponseEntity;
    import org.springframework.web.bind.annotation.ExceptionHandler;
    import org.springframework.web.bind.annotation.RestControllerAdvice;
    import org.springframework.web.server.ResponseStatusException;

    import java.time.LocalDateTime;

    @RestControllerAdvice
    public class GlobalExceptionHandler {

        @ExceptionHandler(ResponseStatusException.class)
        public ResponseEntity<?> handleResponseStatusException(ResponseStatusException e){
            RestErrorResponse<?> response = RestErrorResponse.builder()

                    .message("Business logic error, please check")
                    .status(e.getStatusCode().value())
                    .timestamp(LocalDateTime.now())
                    .details(e.getReason())
                    .build();
            return ResponseEntity.status(e.getStatusCode())
                    .body(response);
        }
    }
