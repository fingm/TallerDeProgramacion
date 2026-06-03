package controllers;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Set;
import java.util.function.Function;

import excepciones.NoExisteUsuarioExcepcion;
import excepciones.NoTieneCupo;
import excepciones.YaTieneCompra;
import logica.*;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/**
 * Servlet implementation class srvCompra
 */
@WebServlet({"/srvCompra","/detalleCompra","/listaRegistros","/asistenciaCompra"})
public class srvCompra extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private Fabrica F = Fabrica.getInstance();
	private IControladorEvento ICE = F.getIControladorEvento();
	private IControladorUsuario ICU = F.getIControladorUsuario();
    public srvCompra() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    public static <T, U extends Comparable<? super U>> List<T> ordenarSetPorCampo(
            Set<T> conjunto, Function<T, U> claveExtractor) {
    	   // Si el set es null → retorna null
        if (conjunto == null) {
            return null;
        }

        List<T> lista = new ArrayList<>(conjunto);

        // Si está vacío, devolvemos lista vacía (no null)
        if (lista.isEmpty()) {
            return lista;
        }
        lista.sort(Comparator.comparing(claveExtractor));
        return lista;
    }
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		/*String destino = request.getParameter("destino");
		if(destino != null && destino.equals("edicionesConRegistro")) { 
        	HttpSession session = request.getSession(false);
        	DTUsuario dtUsu = (DTUsuario) session.getAttribute("datosUsuario");
        	String nickAsist = dtUsu.getNickName();
        	
        	Set<DTCompraWeb> comprasAsist;
			try {
				comprasAsist = ICU.listarComprasDeUsuarioWeb(nickAsist);
				List<DTCompraWeb> compList = new ArrayList<>(comprasAsist);
				compList.sort(Comparator.comparing(DTCompraWeb::getId));

				request.setAttribute("compras", compList);
				RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/views/listaRegistros.jsp");
				dispatcher.forward(request, response);
			} catch (NoExisteUsuarioExcepcion e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}				
	     } */
		 if (request.getServletPath().equals("/srvCompra")) {
			 doGETtNuevaCompra(request,response);
			 
		 }
		 else if(request.getServletPath().equals("/detalleCompra")){
			 doGETDetalleCompra(request,response);
		 }		
		 else if(request.getServletPath().equals("/asistenciaCompra")){
			 try {
				doGETAsistenciaCompra(request,response);
			 } catch (ServletException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			 } catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			 } catch (NoExisteUsuarioExcepcion e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			 }
		 }
		 else if(request.getServletPath().equals("/listaRegistros")){
			 try {
				doGETListaRegistros(request,response);
			 } catch (NoExisteUsuarioExcepcion e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			 }
		 }
		 
		
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 if (request.getServletPath().equals("/srvCompra")) {
			 doPOSTNuevaCompra(request,response);
			 
		 }
	}
	
	private void doGETAsistenciaCompra(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, NoExisteUsuarioExcepcion {
		HttpSession session = request.getSession(true);
		DTUsuario datosAsist = (DTUsuario) session.getAttribute("datosUsuario");
		String nickAsist = datosAsist.getNickName();
		String ediCompra = (String) request.getParameter("ediCompra");	

		ICU.aceptarCompraWeb(nickAsist, ediCompra);
				
		request.setAttribute("nickname", nickAsist);
		request.setAttribute("edicion", ediCompra);

		doGETDetalleCompra(request, response);
	}
	
	private  void doGETDetalleCompra(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String edicion = (String) request.getParameter("edicion");
		String nickname = (String) request.getParameter("nickname");
		if(edicion == null && nickname == null) {
			edicion = (String) request.getAttribute("edicion");
			nickname = (String) request.getAttribute("nickname");
		}
		DTCompra dtc = ICU.getDTCompra(nickname,edicion);
		DTAsistente dtu = (DTAsistente) ICU.getDTUsuario(nickname);
		
		DTEdicion dte = ICE.getEdicion(dtc.getEvento(), edicion);
		String nombrecompleto = dtu.getNombre() +" "+ dtu.getApellido();
		float costo = dtc.getCosto();
		LocalDate fecha = dtc.getFecha();
		String TRregistro = dtc.getTipoRegistro();
		String idCompra = dtc.getId();
		String esPatrocinado ;
		String evento = dtc.getEvento();
		if(costo == 0) {
			esPatrocinado = "Si";
		}else {
			esPatrocinado = "No";
		
		
		}
		request.setAttribute("ediCompra", edicion);
		request.setAttribute("evento", evento);
		request.setAttribute("ediciones", edicion);
		request.setAttribute("nickname", nickname);
		request.setAttribute("nombre", nombrecompleto);
		request.setAttribute("costo", costo);
		DateTimeFormatter customFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		request.setAttribute("fecha", fecha.format(customFormatter));
		request.setAttribute("TRregistro", TRregistro);
		request.setAttribute("esPatrocinado", esPatrocinado);
		request.setAttribute("confirmada", dtc.isAceptada());
		request.setAttribute("imgusu", (dtu.getImagen().equals(""))?"defaultUser.png":dtu.getImagen());
		request.setAttribute("imgedi", (dte.getImagen().equals(""))?"defaultUser.png":dte.getImagen());
		SrvEvento srv = new SrvEvento();
		srv.cargarCategorias(request, response,"WEB-INF/views/detalleCompra.jsp");
		
	}
	private  void doGETtNuevaCompra(HttpServletRequest request, HttpServletResponse response) {
		List<DTEvento> eventos = ordenarSetPorCampo(ICE.listarEventos(), DTEvento::getNombre);
		request.setAttribute("eventos", eventos);
		String eventoSeleccionado = (String) request.getParameter("eventoSelect");
		if (eventoSeleccionado != null){
			request.setAttribute("eventoSel", eventoSeleccionado);
			
		}else{
			
		}
		
		Map<String,List<DTTipoRegistro> > tregistros = new HashMap();
		if (eventoSeleccionado != null) {
			List<DTEdicion> ediciones = ordenarSetPorCampo(ICE.listarEdicionesConfirmadas(eventoSeleccionado), DTEdicion::getNombre); ;
			request.setAttribute("ediciones", ediciones);
			if (ediciones != null) {
				 
				for (DTEdicion dtedi : ediciones  )
					tregistros.put( dtedi.getNombre(), ordenarSetPorCampo(ICE.listarTipoRegistro(eventoSeleccionado,dtedi.getNombre()), DTTipoRegistro::getNombre));
								
			}
			
		}	
		request.setAttribute("tregistros", tregistros);
		try {
			request.getRequestDispatcher("WEB-INF/views/compra.jsp").forward(request, response);
		} catch (ServletException | IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	 }
	private  void doPOSTNuevaCompra(HttpServletRequest request, HttpServletResponse response) {
 		jakarta.servlet.http.HttpSession objSesion = request.getSession();
		
		DTUsuario dtu = (DTUsuario) objSesion.getAttribute("datosUsuario");
		String nick="";
		if(dtu != null) {
			nick = dtu.getNickName();
		}else{
			request.setAttribute("Error", "No ha iniciado sesion");
		}

		String eventoSeleccionado = (String) request.getParameter("evento");
		String edicion= (String) request.getParameter("aceptar").split(";")[0];
		String id = (String) request.getParameter("aceptar").split(";")[1];
		String registro= (String) request.getParameter("tipoRegistro".concat(id)).split(";")[2];
		String costostr= (String) request.getParameter("tipoRegistro".concat(id)).split(";")[1];
		float costo = Float.parseFloat(costostr);
		String cupon = (String) request.getParameter("cupon"); 
		LocalDate hoy = LocalDate.now();
		//System.out.print(eventoSeleccionado + " | "+edicion + " | "+id + " | "+registro + " | "+cupon + " | "+hoy + " | ");
		try {
			if(cupon != "" ) {
				if(ICE.validoCupon(nick,eventoSeleccionado, edicion, registro, cupon)) {
					costo = 0;
					ICE.altaDeRegistro(nick, eventoSeleccionado, edicion, registro, hoy, costo);
					request.setAttribute("ok","La compra se realizo correctamete con costo" + costo);
				}else {
					request.setAttribute("Error", "El codigo no es valido");
				}
		
			}else {
				ICE.altaDeRegistro(nick, eventoSeleccionado, edicion, registro, hoy, costo);
				request.setAttribute("ok","La compra se realizo correctamete con costo $" + costo);
			}
			
				} catch (NoTieneCupo e) {
			// TODO Auto-generated catch block
			request.setAttribute("Error", e.getMessage());
		} catch (YaTieneCompra e) {
			// TODO Auto-generated catch block
			request.setAttribute("Error", e.getMessage());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			request.setAttribute("Error", e.getMessage());
		}
		try {
			doGet(request, response);
		} catch (ServletException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	private void doGETListaRegistros(HttpServletRequest request, HttpServletResponse response) throws NoExisteUsuarioExcepcion, ServletException, IOException{
			HttpSession session = request.getSession();
			DTUsuario usu = (DTUsuario) session.getAttribute("datosUsuario");
			List<DTCompraWeb> compras = ordenarSetPorCampo(ICU.listarComprasDeUsuarioWeb(usu.getNickName()), DTCompraWeb::getFecha);
			String soloNoConfirmadas = request.getParameter("soloNoConfirmadas");
			request.setAttribute("soloNoConfirmadas", soloNoConfirmadas);
			request.setAttribute("compras", compras);
			request.setAttribute("nickname", usu.getNickName());
			SrvEvento srv = new SrvEvento();
			srv.cargarCategorias(request, response,"WEB-INF/views/listaRegistros.jsp");
	}
	
	}
	

