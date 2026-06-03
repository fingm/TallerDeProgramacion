package logica;

public class DTInstitucion {
	private String nombre;
	private String descripcion;
	private String web;
	private String imagen;
	
	DTInstitucion(String nombre, String descripcion, String web){
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.web = web;
		this.imagen = "";
	}
		
	public void setImagen(String imagen) {
		this.imagen = imagen;
	}
	
	public String getImagen() {
		return this.imagen;
	}
	 
	public String getNombre() {
		return this.nombre;
	}
	
	public String getDescripcion() {
		return this.descripcion;
	}
	
	public String getWeb() {
		return this.web;
	}
}
