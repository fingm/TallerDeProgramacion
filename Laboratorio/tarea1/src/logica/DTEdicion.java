package logica;

import java.time.LocalDate;
import java.util.Set;

public class DTEdicion {
	
	private String nombre;
	private LocalDate fechaInicio;
	private LocalDate fechaFin;
	private LocalDate fechaAlta;
	private String ciudad;
	private String pais;
	private String organizador;
	private Set<String> tiposRegistros;
	private Set<DTCompra> datosCompras;
    private Set<DTPatrocinio> patrocinios;
    private String imagen;
    private EEstadoEdicion estado;
    private String evento;
    
    
    public DTEdicion(String nombre, LocalDate fini, LocalDate ffin, LocalDate falta, String ciudad, String pais, String org, Set<String> treg, Set<DTCompra> dtcomp, Set<DTPatrocinio> pat) {
    	    this.nombre = nombre;
    	    this.fechaInicio = fini;
    	    this.fechaFin = ffin;
    	    this.fechaAlta = falta;
    	    this.ciudad = ciudad;
    	    this.pais = pais;
    	    this.organizador = org;
    	    this.tiposRegistros = treg;
    	    this.datosCompras = dtcomp;
    	    this.patrocinios = pat;
    	    this.imagen = ""; 
    	    this.estado = EEstadoEdicion.INGRESADA;
     }

	public void setEvento(String evento) {
		this.evento = evento;
	}
	
	public String getEvento() {
		return  this.evento;
	}
    
	public void setImagen(String imagen) {
		this.imagen = imagen;
	}
	
	public String getImagen() {
		return this.imagen;
	}
	
	public void setEstado(EEstadoEdicion estado) {
		this.estado = estado;
	}
	
	public EEstadoEdicion getEstado() {
		return this.estado;
	}

	public String getNombre() {
    	   return this.nombre;
    }
    
    public LocalDate getFechaini() {
    	   return this.fechaInicio;
    }
    
    public LocalDate getFechaFin() {
    		return this.fechaFin;
    }
    
    public LocalDate getFechaAlta() {
    		return this.fechaAlta;
    }
    
    public String getCiudad() {
    		return this.ciudad;
    }
          
    public String getPais() {
    		return this.pais;
    }
    
    public String getOrganizador() {
    		return this.organizador;
    }
    
    public Set<String> getTiposRegistros(){
    		return this.tiposRegistros;
    }
    
    public Set<DTCompra> getDatosCompras(){
    		return this.datosCompras;
    }
    
    public Set<DTPatrocinio> getPatrocinios(){
    		return this.patrocinios;
    }
}


    
