package org.serratec.aula03.Domain;

import java.time.LocalDateTime;
import java.util.List;

public class ErroResposta {

		private int status;
		private String titulo;
		private LocalDateTime dataHora;
		private List<ErroCampo> erros;
		
		
		public ErroResposta(int status, String titulo, LocalDateTime dataHora, List<ErroCampo> erros) {
			super();
			this.status = status;
			this.titulo = titulo;
			this.dataHora = dataHora;
			this.erros = erros;
		}


		public int getStatus() {
			return status;
		}


		public void setStatus(int status) {
			this.status = status;
		}


		public String getTitulo() {
			return titulo;
		}


		public void setTitulo(String titulo) {
			this.titulo = titulo;
		}


		public LocalDateTime getDataHora() {
			return dataHora;
		}


		public void setDataHora(LocalDateTime dataHora) {
			this.dataHora = dataHora;
		}


		public List<ErroCampo> getErros() {
			return erros;
		}


		public void setErros(List<ErroCampo> erros) {
			this.erros = erros;
		}
		
		
		public static class ErroCampo{
			private String campo;
			private String mensagem;
			
			public ErroCampo(String campo, String mensagem) {
				super();
				this.campo = campo;
				this.mensagem = mensagem;
			}
			
		
		public String getCampo() {return campo;}
		public String getMensagem() {return mensagem;}
		}
		
		
		
}		
		
