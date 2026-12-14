package br.com.painelofertas.infrastructure.web.handler;

import br.com.painelofertas.application.usecase.auth.CredenciaisInvalidasException;
import br.com.painelofertas.domain.comum.OperacaoNaoPermitidaException;
import br.com.painelofertas.domain.comum.RecursoNaoEncontradoException;
import br.com.painelofertas.domain.comum.RegraNegocioException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.LinkedHashMap;
import java.util.Map;

/** Converte exceções em respostas Problem Details (RFC 9457) com mensagens em português. */
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    ProblemDetail validacao(MethodArgumentNotValidException excecao) {
        ProblemDetail problema = problema(HttpStatus.BAD_REQUEST, "Dados inválidos",
                "Verifique os campos informados.");
        Map<String, String> erros = new LinkedHashMap<>();
        for (FieldError erro : excecao.getBindingResult().getFieldErrors()) {
            erros.putIfAbsent(erro.getField(), erro.getDefaultMessage());
        }
        problema.setProperty("erros", erros);
        return problema;
    }

    @ExceptionHandler({HttpMessageNotReadableException.class, MethodArgumentTypeMismatchException.class})
    ProblemDetail requisicaoMalFormada(Exception excecao) {
        return problema(HttpStatus.BAD_REQUEST, "Requisição inválida",
                "O corpo ou os parâmetros da requisição estão em formato inválido.");
    }

    @ExceptionHandler(CredenciaisInvalidasException.class)
    ProblemDetail credenciais(CredenciaisInvalidasException excecao) {
        return problema(HttpStatus.UNAUTHORIZED, "Não autenticado", excecao.getMessage());
    }

    @ExceptionHandler({OperacaoNaoPermitidaException.class, AccessDeniedException.class})
    ProblemDetail naoPermitida(RuntimeException excecao) {
        return problema(HttpStatus.FORBIDDEN, "Operação não permitida", excecao.getMessage());
    }

    @ExceptionHandler(RecursoNaoEncontradoException.class)
    ProblemDetail naoEncontrado(RecursoNaoEncontradoException excecao) {
        return problema(HttpStatus.NOT_FOUND, "Não encontrado", excecao.getMessage());
    }

    @ExceptionHandler(RegraNegocioException.class)
    ProblemDetail regraNegocio(RegraNegocioException excecao) {
        return problema(HttpStatus.UNPROCESSABLE_CONTENT, "Regra de negócio violada", excecao.getMessage());
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    ProblemDetail integridade(DataIntegrityViolationException excecao) {
        return problema(HttpStatus.CONFLICT, "Conflito de dados",
                "O registro conflita com outro já existente.");
    }

    private static ProblemDetail problema(HttpStatus status, String titulo, String detalhe) {
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(status, detalhe);
        problema.setTitle(titulo);
        return problema;
    }
}
