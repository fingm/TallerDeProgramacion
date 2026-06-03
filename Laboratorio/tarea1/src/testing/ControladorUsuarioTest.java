package testing;

import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import excepciones.ExisteInstitucionExcepcion;
import excepciones.ExisteUsuarioExcepcion;
import excepciones.FechaNacimientoPosteriorExcepcion;
import excepciones.NoExisteUsuarioExcepcion;
import excepciones.NoTieneCupo;
import excepciones.YaTieneCompra;
import logica.Asistente;
import logica.CargarDatos;
import logica.DTAsistente;
import logica.DTCompra;
import logica.DTInstitucion;
import logica.DTOrganizador;
import logica.DTUsuario;
import logica.ENivelPatrocinio;
import logica.Fabrica;
import logica.IControladorEvento;
import logica.IControladorUsuario;
import logica.Institucion;
import logica.ManejadorUsuario;
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class ControladorUsuarioTest {

	static LocalDate fecha1;
	static LocalDate fecha2;
	static boolean datosCargados;
	Fabrica fabrica = Fabrica.getInstance();
	IControladorUsuario icu = fabrica.getIControladorUsuario();
	IControladorEvento ice = fabrica.getIControladorEvento();
	@BeforeAll
	void setUpBeforeClass() throws Exception { 
		 try {
				CargarDatos datos = new CargarDatos("","testing");
				datosCargados = true;
			} catch (Exception e) {
				e.printStackTrace();
				} 

		//icu.liberarManejadorUsuario();
			
		fecha1 = LocalDate.of(2024,12,9);
		fecha2 = LocalDate.of(2024,6,15);

		icu.crearAsistente("nombre","nickname","correo","apellido",fecha1);
		icu.crearOrganizador("nombre2","nickname2","correo2","descripcion2","paginaWeb2");
		
	} 
 
	@Test //Constructor y Excepcion de existencia
	void usuariosTest() throws ExisteUsuarioExcepcion {
        Exception except = assertThrows(Exception.class, () -> {
    		icu.crearOrganizador("nombre2","nickname2","correo2","descripcion2","paginaWeb2");
        });
        assertEquals(except.getMessage(),"El usuario ya existe, volver a intentar ?");
        
        Exception except2 = assertThrows(Exception.class, () -> {
    		icu.crearAsistente("nombre","nickname","correo","apellido",fecha1);
        });
        assertEquals(except2.getMessage(),"El usuario ya existe, volver a intentar ?");
	}
	 
	@Test //Modificar datos de Usuario
	void modificarUsuariosTest() throws ExisteUsuarioExcepcion, NoExisteUsuarioExcepcion, FechaNacimientoPosteriorExcepcion {
		icu.modificarAsistente("nombre3","nickname","correo","apellido3",fecha2);
		icu.modificarOrganizador("nombre44","nickname2","correo2","descripcion44","paginaWeb44");
		
		DTAsistente asist = (DTAsistente) icu.getDTUsuario("nickname");
		DTOrganizador organiz = (DTOrganizador) icu.getDTUsuario("nickname2");
		
		//Asistente
		assertEquals(asist.getNombre(),"nombre3");
		assertEquals(asist.getNickName(),"nickname");
		assertEquals(asist.getCorreo(),"correo");
		assertEquals(asist.getApellido(),"apellido3");
		assertEquals(asist.getFechaNacimiento(),fecha2);
		
        Exception except = assertThrows(Exception.class, () -> {
    		icu.modificarAsistente("nombre3","nicknameNoExiste","correoNoExiste","apellido3",fecha2); 
        });
        assertEquals(except.getMessage(),"El usuario ingresado no existe en sistema");
		 
		 
		//Organizador
		assertEquals(organiz.getNombre(),"nombre44");
		assertEquals(organiz.getNickName(),"nickname2");
		assertEquals(organiz.getCorreo(),"correo2");
		assertEquals(organiz.getDescripcion(),"descripcion44");
		assertEquals(organiz.getPaginaWeb(),"paginaWeb44");
		
        Exception except2 = assertThrows(Exception.class, () -> {
        	icu.modificarOrganizador("nombre44","nicknameNoExiste","correoNoExiste","descripcion44","paginaWeb44");
        });
        assertEquals(except2.getMessage(),"El usuario ingresado no existe en sistema");
	}
	
	@Test //Constructor Institucion y existencia
	void crearInstitucionTest() throws ExisteInstitucionExcepcion {
		ManejadorUsuario mu = ManejadorUsuario.getInstance();
		icu.crearInstitucion("dato1", "dato2","dato3");
		Institucion inst = mu.getInstitucion("dato1");
		
        Exception except = assertThrows(Exception.class, () -> {
        	icu.crearInstitucion("dato1", "dato2","dato3");
        });
        
        assertEquals(except.getMessage(),"La institucion existe, volver a intentar ?");
		assertEquals(inst.getNombre(),"dato1");
		assertEquals(inst.getDescripcion(),"dato2");
		assertEquals(inst.getPaginaWeb(),"dato3");

	} 
	
	@Test //Constructor Institucion y existencia
	void setInstitucionAsistenteTest() throws ExisteInstitucionExcepcion, ExisteUsuarioExcepcion, FechaNacimientoPosteriorExcepcion {
		ManejadorUsuario mu = ManejadorUsuario.getInstance();
		icu.crearAsistente("asistente01","asistente01","asistente01","asistente01",fecha1);
		icu.crearInstitucion("instit01", "dato2","dato3");
		icu.setInstitucionAsistente("asistente01","instit01");
		
		Asistente asist = (Asistente) mu.getUsuario("asistente01");		
		assertEquals(asist.getInstitucion().getNombre(),"instit01");
		
		icu.setInstitucionAsistente("asistenteNoExiste","instit01"); 
	} 
	
	
	@Test //Constructor Institucion 
	void listarInstitucionesTest() throws ExisteInstitucionExcepcion {
		ManejadorUsuario mu = ManejadorUsuario.getInstance();
		//Map<String, DTInstitucion> ins= icu.listarInstituciones();
		
		//Hay 8 Instituciones ingresadas
		//System.out.println(ins.size());
		icu.crearInstitucion("dato4", "dato5","dato6");
		icu.crearInstitucion("dato7", "dato8","dato9");
		
		Map<String, DTInstitucion> instituciones = icu.listarInstituciones();
		
		//Hay 4 Instituciones ingresadas
		//System.out.println(instituciones.size());
		assertTrue(instituciones.size()==10);
		
		DTInstitucion inst = instituciones.get("dato4");
		
		assertEquals(inst.getNombre(),"dato4");
		assertEquals(inst.getDescripcion(),"dato5");
		assertEquals(inst.getWeb(),"dato6");

	}  
	
	@Test //Constructor Institucion 
	void listarUsuariosTest() throws ExisteInstitucionExcepcion, ExisteUsuarioExcepcion, FechaNacimientoPosteriorExcepcion {
		//icu.liberarManejadorUsuario(); 
		
		icu.crearAsistente("nombre","nick1","c1","apellido",fecha1);
		icu.crearOrganizador("nombre2","nick2","c2","descripcion2","paginaWeb2");
		
		DTAsistente asist = (DTAsistente) icu.getDTUsuario("nick1");
		DTOrganizador  organiz = (DTOrganizador) icu.getDTUsuario("nick2");
		
		Map<String, DTUsuario> usuarios = icu.listarUsuarios();
		 
		assertTrue(!usuarios.isEmpty());
		assertEquals(asist.getNombre(),"nombre");
		assertEquals(asist.getNickName(),"nick1");  
		assertEquals(asist.getCorreo(),"c1");
		assertEquals(asist.getApellido(),"apellido");
		assertEquals(asist.getFechaNacimiento(),fecha1);
		
		//Organizador
		assertEquals(organiz.getNombre(),"nombre2");
		assertEquals(organiz.getNickName(),"nick2");
		assertEquals(organiz.getCorreo(),"c2");
		assertEquals(organiz.getDescripcion(),"descripcion2");
		assertEquals(organiz.getPaginaWeb(),"paginaWeb2");		
		
	}  
	
	@Test //Constructor Institucion 
	void patrocinioTest() throws Exception {
		icu.crearInstitucion("institucion", "descripcion","paginaweb");
		Set<String> cats = new HashSet<String>();
		cats.add("cate1");
		ice.addEvento("evento", "descripcion","sigla", fecha1, cats); 
		ice.altaEdicion("evento","nickname2", "edicion", "Ciudad", "sigla", fecha1, fecha2, fecha1);
		ice.addTipoRegistro("evento", "edicion", "tiporeg", "20", 10, 10);

		//No Existe Institucion
        Exception except = assertThrows(Exception.class, () -> {
    		icu.crearPatrocinio(0, "codigo", fecha1, 0, ENivelPatrocinio.BRONCE, "tiporeg", "evento", "edicion", "institucionNoExiste");
        });
        assertEquals(except.getMessage(),"La institucion no existe");
        
		//No Existe evento
        Exception except1 = assertThrows(Exception.class, () -> {
        	icu.crearPatrocinio(0, "codigo", fecha1, 0, ENivelPatrocinio.BRONCE, "tiporeg", "eventoNoExiste", "edicion", "institucion");
        });
       assertEquals(except1.getMessage(),"El evento no existe");
		
		//No Existe evento
       Exception except2 = assertThrows(Exception.class, () -> {
       	icu.crearPatrocinio(0, "codigo", fecha1, 0, ENivelPatrocinio.BRONCE, "tiporeg", "evento", "edicionNoExiste", "institucion");
       });
      assertEquals(except2.getMessage(),"La edicion no existe");
      
		//No Existe el tipo de registro
      Exception except3 = assertThrows(Exception.class, () -> {
      	icu.crearPatrocinio(0, "codigo", fecha1, 0, ENivelPatrocinio.BRONCE, "tiporegNoExiste", "evento", "edicion", "institucion");
      });
     assertEquals(except3.getMessage(),"No existe el tipo de registro");
     
		//registro gratuitos uperan el 20%
     Exception except5 = assertThrows(Exception.class, () -> {
     	icu.crearPatrocinio(5, "codigo", fecha1, 10, ENivelPatrocinio.BRONCE, "tiporeg", "evento", "edicion", "institucion");
     }); 
    assertEquals(except5.getMessage(),"Los registros gratuitos a otorgar supera el 20 % del aporte economico, modificar? ");
     
	icu.crearPatrocinio(0, "codigo", fecha1, 0, ENivelPatrocinio.BRONCE, "tiporeg", "evento", "edicion", "institucion");
     
		//Ya tiene este patrocinio
     Exception except4 = assertThrows(Exception.class, () -> {
     	icu.crearPatrocinio(0, "codigo", fecha1, 0, ENivelPatrocinio.BRONCE, "tiporeg", "evento", "edicion", "institucion");
     });
    assertEquals(except4.getMessage(),"Ya tiene este patrocinio, modificar datos? ");
		 
	}  
	
	@Test //Constructor Institucion 
	void listarComprasDeUsuarioTest() throws ExisteInstitucionExcepcion, NoExisteUsuarioExcepcion {
		Map<String, DTCompra> comprasUsusario = icu.listarComprasDeUsuario("nickname");
	     Exception except = assertThrows(Exception.class, () -> {
	    	 Map<String, DTCompra> compUsario = icu.listarComprasDeUsuario("nicknameNoExiste");
	     });
	     assertEquals(except.getMessage(),"El usuario ingresado no existe en sistema");
	     
		
	}   @Test 
	 void testCompras() {

		try {
			Map<String, DTCompra>compras = icu.listarComprasDeUsuario("sofirod");
			assertTrue(!compras.isEmpty());
			
		} catch (NoExisteUsuarioExcepcion e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		DTCompra dtc = icu.getDTCompra("sofirod", "Montevideo Rock 2025");
		assertEquals("sofirod",dtc.getAsistente());
	 }
	 
	@Test
	void testBuscarEventoAsistente() {
			String res = icu.findEvento("sofirod", "Montevideo Rock 2025");
			assertEquals("Montevideo Rock", res);
	}
	@Test
	void testValidoCupon() throws NoTieneCupo, YaTieneCompra, Exception {
		// String nickAsistente, String nombreEento, String nombreEdicion, String nombreTipoReg, String cupon
		boolean salida = ice.validoCupon("atorres", "Conferencia de tecnología", "Tecnología Punta del Este 2026", "Estudiante", "TECHUDELAR");
		assertTrue(salida);
	}
}





























