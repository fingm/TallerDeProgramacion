package testing;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import excepciones.ExisteCategoriaExcepcion;
import excepciones.ExisteEdicion;
import excepciones.ExisteEventoExcepcion;
import logica.IControladorUsuario;
import logica.IControladorEvento;
import logica.Fabrica;
import logica.Ciudad;
import logica.DTEvento;
import logica.DTEdicion;
import logica.DTTipoRegistro;
import logica.EEstadoEdicion;


class ControladorEventoTest {

    static IControladorUsuario ICU;
    static IControladorEvento ICE;

    static LocalDate fechaAltaBase;
    static LocalDate fechaInicioBase;
    static LocalDate fechaFinBase;

    @BeforeAll
    static void setUpBeforeClass() throws Exception {
        Fabrica fabrica = Fabrica.getInstance();
        ICU = fabrica.getIControladorUsuario();
        ICE = fabrica.getIControladorEvento();

        
        ICU.liberarManejadorUsuario();
        ICE.liberarManejadorEvento();

        // Fechas base
        fechaAltaBase   = LocalDate.of(2025, 1, 10);
        fechaInicioBase = LocalDate.of(2025, 3, 1);
        fechaFinBase    = LocalDate.of(2025, 3, 5);

        // Datos base
        
        // 1) Un organizador
        ICU.crearOrganizador("Org Nombre", "orgNick", "org@correo", "desc org", "web org");

        // 2) Una ciudad
        ICE.altaCiudad("Montevideo", "Uruguay");

        // 3) Una categoría
        ICE.altaCategoria("catBase");
        ICE.altaCategoria("catDistinto");
        

        // 4) Un evento con la categoría
        Set<String> cats = new HashSet<>();
        cats.add("catBase");
        ICE.addEvento("EventoBase", "desc evento", "EVB", fechaAltaBase, cats);
    }

    /* ===================== CATEGORÍAS ===================== */

    @Test
    @DisplayName("altaCategoria: crea categoría y repetir tira ExisteCategoriaExcepcion")
    void altaCategoriaTest() throws Exception {
        ICE.altaCategoria("NuevaCat");

        Set<String> categorias = ICE.listarCategorias();
        assertNotNull(categorias);
        assertTrue(categorias.contains("NuevaCat"));

        Exception ex = assertThrows(ExisteCategoriaExcepcion.class, () -> {
        ICE.altaCategoria("NuevaCat");
        });
        assertEquals("La categoria ya existe", ex.getMessage());
    }

    @Test
    @DisplayName("listarCategorias: null cuando no hay categorías")
    void listarCategoriasNullSiVacio() {
        assertNotNull(ICE.listarCategorias());
    }
    @Test
    void listarEventosDeCategoria() throws ExisteEventoExcepcion {
    Set<String> cats = new HashSet<>();
        cats.add("catDistinto");
        ICE.addEvento("EventoBase1", "desc evento", "EVB", fechaAltaBase, cats);
    	Set<DTEvento> eventos = ICE.listarEventosDeCategoria("catDistinto");
    	assertEquals(eventos.size(),1);
    }

    /* ===================== CIUDADES ===================== */

    @Test
    @DisplayName("altaCiudad + listarCiudades: agrega y lista")
    void ciudadesTest() {
        ICE.altaCiudad("Salto", "Uruguay");
        Map<String, Ciudad> ciudades = ICE.listarCiudades();
        assertNotNull(ciudades);
        assertFalse(ciudades.isEmpty());
    }

    /* ===================== EVENTOS ===================== */

    @Test
    @DisplayName("addEvento: si el nombre existe lanza ExisteEventoExcepcion")
    void addEvento_yaExiste() throws Exception {
        Set<String> cats = new HashSet<>();
        cats.add("catBase");

        Exception ex = assertThrows(ExisteEventoExcepcion.class, () -> {
            ICE.addEvento("EventoBase", "otra desc", "EVB2", fechaAltaBase, cats);
        });
        assertEquals("El nombre del evento ya esta en uso. Desea volver a intentar?", ex.getMessage());
    }

    @Test
    @DisplayName("addEvento + listarEventos + getEvento: devuelve DTEvento coherente")
    void eventos_basico() throws Exception {
        ICE.altaCategoria("catExtra");
        Set<String> cats = new HashSet<>();
        cats.add("catExtra");

        ICE.addEvento("FeriaTech", "feria", "FTE", LocalDate.of(2025, 2, 1), cats);

        Set<DTEvento> eventos = ICE.listarEventos();
        assertNotNull(eventos);
        assertTrue(eventos.stream().anyMatch(dt -> "FeriaTech".equals(dt.getNombre())));

        DTEvento dt = ICE.getEvento("FeriaTech");
        assertNotNull(dt);
        assertEquals("FeriaTech", dt.getNombre());
    }

    /* ===================== EDICIONES ===================== */


    @Test
    @DisplayName("altaEdicion: crea edición y repetir nombre tira ExisteEdicion")
    void altaEdicion_creaYDuplicadaLanza() throws Exception {
        
        ICE.altaEdicion("EventoBase", "orgNick", "Ed2025", "ED25", "Montevideo",
                fechaAltaBase, fechaFinBase, fechaInicioBase);

        // ahora debe existir
        DTEdicion dt = ICE.getEdicion("EventoBase", "Ed2025");
        assertNotNull(dt);
        assertEquals("Ed2025", dt.getNombre());

        // intentar duplicada
        Exception ex = assertThrows(ExisteEdicion.class, () -> {
            ICE.altaEdicion("EventoBase", "orgNick", "Ed2025", "ED25", "Montevideo",
                    fechaAltaBase, fechaFinBase, fechaInicioBase);
        });
        assertEquals("Ya existe edición con ese nombre, desea ingresar otro?", ex.getMessage());
    }

    @Test
    @DisplayName("listarEdiciones: con datos devuelve set no vacío")
    void listarEdiciones_conDatos() throws Exception {
        // Crea otra edición del mismo evento
        ICE.altaEdicion("EventoBase", "orgNick", "Ed2026", "ED26", "Montevideo",
                fechaAltaBase.plusYears(1), fechaFinBase.plusYears(1), fechaInicioBase.plusYears(1));

        Set<DTEdicion> eds = ICE.listarEdiciones("EventoBase");
        assertNotNull(eds);
        assertTrue(eds.size() >= 1);
        assertTrue(eds.stream().anyMatch(e -> "Ed2026".equals(e.getNombre())));
    }

    /* ===================== TIPOS DE REGISTRO ===================== */

    @Test
    @DisplayName("listarTipoRegistro: null si no hay; set con datos luego de agregar uno")
    void tipoRegistro_listarYAgregar() throws Exception {
        // Asegurar que exista una edición
        ICE.altaEdicion("EventoBase", "orgNick", "EdTR", "EDTR", "Montevideo",
                fechaAltaBase, fechaFinBase, fechaInicioBase);

        // Al inicio debería ser null 
        Set<DTTipoRegistro> trNull = ICE.listarTipoRegistro("EventoBase", "EdTR");
        assertNull(trNull);

        // Agregamos un tipo
        ICE.addTipoRegistro("EventoBase", "EdTR", "General", "Acceso total", 1500f, 100);

        Set<DTTipoRegistro> trs = ICE.listarTipoRegistro("EventoBase", "EdTR");
        assertNotNull(trs);
        assertTrue(trs.stream().anyMatch(t -> "General".equals(t.getNombre())));
    }

    @Test
    @DisplayName("getTipoRegistro: devuelve el DT del tipo si existe; null si no")
    void tipoRegistro_get() throws Exception {
        // asegurar edición y tipo
        ICE.altaEdicion("EventoBase", "orgNick", "EdTR2", "E2TR", "Montevideo",
                fechaAltaBase, fechaFinBase, fechaInicioBase);
        ICE.addTipoRegistro("EventoBase", "EdTR2", "VIP", "Acceso VIP", 3000f, 50);

        DTTipoRegistro dtOk = ICE.getTipoRegistro("EventoBase", "EdTR2", "VIP");
        assertNotNull(dtOk);
        assertEquals("VIP", dtOk.getNombre());

        DTTipoRegistro dtNull = ICE.getTipoRegistro("EventoBase", "EdTR2", "NoExiste");
        assertNull(dtNull);
    }
    @Test
    void test_listarEdicionesConfirmadas() throws Exception {
    	
        ICE.setEstadoEdicion("EdTR2",  EEstadoEdicion.CONFIRMADA);
    	Set<DTEdicion> ediciones = ICE.listarEdicionesConfirmadas("EventoBase");
    	assertEquals(ediciones.size(), 1);
    }
    @Test
    void test_listarEdicionesIngresada() throws Exception {
    	Set<DTEdicion> ediciones = ICE.listarEdicionesSinProcesar("EventoBase");
    	int antes = ediciones.size();
    	ICE.altaEdicion("EventoBase", "orgNick", "EdTR3", "E2TR", "Montevideo",
                fechaAltaBase, fechaFinBase, fechaInicioBase);
    	ediciones = ICE.listarEdicionesSinProcesar("EventoBase");
    	// Ya tiene 4 anteriores 
    	assertEquals(ediciones.size(), antes+1);
    }
    @Test
    void test_listarEventoCategoria() {
    	
    }
}
