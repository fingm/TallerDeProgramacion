package logica;

import java.time.LocalDate;
import java.util.Set;

public class DTEvento {
	private String nombre;
	private String descipcion;
	private String sigla;
	private LocalDate fechaAlta;
	private Set<String> categorias;
	private Set<DTEdicion> ediciones;
	private String imagen;
	
	public DTEvento(String nombre, String descipcion, String sigla, LocalDate fechaAlta,
		Set<String> categorias, Set<DTEdicion> ediciones) {
		this.nombre = nombre;
		this.descipcion = descipcion;
		this.sigla = sigla;
		this.fechaAlta = fechaAlta;
		this.categorias = categorias;
		this.ediciones = ediciones;
		this.imagen = "";
	}

	public void setImagen(String imagen) {
		this.imagen = imagen;
	}
	
	public String getImagen() {
		return this.imagen;
	}
	 
	
	// Getters
	public String getNombre() {
		return nombre;
	}

	public String getDescipcion() {
		return descipcion;
	}

	public String getSigla() {
		return sigla;
	}

	public LocalDate getFechaAlta() {
		return fechaAlta;
	}

	public Set<String> getCategorias() {
		return categorias;
	}

	public Set<DTEdicion> getEdiciones() {
		return ediciones;
	}
}
