package com.example.prova.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.HashMap;
import java.util.Map;

public class TratadorDeErros {

    // ---- 404 NOT FOUND: veículo ou agendamento não existe ----
    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ResponseEntity<Map<String, String>> naoEncontrado(RecursoNaoEncontradoException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("erro", e.getMessage()));
    }

    // ---- 400 BAD REQUEST: regra de negócio violada (inativo, capacidade, período) ----
    @ExceptionHandler(RegraNegocioException.class)
    public ResponseEntity<Map<String, String>> regraNegocio(RegraNegocioException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("erro", e.getMessage()));
    }

    // ---- 409 CONFLICT: horário ocupado, já cancelado, já concluído ----
    @ExceptionHandler(ConflitoException.class)
    public ResponseEntity<Map<String, String>> conflito(ConflitoException e) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("erro", e.getMessage()));
    }

    // ---- 400 BAD REQUEST: falhou alguma validação do DTO (@NotBlank, @Email, @Positive...) ----
    // O Spring lança MethodArgumentNotValidException quando o @Valid do controller encontra erro.
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> validacao(MethodArgumentNotValidException e) {
        Map<String, String> erros = new HashMap<>();
        e.getBindingResult().getFieldErrors()
                .forEach(erro -> erros.put(erro.getField(), erro.getDefaultMessage()));
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erros);
    }

    // ---- 400 BAD REQUEST: corpo da requisição ilegível ----
    // Acontece com JSON quebrado (faltou vírgula/chave), data em formato errado
    // ou um status que não existe no enum.
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, String>> jsonInvalido(HttpMessageNotReadableException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("erro", "Corpo da requisição inválido ou mal formatado"));
    }

    // ---- 400 BAD REQUEST: parâmetro da URL com tipo errado ----
    // Exemplos: /veiculos/abc (id deveria ser número) ou ?status=XYZ (não existe no enum).
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Map<String, String>> parametroInvalido(MethodArgumentTypeMismatchException e) {
        // e.getName() = nome do parâmetro que veio errado (ex.: "id" ou "status").
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("erro", "Valor inválido para o parâmetro '" + e.getName() + "'"));
    }
}
