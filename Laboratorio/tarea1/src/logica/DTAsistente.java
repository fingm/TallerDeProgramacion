package logica;

import java.time.LocalDate;
import java.util.Set;

public class DTAsistente extends DTUsuario {
	private String apellido;
	private LocalDate fechaNacimiento;
	private Set<DTCompra> compras;
	private String institucion;
	

	
	public DTAsistente(String nombre, String nickname, String correo, String apellido, LocalDate fechaNacimiento, Set<DTCompra> compras, Institucion institucion) {
		super(nombre, nickname, correo);
		this.apellido = apellido; 
		this.fechaNacimiento = fechaNacimiento;
		this.compras = compras; 
		if (institucion==null) {
			this.institucion = "";
		}else {
			this.institucion = institucion.getNombre();
		}
	}	
	// temporal 
	/*public DTAsistente(String nombre, String nickname, String correo,String apellido,DTFecha fechaNacimiento,Institucion institucion) {
		super(nombre, nickname, correo);
		this.apellido = apellido;
		this.fechaNacimiento = LocalDate.of(fechaNacimiento.getAnio(),fechaNacimiento.getMes(),fechaNacimiento.getdia() );
		if (institucion==null) {
			this.institucion = "";
		}else {
			this.institucion = institucion.getNombre();
		}
	}*/
	 
	
	public String getApellido() {
		return this.apellido;
	}
	
	public LocalDate getFechaNacimiento() {
		return this.fechaNacimiento;
	}
	public String getInstitucion() {
		if (this.institucion == null) {
			return "";
		}
		return this.institucion;
	}
	public Set<DTCompra> getCompra(){
		return compras;
	}

}
