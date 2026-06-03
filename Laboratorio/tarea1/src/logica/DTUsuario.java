package logica;

public class DTUsuario {
	private String nombre;
	private String nickname;
	private String correo;
	private String imagen;
	
	public DTUsuario(String nombre, String nickname, String correo) {
		this.nombre   = nombre;
		this.nickname = nickname;
		this.correo   = correo;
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
	 
	public String getNickName() {
		return this.nickname;
	}
	
	public String getCorreo() {
		return this.correo;
	}
	
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
}
