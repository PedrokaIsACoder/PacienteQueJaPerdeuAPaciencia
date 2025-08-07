package edu.ufape.bcc.ufapesaude.fachada;

import edu.ufape.bcc.ufapesaude.negocio.CadastroPaciente;
import edu.ufape.bcc.ufapesaude.negocio.NomePacienteVazioException;
import edu.ufape.bcc.ufapesaude.negocio.basicas.Paciente;

public class Fachada {
	
	CadastroPaciente cadastroPaciente = new CadastroPaciente();
	//CadastroFuncionario
	//CadastroQuarto
	//CadastroMedicamento
	
	
	public void cadastrarPaciente (Paciente paciente) 
	throws NomePacienteVazioException{
		this.cadastroPaciente.cadastrarPaciente(paciente);
	}
	
	//internarPaciente
	//emitirReceitaMedicamento
	

}
