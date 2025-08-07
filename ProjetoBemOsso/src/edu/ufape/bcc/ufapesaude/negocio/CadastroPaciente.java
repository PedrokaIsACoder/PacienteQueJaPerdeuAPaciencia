package edu.ufape.bcc.ufapesaude.negocio;

import edu.ufape.bcc.ufapesaude.dados.RepositorioPacienteArrayList;
import edu.ufape.bcc.ufapesaude.negocio.basicas.Paciente;

public class CadastroPaciente {
	
	RepositorioPacienteArrayList repositorioPaciente = new RepositorioPacienteArrayList();

	public void cadastrarPaciente (Paciente paciente) throws NomePacienteVazioException {
		
		if (paciente.getNome()==null || paciente.getNome().isEmpty()) {
			throw new NomePacienteVazioException();
		} 
		
		repositorioPaciente.inserirPaciente(paciente);
				
	}
	
}
