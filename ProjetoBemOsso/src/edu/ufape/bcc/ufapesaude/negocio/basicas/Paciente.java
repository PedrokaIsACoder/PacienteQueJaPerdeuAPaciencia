package edu.ufape.bcc.ufapesaude.negocio.basicas;
import java.util.Date;

public class Paciente {//Classe Paciente, Tipo de dado Paciente

	private String nome;
	private String cpf;
	private Date dataNascimento;
	private double peso; 
	private int altura;
	private Historico historico;
	
	public Paciente () {
		this.nome = "Sem nome";
		this.cpf = "";
		this.dataNascimento = new Date();
		this.peso = 70;
		this.altura = 165;
		this.historico = new Historico();
	}
	
	public Paciente (String nome, String cpf, Date dataNascimento, 
			double peso, int altura, Historico historico) {
		
		this.nome = nome;
		this.cpf = cpf;
		this.dataNascimento = dataNascimento;
		this.peso = peso;
		this.altura = altura;
		this.historico = historico;
		
	}
		
	public String getNome() {
		return this.nome;
	}
	
	public void setNome (String nome) {
		if (nome != null) {
			this.nome = nome;
		}
	}
		
	
	public Date getDataNascimento() {
		return this.dataNascimento;
	}

	public void setDataNascimento(Date dataNascimento) {
		if (dataNascimento!= null) {
			this.dataNascimento = dataNascimento;
		}
	}

	public double getPeso() {
		return this.peso;
	}

	public void setPeso(double peso) {
		if (peso > 0) {
			this.peso = peso;
		}
	}

	public int getAltura() {
		return altura;
	}

	public void setAltura(int altura) {
		if (altura > 0) {
			this.altura = altura;
		}
	}

	
	
	public Historico getHistorico() {
		return historico;
	}

	public void setHistorico(Historico historico) {
		this.historico = historico;
	}

	public int calcularIdade (Date data) {
		
		//Calcular idade, substraindo data de dataNascimento
		
		return 0;
	}
	
	@Override
	public String toString () {
		String resultado = "";
		resultado += "Nome do paciente: "+this.nome+ ", ";
		resultado += "Peso do paciente: "+this.peso+ " ";
		
		return resultado;
	}
	
	public boolean equals (Paciente p) {
		if (this == p) {
			return true;
		}
		
		boolean resultado = this.cpf.equals(p.cpf);		
		return resultado;
	}
	
	public static void main (String []args) {
		Paciente p0 = new Paciente("José", "111.222.333-44",
				new Date(), 90.0, 175, new Historico());
		
		Paciente p1 = new Paciente("Joselito", "111.222.333-45",
				new Date(), 90.0, 175, new Historico());
		
		System.out.println(p0);
		System.out.println(p1.toString());
		
		System.out.println("Comparação de objetos: ");
		
		if (p0.equals(p1)) {
			System.out.println("Objetos iguais");
		} else {
			System.out.println("Objetos diferentes");
		}
	}
}


