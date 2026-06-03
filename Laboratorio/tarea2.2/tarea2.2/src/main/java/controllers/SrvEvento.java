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
import jakarta.servlet.http.Part;
import logica.DTInstitucion;
import logica.DTUsuario;
import logica.Fabrica;
import logica.IControladorEvento;
import logica.IControladorUsuario;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.List;

import excepciones.ExisteEventoExcepcion;
import excepciones.ExisteUsuarioExcepcion;
import excepciones.FechaNacimientoPosteriorExcepcion;


@WebServlet("/SrvEvento")
@jakarta.servlet.annotation.MultipartConfig
public class SrvEvento extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private Fabrica F = Fabrica.getInstance();
	private IControladorUsuario ICU = F.getIControladorUsuario();
	private IControladorEvento ICE = F.getIControladorEvento();

    public SrvEvento() {
        super();
    }

	public boolean CargarSesion(HttpServletRequest request, HttpServletResponse response, IControladorUsuario ICU,String ruta) throws Exception {
		HttpSession session = request.getSession();
		if (session.getAttribute("EstadoDeSesion") == null) {
			session.setAttribute("EstadoDeSesion", true);
			//ICU.cargarDatos("Servlet",ruta);
			//cargarEventos(request,response);
	    //	cargarCategorias(request,response,"WEB-INF/index.jsp");
			return true;
		}
		return false;
	}
    
	public void cargarCategorias(HttpServletRequest request, HttpServletResponse response, String ruta) throws ServletException, IOException {
		Set<String> categorias = ICE.listarCategorias();
		if(categorias != null) {
			TreeSet<String> categoriasOrdenadas = new TreeSet<String>(categorias);
			request.setAttribute("listaCategorias", categoriasOrdenadas);
	        RequestDispatcher dispatcher = request.getRequestDispatcher(ruta);
	        dispatcher.forward(request, response);
		}
	}
	
	public void ingresarEvento(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException {
		String nombre = request.getParameter("nombre");
		String desc = request.getParameter("desc");
		String sigla = request.getParameter("sigla");
		String[] cats = request.getParameterValues("categorias");
		Set<String> categorias = new HashSet<>();
		Part filePart      = request.getPart("imagen");
		
		//Recordar parametros del formulario en caso de error
		request.setAttribute("old_nombre",nombre);
		request.setAttribute("old_desc",desc);
		request.setAttribute("old_sigla",sigla);
		request.setAttribute("old_categorias", cats);	
		request.setAttribute("old_imagen",filePart);
		
		if(cats != null) {
		    for(String itecat : cats) {
		        categorias.add(itecat);
		    }
		} else {
		    request.setAttribute("errorCategoria", "Debes seleccionar al menos una categoría.");
		    cargarCategorias(request, response, "WEB-INF/views/altaEvento.jsp");
		    return;
		}
		LocalDate fechaActual = LocalDate.now();
		
		if(!ICE.existeEvento(nombre)) {
	        boolean imagen     = (!Paths.get(filePart.getSubmittedFileName()).getFileName().toString().isEmpty());
	        String rutaImg	   =  ""; 
			try {
				ICE.addEvento(nombre, desc, sigla, fechaActual, categorias);
			} catch (ExisteEventoExcepcion e) {
				e.printStackTrace();
			}
			if(imagen) {
                String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();
                InputStream fileContent = filePart.getInputStream();
                File vuelo = new File(System.getProperty("user.dir")+"/git/tpgr32/Laboratorio/tarea2.2/tarea2.2/src/main/webapp/media/eventos");
                File file = new File(vuelo, fileName);

                File imgBorrar = new File(file.toString());
                if(imgBorrar.exists()) {
                    imgBorrar.delete();
                }
                Files.copy(fileContent, file.toPath());
                rutaImg = fileName;
                ICE.setImagenEvento(nombre,rutaImg);
			}
	            request.setAttribute("mensajeExito", "Evento ingresado con exito.");
				request.getRequestDispatcher("SrvEvento?destino=index").forward(request, response);
			}else {
                request.setAttribute("error", "Ya existe un evento en el sistema con el nombre");
                cargarCategorias(request,response,"WEB-INF/views/altaEvento.jsp");
            }
	}

	private void cargarEventos(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		List<DTEvento> eventosList = new ArrayList<>(ICE.listarEventos());
		eventosList.sort(Comparator.comparing(DTEvento::getNombre));
		request.setAttribute("eventos", eventosList);
    	cargarCategorias(request,response,"WEB-INF/views/listaEventos.jsp");
		
	}
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			CargarSesion(request,response,this.ICU,"");
		} catch (Exception e) {
		}
    	String destino = request.getParameter("destino");
    	
    	if(destino != null) {
    		if(destino.equals("index")) {
    			RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/index.jsp");
    	        dispatcher.forward(request, response);
    		}else if(destino.equals("detalleEvento")){
    			String ev = request.getParameter("nomEvento");
    			DTEvento dtEv = ICE.getEvento(ev);
    			request.setAttribute("datosEvento", dtEv);
    			List<DTEdicion> edicionesList = new ArrayList<>(ICE.listarEdicionesConfirmadas(dtEv.getNombre()));
    			edicionesList.sort(Comparator.comparing(DTEdicion::getNombre));
    			request.setAttribute("edsConfiEvento", edicionesList);
    			
    			cargarCategorias(request,response,"WEB-INF/views/consultaDeEvento.jsp");
    		}else if(destino.equals("indexLogeado")) {
    			cargarEventos(request,response);
    		}else if(destino.equals("altaEvento")) {
    			cargarCategorias(request,response,"WEB-INF/views/altaEvento.jsp");
    		}else if(destino.equals("listarEventosCategoria")) {
    			String cat = request.getParameter("categoria");
    			List<DTEvento> eventosList = new ArrayList<>(ICE.listarEventosDeCategoria(cat));
    			eventosList.sort(Comparator.comparing(DTEvento::getNombre));
    			request.setAttribute("eventos", eventosList);
    	    	cargarCategorias(request,response,"WEB-INF/index.jsp");
    		}else {
    	    	request.getRequestDispatcher("WEB-INF/views/error.jsp").forward(request, response);
    		}
    	}else {
	    	request.getRequestDispatcher("WEB-INF/views/error.jsp").forward(request, response);
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String destino = request.getParameter("destino");
		if(destino != null) {
			if(destino.equals("ingresarEvento")) {
				ingresarEvento(request,response);
		    }else {
				doGet(request, response);
			}
		}else {
			doGet(request, response);
		}
	}
	
	

}
