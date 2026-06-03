package logica;

import java.time.LocalDate;

public class DTCompraWeb {
	
	private String identificador;
	private LocalDate fechaCompra;
	private float costo;
    private String asistente;
    private String edicion;
    private String tipoRegistro;
    private String evento;
    private String imagenEdicion;
    private boolean aceptada;
    
    public DTCompraWeb(String identificador, LocalDate fechaCompra, float costo, String asistente, String edicion, String tipoRegistro, String evento, String imagenEdicion, boolean aceptada) {
	   this.identificador = identificador;
	   this.fechaCompra = fechaCompra;
	   this.costo = costo;
	   this.asistente = asistente; 
	   this.edicion = edicion;
	   this.tipoRegistro = tipoRegistro;
	   this.evento = evento;
	   this.imagenEdicion = imagenEdicion;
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
    
    public String getImagenEdicion() {
    	return this.imagenEdicion;
    }

	public boolean isAceptada() {
		return aceptada;
	}

	public void setAceptada(boolean acept) {
		this.aceptada = acept;
	}
}
