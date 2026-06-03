package testing;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import excepciones.ExisteEdicion;
import excepciones.ExisteEventoExcepcion;
import excepciones.ExisteUsuarioExcepcion;
import excepciones.NoExisteUsuarioExcepcion;
import logica.Categoria;
import logica.Ciudad;
import logica.DTEdicion;
import logica.Edicion;
import logica.Fabrica;
import logica.IControladorEvento;
import logica.IControladorUsuario;
import logica.ManejadorEvento;
import logica.TipoRegistro;
import logica.CargarDatos;
import logica.DTCompra;
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class comprasTest {

	 boolean datosCargados;
	 @BeforeAll
     void setUp() {
		
	 }
	
}
