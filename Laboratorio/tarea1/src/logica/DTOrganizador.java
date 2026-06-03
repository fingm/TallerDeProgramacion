package logica;

import java.util.HashSet;
import java.util.Set;

public class DTOrganizador extends DTUsuario {
	private String descripcion;
	private String paginaWeb;
	private Set<DTEdicion> ediciones;
	
	public DTOrganizador(String nombre, String nickname, String correo, String descripcion, String paginaWeb) {
		super(nombre, nickname, correo);
		this.descripcion = descripcion;
		this.paginaWeb = paginaWeb;
		this.ediciones = new HashSet<DTEdicion>();
	}
	
	public void setEdiciones(Set<DTEdicion> edis) {
		this.ediciones = edis;
	}
	
	public Set<DTEdicion> getEdiciones(){
		return this.ediciones; 
	}
	
	public String getDescripcion() {
		return this.descripcion;
	}
	
	public String getPaginaWeb() {
		return this.paginaWeb;
	}
}
