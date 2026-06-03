package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import logica.DTEdicion;
import logica.DTEvento;
import logica.DTInstitucion;
import logica.DTUsuario;
import logica.ENivelPatrocinio;
import logica.Fabrica;
import logica.IControladorEvento;
import logica.IControladorUsuario;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import excepciones.NoExisteEdicionExcepcion;
import excepciones.NoExisteEvento;
import excepciones.NoExisteInstitucion;
import excepciones.NoExisteTipoRegistro;
import excepciones.SuperaCantidadGratuitos;
import excepciones.YatienePatrocinioException;

/**
 * Servlet implementation class SrvPatrocinio
 */
@WebServlet("/SrvPatrocinio")
public class SrvPatrocinio extends HttpServlet {
	private static final long serialVersionUID = 1L;
    private final Fabrica F = Fabrica.getInstance();
    private final IControladorUsuario ICU = F.getIControladorUsuario();
    private final IControladorEvento  ICE = F.getIControladorEvento();
    
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SrvPatrocinio() {
        super();
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		String destino = (String) request.getParameter("destino");
		String formulario = (String) request.getParameter("formulario");
		if(destino != null) {
			if(destino.equals("consultaPatrocinio")) {
				consultapatrocinio(request,response);
			}else if(destino.equals("altaPatrocinio")) {
				altapatrocinio(request,response);
			}
		}else if(formulario != null) {
			try {
				procesaroFormulario(request,response);
			} catch (ServletException | IOException | NoExisteEvento | NoExisteEdicionExcepcion | NoExisteTipoRegistro
					| YatienePatrocinioException | SuperaCantidadGratuitos e) {
			}
		}else {
	    	request.getRequestDispatcher("WEB-INF/views/error.jsp").forward(request, response);
		}
	}
	
	private void procesaroFormulario(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, NoExisteEvento, NoExisteEdicionExcepcion, NoExisteTipoRegistro, YatienePatrocinioException, SuperaCantidadGratuitos {
		String evento = (String) request.getParameter("evento");
		String edicion = (String) request.getParameter("edicion");
		String tiporeg = (String) request.getParameter("tiporeg");
		String instit = (String) request.getParameter("inst");
		String nivel =(String) request.getParameter("nivel").toUpperCase();
		String cantreg = request.getParameter("cantreg");
		
		String  aporte = request.getParameter("aporte");
		String codigo = (String) request.getParameter("codigo");
		LocalDate fecha = LocalDate.now();

		try {
			ICU.crearPatrocinio( Float.parseFloat(aporte), codigo, fecha,Integer.parseInt(cantreg) , ENivelPatrocinio.valueOf(nivel), tiporeg, evento,edicion, instit);
			request.getRequestDispatcher("SrvEvento?destino=index").forward(request, response);
		}catch( Exception error) {
			
			request.setAttribute("aporte_old", aporte);
			request.setAttribute("codigo_old", codigo);
			request.setAttribute("cantreg_old", cantreg);
			request.setAttribute("nivel_old", nivel);
			request.setAttribute("tiporeg_old", tiporeg);
			request.setAttribute("evento_old", evento);
			request.setAttribute("edicion-old", edicion);
			request.setAttribute("instit_old", instit);
			

			if(error.getMessage() != null) {
				System.out.println("mensaje: "+error);
				request.setAttribute("error", error.getMessage());
		    	altapatrocinio(request,response);
			}else {
				request.getRequestDispatcher("SrvEvento?destino=index").forward(request, response);
			}
		}
	}

	public void cargarInstituciones(HttpServletRequest request) {
		Map<String,DTInstitucion> instit = ICU.listarInstituciones();
		Set<String> instituciones = new HashSet<String>(instit.keySet());   
		request.setAttribute("instituciones", instituciones);
	}
    
	private void altapatrocinio(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Map<String,DTInstitucion> instit = ICU.listarInstituciones();
		Set<String> instituciones = new HashSet<String>(instit.keySet());   
		request.setAttribute("instituciones", instituciones);
		
		HttpSession session = request.getSession();
		Set<DTEvento> eventos = ICE.listarEventos();
		DTUsuario usuario = (DTUsuario) session.getAttribute("datosUsuario");
		Set<DTEdicion> ediciones = ICU.getSetEdiciones(usuario.getNickName());
		
		List<DTEvento> eventosOrden = new ArrayList<>();
		
		if (eventos != null) {
			eventosOrden.addAll(eventos);
			eventosOrden.sort(Comparator.comparing(DTEvento::getNombre));
		}
		
		request.setAttribute("eventos", eventos);
		request.setAttribute("ediciones", ediciones);
		
    	request.getRequestDispatcher("WEB-INF/views/altaPatrocinio.jsp").forward(request, response);
	}

	private void consultapatrocinio(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	String aporte = request.getParameter("aporte");
    	String codigo = request.getParameter("codigo");
    	String fecha = request.getParameter("fecha");
    	String gratis = request.getParameter("gratis");
    	String nivel = request.getParameter("nivel"); 
    	String imagen = request.getParameter("imagen");
    	
    	request.setAttribute("aporte", aporte);
    	request.setAttribute("codigo",codigo );
    	request.setAttribute("fecha", fecha);
    	request.setAttribute("gratis",gratis );
    	request.setAttribute("nivel",nivel );
    	request.setAttribute("imagen",imagen );

		SrvEvento srv = new SrvEvento();
		srv.cargarCategorias(request, response,"WEB-INF/views/detallePatrocinio.jsp");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}
}
