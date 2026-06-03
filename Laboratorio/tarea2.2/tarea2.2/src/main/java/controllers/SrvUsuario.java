package controllers;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;
import logica.DTAsistente;
import logica.DTCompra;
import logica.DTCompraWeb;
import logica.DTEvento;
import logica.DTInstitucion;
import logica.DTOrganizador;
import logica.DTUsuario;
import logica.Fabrica;
import logica.IControladorEvento;
import logica.IControladorUsuario;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import excepciones.ExisteInstitucionExcepcion;
import excepciones.ExisteUsuarioExcepcion;
import excepciones.FechaNacimientoPosteriorExcepcion;
import excepciones.NoExisteUsuarioExcepcion;

@WebServlet("/SrvUsuario")
@MultipartConfig
public class SrvUsuario extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private Fabrica F = Fabrica.getInstance();
	private IControladorUsuario ICU = F.getIControladorUsuario();
	private IControladorEvento ICE = F.getIControladorEvento();
	
    public SrvUsuario() {
        super();
    }
    
	public void cargarInstituciones(HttpServletRequest request) {
		Map<String,DTInstitucion> instit = ICU.listarInstituciones();
		Set<String> instituciones = new HashSet<String>(instit.keySet());   
		request.setAttribute("instituciones", instituciones);
	}
    
    private Map<String, DTUsuario> ordenarPorNombre(Map<String, DTUsuario> usuarios){
		Map<String, DTUsuario> ordenado = usuarios.entrySet().stream()
			    .sorted(Map.Entry.comparingByValue(Comparator.comparing(DTUsuario::getNombre, String.CASE_INSENSITIVE_ORDER)))
			    .collect(Collectors.toMap(
			        Map.Entry::getKey,
			        Map.Entry::getValue,
			        (e1, e2) -> e1,
			        LinkedHashMap::new // mantiene el orden
			    ));
		return ordenado;
    }
    
    private void ingresarUsuario(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		String email = request.getParameter("email");
		String nickname = request.getParameter("nickname");
		String usuario = request.getParameter("inlineRadioOptions");
		String nombre = request.getParameter("nombre");
		String contrasenia = request.getParameter("contra");
		Part filePart      = request.getPart("imagen");
		
		//Recordar parametros del formulario en caso de error
		request.setAttribute("old_usuario",usuario);
		request.setAttribute("old_nombre",nombre);
		request.setAttribute("old_nickname",nickname);
		request.setAttribute("old_email",email);
		request.setAttribute("old_imagen",filePart);
		
		if(usuario.equals("asistente")) {
			String apellido = request.getParameter("apellido");
			LocalDate fechaNacimiento = LocalDate.parse(request.getParameter("fechaNacimiento"));
			String institucion = request.getParameter("institucion");
			
			request.setAttribute("old_apellido",apellido);
			request.setAttribute("old_institucion",institucion);
			request.setAttribute("old_fechaNacimiento",fechaNacimiento);
		}else {
			String descripcion = request.getParameter("descripcion");
			String paginaWeb = request.getParameter("paginaWeb");
			
			request.setAttribute("old_descripcion",descripcion);
			request.setAttribute("old_paginaWeb",paginaWeb);

		}
		
		if(!ICU.existeUsuario(nickname) & !ICU.existeUsuario(email)) {
	        boolean imagen     = (!Paths.get(filePart.getSubmittedFileName()).getFileName().toString().isEmpty());
	        String rutaImg	   =  ""; 
			
			if(usuario.equals("asistente")) {
				String apellido = request.getParameter("apellido");
				LocalDate fechaNacimiento = LocalDate.parse(request.getParameter("fechaNacimiento"));
				String institucion = request.getParameter("institucion");
				
				request.setAttribute("old_apellido",apellido);
				request.setAttribute("old_institucion",institucion);
				request.setAttribute("old_fechaNacimiento",fechaNacimiento);
				try {
					ICU.crearAsistente(nombre, nickname, email,apellido,fechaNacimiento);
					ICU.setInstitucionAsistente(nickname , institucion);
				} catch (ExisteUsuarioExcepcion | FechaNacimientoPosteriorExcepcion e) {
					e.printStackTrace();
				}
			}else {
				String descripcion = request.getParameter("descripcion");
				String paginaWeb = request.getParameter("paginaWeb");
				
				request.setAttribute("old_descripcion",descripcion);
				request.setAttribute("old_paginaWeb",paginaWeb);
				try {
					ICU.crearOrganizador(nombre,nickname, email, descripcion, paginaWeb);
				} catch (ExisteUsuarioExcepcion e) {
					e.printStackTrace();
				}
			}
			ICU.setContraseniaUsuario(nickname, contrasenia);
			if(imagen) {
                String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();
                InputStream fileContent = filePart.getInputStream();
                File vuelo = new File(System.getProperty("user.dir")+"/git/tpgr32/Laboratorio/tarea2.2/tarea2.2/src/main/webapp/media/users");
                File file = new File(vuelo, fileName);

                File imgBorrar = new File(file.toString());
                if(imgBorrar.exists()) {
                    imgBorrar.delete();
                }
                System.out.print(file.toPath());
                Files.copy(fileContent, file.toPath());
                rutaImg = fileName;
                ICU.setImagenUsuario(nickname,rutaImg);
			}
            
			request.getRequestDispatcher("SrvEvento?destino=index").forward(request, response);
		
			}else if(ICU.existeUsuario(nickname)) {
                request.setAttribute("error", "Ya existe un usuario registrado con el nickname");
                RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/views/altaDeUsuario.jsp");
				cargarInstituciones(request);
                dispatcher.forward(request, response);
			}else if(ICU.existeUsuario(email)) {
                request.setAttribute("error", "Ya existe un usuario registrado con el email");
                RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/views/altaDeUsuario.jsp");
				cargarInstituciones(request);
                dispatcher.forward(request, response);
			}
	}

	private void iniciarSesion(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setAttribute("error", "false");
		
		String usuario = request.getParameter("usuario");
		String contrasenia = request.getParameter("contrasenia");
		boolean datosCorrectos = ICU.loginAsistente(usuario, contrasenia);
		if(datosCorrectos) {
			DTUsuario logeado = ICU.getDTUsuario(usuario);
			HttpSession session = request.getSession(true);
			session.setAttribute("estadoSesion", "logeado");
			session.setAttribute("datosUsuario", logeado);
			RequestDispatcher dispatcher = request.getRequestDispatcher("SrvEvento?destino=indexLogeado");
			dispatcher.forward(request, response);
		}else {
			request.setAttribute("error", "datos incorrectos");
            RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/views/login.jsp");
			dispatcher.forward(request, response);
		}

	}
	
	public void editarUsuario(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
		HttpSession session = request.getSession(false);
		if (session == null || !(session.getAttribute("estadoSesion").equals("logeado"))) {
	    	request.getRequestDispatcher("WEB-INF/views/error.jsp").forward(request, response);
	    	return;
        }
		DTUsuario datosUsuario = (DTUsuario)session.getAttribute("datosUsuario");
		request.setAttribute("datosUsuario", datosUsuario);
		if (ICU.esAsistente(datosUsuario.getNickName())) {
			request.setAttribute("tipoUsuario", "Asistente");
			cargarInstituciones(request);
		}
		else {
			request.setAttribute("tipoUsuario", "Organizador");
		}
        RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/views/editarUsuario.jsp");
		dispatcher.forward(request, response);	
	}
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String destino = request.getParameter("destino");
		String formulario= request.getParameter("formulario");
		if(destino != null) {
			if(destino.equals("listarUsuarios")) {
				Map<String, DTUsuario> usuarios = ICU.listarUsuarios();
				usuarios = ordenarPorNombre(usuarios);
				
				request.setAttribute("usuarios", usuarios);
				
                File rutaImagen = new File(System.getProperty("user.dir")+"/git/tpgr32/Laboratorio/tarea2.2/tarea2.2/src/main/webapp/media/users");
				request.setAttribute("rutaImagen", rutaImagen.toString());
                
				SrvEvento srv = new SrvEvento();
				srv.cargarCategorias(request, response,"WEB-INF/views/listaUsuarios.jsp");
			}else if(destino.equals("editarPerfil")) {
				editarUsuario(request, response);
			}else if (destino.equals("cerrarSesion")) {
		        HttpSession session = request.getSession(false);
		        if (session != null) {
		            session.invalidate();
		        }
		        response.sendRedirect("SrvEvento?destino=index");
			}if(destino.equals("inicioSesion")) {
    			request.getRequestDispatcher("WEB-INF/views/login.jsp").forward(request, response);
    		}else if(destino.equals("registroUsuario")) {
    			cargarInstituciones(request);
    			request.getRequestDispatcher("WEB-INF/views/altaDeUsuario.jsp").forward(request, response);
    		}else if(destino.equals("detalleUsuario")) {
    			try {
					mostrarDetalleUsuario(request,response);
				} catch (ServletException | IOException | NoExisteUsuarioExcepcion e) {
				}
    		}else if(destino.equals("altaInstitucion")) {
	            RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/views/altaInstitucion.jsp");
				dispatcher.forward(request, response);   			
    		}
		}else if(formulario != null) {
			if(formulario.equals("login")) {
				iniciarSesion(request,response);
			}else if(formulario.equals("altaInst")){
				altaDeInstitucion(request,response);
			}
		}
	}

	private void altaDeInstitucion(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String nombre = request.getParameter("nombre");
		String descripcion = request.getParameter("desc");
		String web = request.getParameter("sitio");
		
		request.setAttribute("old_descriocion", descripcion);
		request.setAttribute("old_web", web);
		
		try {
			ICU.crearInstitucion(nombre, descripcion, web);
		}catch(ExisteInstitucionExcepcion error) {
			request.setAttribute("error", error.getMessage());
            RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/views/altaInstitucion.jsp");
            dispatcher.forward(request, response);
		}
        request.getRequestDispatcher("SrvEvento?destino=index").forward(request, response);
	}

	private void mostrarDetalleUsuario(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, NoExisteUsuarioExcepcion {
		String nick = request.getParameter("nick");
		DTUsuario usuario = ICU.getDTUsuario(nick);
		request.setAttribute("detalleUsuario", usuario);
		
		if(usuario.getClass() == DTAsistente.class) {
			HttpSession session = request.getSession();
			DTUsuario usu = (DTUsuario) session.getAttribute("datosUsuario");			
			boolean esAsistente = (usu != null) && (usu instanceof DTAsistente);
			if(esAsistente && usu.getNickName().equals(nick)) {
				List<DTCompraWeb> compras = new ArrayList<>(ICU.listarComprasDeUsuarioWeb(nick));
				compras.sort(Comparator.comparing(DTCompraWeb::getEdicion));
				
				request.setAttribute("comprasUsuario", compras);
			}
			request.setAttribute("tipo", "asistente");
		}else {
			request.setAttribute("tipo", "organizador");
		}
		

		SrvEvento srv = new SrvEvento();
		srv.cargarCategorias(request, response,"WEB-INF/views/detalleUsuario.jsp");
	}
	
	public void modificarUsuario(HttpServletRequest request,HttpServletResponse response) throws IOException, ServletException, NoExisteUsuarioExcepcion, FechaNacimientoPosteriorExcepcion {
	    String nickname = request.getParameter("nickname");
	    String correo = request.getParameter("email");
	    String nombre = request.getParameter("nombre");
	    String contra = request.getParameter("contra");
	    String contrabis = request.getParameter("contrabis");
	    Part filePart      = request.getPart("imagen");
        boolean imagen     = (!Paths.get(filePart.getSubmittedFileName()).getFileName().toString().isEmpty());
        String rutaImg	   =  ""; 

	    if (!contra.equals(contrabis)) {
	        request.setAttribute("error", "Las contraseñas no coinciden.");
	        editarUsuario(request,response);
	        return;
	    }

	    if (ICU.esAsistente(nickname)) {
	        String apellido = request.getParameter("apellido");
			LocalDate fechaNac = LocalDate.parse(request.getParameter("fechaNacimiento"));
	        String institucion = request.getParameter("institucion");
	        
	        if (fechaNac.isAfter(LocalDate.now())) {
		        request.setAttribute("error", "La fecha de nacimiento debe ser anterior a la fecha actual.");
		        editarUsuario(request,response);
		        return;
		    }

	        ICU.modificarAsistente(nombre, nickname, correo, apellido, fechaNac);
	        ICU.setInstitucionAsistente(nickname, institucion);
	        
	    } else{
	        String descripcion = request.getParameter("descripcion");
	        String paginaWeb = request.getParameter("paginaWeb");

	        ICU.modificarOrganizador(nombre, nickname, correo, descripcion, paginaWeb);
	    }
	    
	    if(imagen) {
            String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();
            InputStream fileContent = filePart.getInputStream();
            File vuelo = new File(System.getProperty("user.dir")+"/git/tpgr32/Laboratorio/tarea2.2/tarea2.2/src/main/webapp/media/users");
            File file = new File(vuelo, fileName);

            File imgBorrar = new File(file.toString());
            if(imgBorrar.exists()) {
                imgBorrar.delete();
            }
            Files.copy(fileContent, file.toPath());
            rutaImg = fileName;
            ICU.setImagenUsuario(nickname,rutaImg);
		}
	    
	    ICU.setContraseniaUsuario(nickname, contra);
	    
	    DTUsuario logeado = ICU.getDTUsuario(nickname);
		HttpSession session = request.getSession(false);
		session.setAttribute("estadoSesion", "logeado");
		session.setAttribute("datosUsuario", logeado);

	    request.setAttribute("mensajeExito", "Usuario modificado con exito.");
		request.getRequestDispatcher("WEB-INF/views/listaEventos.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String destino = request.getParameter("destino");
		if(destino != null) {
			if(destino.equals("ingresarUsuario")) {
				ingresarUsuario(request,response);
		    }
			else if(destino.equals("modificarUsuario")) {
				try {
					modificarUsuario(request,response);
				} catch (IOException | ServletException | NoExisteUsuarioExcepcion
						| FechaNacimientoPosteriorExcepcion e) {
					e.printStackTrace();
				}
			}
			else {
				doGet(request, response);
			}		
		}
		else {
			doGet(request, response);
		}
	}
	
}
