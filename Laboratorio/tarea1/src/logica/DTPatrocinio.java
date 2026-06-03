package logica;

import java.time.LocalDate;

public class DTPatrocinio {
	private float aporteEconomico;
	private String codigo;
	private LocalDate fecha;
	private int cantGratis;
	private ENivelPatrocinio nivel;
	
	public DTPatrocinio(float aporteEconomico, String codigo, LocalDate fecha, int cantGratis, ENivelPatrocinio nivel) {
		this.aporteEconomico = aporteEconomico;
		this.codigo = codigo; 
		this.fecha = fecha;
		this.cantGratis = cantGratis;
		this.nivel = nivel;
	}
	
	public float getAporte() {
		return this.aporteEconomico;
	}
	
	public String getCodigo() {
		return this.codigo;
	}
	
	public LocalDate getDTFecha() {
		return this.fecha;
	}
	
	public int getCantGratis() {
		return this.cantGratis;
	}
	
	public ENivelPatrocinio getNivelPatrocinio() {
		return this.nivel;
	}
}
