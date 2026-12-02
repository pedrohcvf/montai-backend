package com.pedrohcvf.montai.backend.compartilhado.erros;

import com.pedrohcvf.montai.backend.compartilhado.erros.custom.ConflitoException;
import com.pedrohcvf.montai.backend.compartilhado.erros.custom.NaoEncontradoException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ProblemDetail tratar(IllegalArgumentException e){
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, e.getMessage());
        problema.setProperty("timestamp", Instant.now());
        return problema;
    }

    @ExceptionHandler(Exception.class)
    public ProblemDetail capturarErroGenerico(Exception e){
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(HttpStatus.INTERNAL_SERVER_ERROR, "Erro interno, tente novamente mais tarde.");
        problema.setProperty("timestamp", Instant.now());
        log.error("Erro inesperado", e);
        return problema;
    }

    @ExceptionHandler(NaoEncontradoException.class)
    public ProblemDetail naoEncontradoException(NaoEncontradoException e){
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
        problema.setProperty("timestamp", Instant.now());
        return problema;
    }

    @ExceptionHandler(ConflitoException.class)
    public ProblemDetail conflitoException(ConflitoException e){
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
        problema.setProperty("timestamp", Instant.now());
        return problema;
    }

    // Erros do @Valid: substitui o tratamento genérico da classe-mãe
    // para devolver a mensagem de cada campo inválido.
    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex, HttpHeaders headers,
            HttpStatusCode status, WebRequest request) {

        Map<String, String> erros = new LinkedHashMap<>();
        for (FieldError erro : ex.getBindingResult().getFieldErrors()) {
            erros.put(erro.getField(), erro.getDefaultMessage());
        }

        ProblemDetail problema = ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST, "Um ou mais campos estão inválidos.");
        problema.setProperty("erros", erros);
        problema.setProperty("timestamp", Instant.now());

        return ResponseEntity.badRequest().body(problema);
    }

}
