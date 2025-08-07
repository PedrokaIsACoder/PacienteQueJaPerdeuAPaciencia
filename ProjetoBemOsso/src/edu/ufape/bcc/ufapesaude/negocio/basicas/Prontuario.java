package edu.ufape.bcc.ufapesaude.negocio.basicas;
import java.util.Date;

public class Prontuario {
	
	private Paciente paciente;
	private Date dataInternacao;
	private String diagnostico;
	private PressaoArterial pressaoAdmissao;
	private double temperaturaAdmissao;
	
	
	public Paciente getPaciente() {
		return paciente;
	}
	
	public void setPaciente(Paciente paciente) {
		this.paciente = paciente;
	}
	
	public Date getDataInternacao() {
		return dataInternacao;
	}
	
	public void setDataInternacao(Date dataInternacao) {
		this.dataInternacao = dataInternacao;
	}
	public String getDiagnostico() {
		return diagnostico;
	}
	public void setDiagnostico(String diagnostico) {
		this.diagnostico = diagnostico;
	}
	
	public PressaoArterial getPressaoAdmissao() {
		return pressaoAdmissao;
	}
	
	public void setPressaoAdmissao(PressaoArterial pressaoAdmissao) {
		this.pressaoAdmissao = pressaoAdmissao;
	}
	
	public double getTemperaturaAdmissao() {
		return temperaturaAdmissao;
	}
	
	public void setTemperaturaAdmissao(double temperaturaAdmissao) {
		this.temperaturaAdmissao = temperaturaAdmissao;
	}
	
	

}
