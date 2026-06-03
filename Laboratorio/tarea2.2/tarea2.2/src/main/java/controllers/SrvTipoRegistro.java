package controllers;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import logica.DTEdicion;
import logica.DTEvento;
import logica.DTPatrocinio;
import logica.DTTipoRegistro;
import logica.DTUsuario;
import logica.Fabrica;
import logica.IControladorEvento;
import logica.IControladorUsuario;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

import excepciones.existeTipoRegistro;

@WebServlet("/SrvTipoRegistro")
public class SrvTipoRegistro extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private Fabrica F = Fabrica.getInstance();
	private IControladorUsuario ICU = F.getIControladorUsuario();
	private IControladorEvento ICE = F.getIControladorEvento();   
	
    public SrvTipoRegistro() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {		
		String destino = request.getParameter("destino");
		String formulario = request.getParameter("formulario");
		
		if(destino != null || request.getAttribute("desdePost") != null) {
			if(destino.equals("altaTipoRegistro") || request.getAttribute("desdePost") != null && request.getAttribute("desdePost").equals("true")) {
				request.setAttribute("desdePost", "false");
				HttpSession session = request.getSession();//El organizador debe estar logeado
				DTUsuario organizador = (DTUsuario)session.getAttribute("datosUsuario");									
				
				List<DTEvento> eventosList = new ArrayList<>(ICE.listarEventos());
    			eventosList.sort(Comparator.comparing(DTEvento::getNombre));
    			request.setAttribute("eventos", eventosList);
    			
    			String eventoSelect = (String) request.getParameter("eventoSelect");   
    			if (eventoSelect != null) {    				
    				List<DTEdicion> ediciones = new ArrayList<>(ICE.listarEdicionesOrganizadorEvento(organizador.getNickName(), eventoSelect));
    				ediciones.sort(Comparator.comparing(DTEdicion::getNombre));
    				
    				request.setAttribute("eventoSel", eventoSelect);
        			request.setAttribute("ediciones", ediciones);
    			}
    			else {
    				request.setAttribute("eventoSel", null);
        			request.setAttribute("ediciones", null);
    			}
				request.getRequestDispatcher("WEB-INF/views/altaTipoRegistro.jsp").forward(request, response);
				
			}else if(destino.equals("detalleTipoRegistro")) {
				detalleTipoRegistro(request,response);
			}
		}else if(formulario != null) {
			if(formulario.equals("altaTipoRegistro")) {
				altatipoRegistroForm(request,response);
			}
		}else {
	        RequestDispatcher dispatcher = request.getRequestDispatcher("SrvEvento?destino=index");
			dispatcher.forward(request, response);
		}
	}

	private void altatipoRegistroForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher("SrvEvento?destino=index");
		dispatcher.forward(request, response);
	}

	private void detalleTipoRegistro(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String tipo = (String) request.getParameter("treg");
		String edicion = (String)request.getParameter("edi");
		String imagen = (String)request.getParameter("imagen");
		
		Set<DTPatrocinio> patrocinios = ICU.listarPatrociniosregistro(edicion, tipo);
		request.setAttribute("patrocinios", patrocinios);
		
		DTTipoRegistro dtreg = ICE.getTipoRegistroEdicion(edicion, tipo);
		request.setAttribute("imagen", imagen);
		request.setAttribute("dtreg", dtreg);
		SrvEvento srv = new SrvEvento();
		srv.cargarCategorias(request, response,"WEB-INF/views/consultaTipoRegistro.jsp");
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("____________________________________________________________________________________");
		String destino = request.getParameter("destino");
		if(destino != null) {
			if (destino.equals("darAltaTipoRegistro")) {
					String eventoSelec = (String) request.getParameter("evento");
					String edicionSelec = (String) request.getParameter("edicion");
					String nombreTipo = (String) request.getParameter("nombreTipo");
					String descriTipo = (String) request.getParameter("descripcion");
					String costoStr = (String) request.getParameter("costo");
					float  costo = Float.parseFloat(costoStr);
					String cupoStr = (String) request.getParameter("cupo");
					int    cupo = Integer.parseInt(cupoStr);
					
					try {
						ICE.addTipoRegistro(eventoSelec, edicionSelec, nombreTipo, descriTipo, costo, cupo);
						request.setAttribute("alta", "El tipo de registro se dio de alta con éxito");
					} catch (existeTipoRegistro e) {
						// TODO Auto-generated catch block
						request.setAttribute("Error", e.getMessage());
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
						request.setAttribute("Error", "Ya existe el tipo de registro para esa edición del evento");
					}
			}
			request.setAttribute("desdePost", "true");
			doGet(request, response);
		}
	}
}
