package edu.ufape.bcc.ufapesaude.negocio.basicas;

public class Historico {
	
	private Prontuario []prontuario;
	
	
	public Historico () {
		int n = 10;
		prontuario = new Prontuario[n];
	}

	public Prontuario[] getProntuario() {
		return prontuario;
	}

	public void setProntuario(Prontuario[] prontuario) {
		this.prontuario = prontuario;
	}
	
	
	

}
