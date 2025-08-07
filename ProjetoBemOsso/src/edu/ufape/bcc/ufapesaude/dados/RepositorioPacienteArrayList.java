package edu.ufape.bcc.ufapesaude.dados;

import java.util.ArrayList;

import edu.ufape.bcc.ufapesaude.negocio.basicas.Paciente;

public class RepositorioPacienteArrayList {
	
	private ArrayList<Paciente> pacientes = new ArrayList();
	
	
	public void inserirPaciente (Paciente paciente) {		
		this.pacientes.add(paciente);		
	}

}
