package org.serratec.aula03.Domain;

public class RecursoNaoEncontradoException extends RuntimeException {

	public RecursoNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}
