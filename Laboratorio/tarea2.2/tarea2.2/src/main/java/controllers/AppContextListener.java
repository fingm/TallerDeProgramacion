package controllers;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import logica.Fabrica;
import logica.IControladorUsuario;

@WebListener
public class AppContextListener implements ServletContextListener {
	private Fabrica F = Fabrica.getInstance();
	private IControladorUsuario ICU = F.getIControladorUsuario();
    @Override
    public void contextInitialized(ServletContextEvent sce) {
    	try {
			ICU.cargarDatos("Servlet","");
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }




}
