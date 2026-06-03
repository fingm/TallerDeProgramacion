package testing;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import logica.Asistente;
import logica.ENivelPatrocinio;
import logica.Edicion;
import logica.Institucion;
import logica.Patrocinio;
import logica.TipoRegistro;

class InstitucionTest {

	@Test
	void test() {
		Institucion inst = new Institucion("dato1","dato2","dato3");
		
		LocalDate fecha = LocalDate.of(1, 2, 3);
		Asistente asistente = new Asistente("dato1","dato2","dato3","dato4",fecha);
		inst.addAsistente(asistente);
		
		
		Edicion edicion = new Edicion();
		TipoRegistro tiporeg = new TipoRegistro("dato1","dato2",99,20,edicion);
		
		Patrocinio patrocinio = new Patrocinio(99,"dato2",fecha,20,ENivelPatrocinio.ORO,tiporeg,inst);
		inst.addPatrocinio(patrocinio);
				
		assertTrue(inst.getPatrocinios().size() > 0 );
		assertEquals(asistente,inst.getAsistentes().get(asistente.getNickName()));
		assertEquals("dato1",inst.getNombre());
		assertEquals("dato2",inst.getDescripcion());
		assertEquals("dato3",inst.getPaginaWeb());
	}

}
