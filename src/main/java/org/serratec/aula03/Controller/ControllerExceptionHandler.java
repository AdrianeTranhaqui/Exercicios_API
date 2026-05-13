package org.serratec.aula03.Controller;

import java.time.LocalDateTime;
import java.util.Collections;
import org.serratec.aula03.Domain.ErroResposta;
import org.serratec.aula03.Domain.RecursoNaoEncontradoException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ControllerExceptionHandler {
	
	@ExceptionHandler(RecursoNaoEncontradoException.class)
	public ResponseEntity<ErroResposta> handleNaoEncontrado(RecursoNaoEncontradoException ex) {

	    ErroResposta resposta = new ErroResposta(
	        404,
	        ex.getMessage(),
	        LocalDateTime.now(),
	        Collections.emptyList()
	    );

	    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(resposta);
	}
}
