package edu.ufape.bcc.ufapesaude.ui;
import java.util.Date;

import edu.ufape.bcc.ufapesaude.fachada.Fachada;
import edu.ufape.bcc.ufapesaude.negocio.NomePacienteVazioException;
import edu.ufape.bcc.ufapesaude.negocio.basicas.Paciente;

public class Sistema {
	
	public static void main(String[] args) {
		Fachada fachada = new Fachada();
		
		Paciente p1 = new Paciente();
		p1.setNome("");
		p1.setAltura(188);
		p1.setPeso(95);
		p1.setDataNascimento(new Date());
		
		try {
			fachada.cadastrarPaciente(p1);
			System.out.println("Paciente cadastrado com sucesso"); //quando não ocorrer erro
		} catch (NomePacienteVazioException exception) {
			System.out.println("O paciente precisa ter um nome cadastrado");
		}
		
	}

}
