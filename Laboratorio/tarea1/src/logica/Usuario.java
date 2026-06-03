package logica;

public class Usuario {
	private String nombre;
	private String nickname;
	private String correo;
	private String contrasenia;
	private String imagen;
	
	public Usuario(String nombre, String nickname, String correo) {
		this.nombre   = nombre;
		this.nickname = nickname;
		this.correo   = correo;
		this.imagen = "";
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
	
	public void setContrasenia(String contrasenia) {
		this.contrasenia = contrasenia;
	}
	
	public void setImagen(String imagen) {
		this.imagen = imagen;
	}
	
	public String getContrasenia() {
		return this.contrasenia;
	}
	
	public String getImagen() {
		return this.imagen;
	}
	
}
