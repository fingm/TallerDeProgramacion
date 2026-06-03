package testing;

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashMap;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import logica.Ciudad;

public class CiudadTesting {
	private Ciudad ciudad;
    private void setUp() {
    	ciudad = new Ciudad("Canelones", "Uruguay");
    }

    @Test
    void testConstructorYGetters() {
    	setUp();
        assertEquals("Canelones", ciudad.getNombre());
        assertEquals("Uruguay", ciudad.getPais());
    }

  
 
}
