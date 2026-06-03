package logica;

public class DTTipoRegistro {
	
	private String nombre;
	private String descripcion;
	private String nombreEvento;
	private String nombreEdicion;
	private float costo;
	private int cantCupos;
	
	public DTTipoRegistro(String nom, String desc, float costo, int cupos, String nombreEdicion, String nombreEvent) {
		this.nombre = nom;
		this.descripcion = desc;
		this.costo = costo;
		this.cantCupos = cupos;
		this.nombreEvento = nombreEvent;
		this.nombreEdicion = nombreEdicion;
	}
	
    public String getNombre() {
    		return this.nombre;
    }
    
    public String getDescripcion() {
    		return this.descripcion;
    }
    
    public float getCosto() {
    		return this.costo;
    }
    
    public int getCupos() {
    		return this.cantCupos;
    }
    public String getEdicion() {
    	return this.nombreEdicion;
    }
    public String getEvento() {
    	return this.nombreEvento;
    }
}
