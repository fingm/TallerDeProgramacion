package logica;

import java.time.LocalDate;

public class DTCompra {
	
	private String identificador;
	private LocalDate fechaCompra;
	private float costo;
    private String asistente;
    private String edicion;
    private String tipoRegistro;
    private String evento;
    private boolean aceptada;
    
    public DTCompra(String ide, LocalDate fechaCompra, float costo, String asistente, String edicion, String tipoRegistro, String evento, boolean aceptada) {
		this.identificador = ide;
	   this.fechaCompra = fechaCompra;
	   this.costo = costo;
	   this.asistente = asistente; 
	   this.edicion = edicion;
	   this.tipoRegistro = tipoRegistro;
	   this.evento = evento;
	   this.aceptada = aceptada;
    }
    
    public String getId() {
 	   return this.identificador;
 }
    
    public LocalDate getFecha() {
    	   return this.fechaCompra;
    }
    
    public float getCosto() {
    	   return this.costo;
    }
    
    public String getAsistente() {
    	   return this.asistente;
    }
    
    public String getEdicion() {
    	   return this.edicion;
    }
    
    public String getTipoRegistro() {
    	   return this.tipoRegistro;
    }
    
    public String getEvento() {
    	return this.evento;
    }

	public boolean isAceptada() {
		return aceptada;
	}

	public void setAceptada(boolean aceptada) {
		this.aceptada = aceptada;
	}
}

