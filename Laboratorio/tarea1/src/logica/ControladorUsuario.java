package logica;

import excepciones.ExisteInstitucionExcepcion;
import excepciones.ExisteUsuarioExcepcion;
import excepciones.FechaNacimientoPosteriorExcepcion;
import excepciones.NoExisteEdicionExcepcion;
import excepciones.NoExisteEvento;
import excepciones.NoExisteInstitucion;
import excepciones.NoExisteTipoRegistro;
import excepciones.NoExisteUsuarioExcepcion;
import excepciones.SuperaCantidadGratuitos;
import excepciones.YatienePatrocinioException;

import java.time.LocalDate;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

	public class ControladorUsuario implements IControladorUsuario {
		private ManejadorUsuario musu;
		private ManejadorEvento medi;
		public ControladorUsuario() {
			musu = ManejadorUsuario.getInstance();
			medi = ManejadorEvento.getInstance();
		}   
	  
		public void crearAsistente(String nombre, String nickname, String correo, String apellido, LocalDate fechaNacimiento)	throws ExisteUsuarioExcepcion, FechaNacimientoPosteriorExcepcion {
			if (musu.existeUsuario(nickname, correo)){
				throw new ExisteUsuarioExcepcion("El usuario ya existe, volver a intentar ?");
			}else if (fechaNacimiento.isAfter(LocalDate.now())){
				throw new FechaNacimientoPosteriorExcepcion("La fecha de nacimiento es posterior a la de hoy, volver a intentar ?");
			}else {
				Asistente nuevo = new Asistente(nombre, nickname, correo, apellido, fechaNacimiento);
				musu.addUsuario(nuevo);			
			}
		}  
	
		public void modificarAsistente(String nombre, String nickname, String correo, String apellido, LocalDate fechaNacimiento) throws NoExisteUsuarioExcepcion, FechaNacimientoPosteriorExcepcion {
			if (!musu.existeUsuario(nickname, correo)) {
				throw new  NoExisteUsuarioExcepcion("El usuario ingresado no existe en sistema");
			}else if (fechaNacimiento.isAfter(LocalDate.now())){
				throw new FechaNacimientoPosteriorExcepcion("La fecha de nacimiento es posterior a la de hoy");
			}else {
				Asistente modificar = (Asistente) musu.getUsuario(nickname);
				modificar.modificarAsistente(nombre, nickname, correo, apellido, fechaNacimiento);			
			}
		}
	
		public void crearOrganizador(String nombre, String nickname, String correo, String descripcion, String paginaWeb)throws ExisteUsuarioExcepcion {
			if (musu.existeUsuario(nickname, correo)){
				throw new ExisteUsuarioExcepcion("El usuario ya existe, volver a intentar ?");
			}else {
				Organizador nuevo = new Organizador(nombre, nickname, correo, descripcion, paginaWeb);
				musu.addUsuario(nuevo);			
			}
		}
	
		public void modificarOrganizador(String nombre, String nickname, String correo, String descripcion, String paginaWeb) throws NoExisteUsuarioExcepcion {
			if (!musu.existeUsuario(nickname, correo)) {
				throw new  NoExisteUsuarioExcepcion("El usuario ingresado no existe en sistema");
			}else {
				Organizador modificar = (Organizador) musu.getUsuario(nickname);
				modificar.modificarOrganizador(nombre, nickname, correo, descripcion, paginaWeb);
			}
		}
	
		public void crearInstitucion(String nombre, String descripcion, String paginaWeb)throws ExisteInstitucionExcepcion {
			if (musu.existeInstitucion(nombre)) {
				throw new ExisteInstitucionExcepcion("La institucion existe, volver a intentar ?");
			}else {
				Institucion nueva = new Institucion(nombre, descripcion, paginaWeb);
				musu.addInstitucion(nueva);			
			}
		}
	 
		public Map<String, DTInstitucion> listarInstituciones() {
			Map<String, Institucion> instituciones = musu.getInstituciones();
			Map<String, DTInstitucion> dtResultado = new HashMap<String, DTInstitucion>();
			for (Institucion institucion : instituciones.values()) {
				DTInstitucion nueva = new DTInstitucion(institucion.getNombre(), institucion.getDescripcion(), institucion.getPaginaWeb());
				nueva.setImagen(institucion.getImagen());
				dtResultado.put(nueva.getNombre(), nueva);
			} 
			return dtResultado;
		} 
	
		public Map<String, DTUsuario> listarUsuarios() {
			Map<String, Usuario> usuarios = musu.getUsuarios();
			Map<String, DTUsuario> dtUsuarios = new HashMap<String, DTUsuario>();
			for (Usuario usuario : usuarios.values()) { 
				if (usuario.getClass() == Asistente.class) {
					DTAsistente nuevo = new DTAsistente(usuario.getNombre(), usuario.getNickName(), usuario.getCorreo(), ((Asistente) usuario).getApellido(), ((Asistente) usuario).getFechaNacimiento(), ((Asistente) usuario).getDTCompras() , ((Asistente) usuario).getInstitucion());
					nuevo.setImagen(usuario.getImagen());
					dtUsuarios.put(usuario.getNickName(), nuevo);
				}else {
					DTOrganizador nuevo = new DTOrganizador(usuario.getNombre(), usuario.getNickName(), usuario.getCorreo(), ((Organizador) usuario).getDescripcion(), ((Organizador) usuario).getPaginaWeb());
					nuevo.setImagen(usuario.getImagen());
					dtUsuarios.put(usuario.getNickName(), nuevo);
				}  
			}
			return dtUsuarios;
		}
		
		public Map<String, DTUsuario> listarAsistentes() { 
			Map<String, Usuario> usuarios = musu.getUsuarios();
			Map<String, DTUsuario> dtUsuarios = new HashMap<String, DTUsuario>();
			for (Usuario usuario : usuarios.values()) {
				if (usuario.getClass() == Asistente.class) {
					DTAsistente nuevo = new DTAsistente(usuario.getNombre(), usuario.getNickName(), usuario.getCorreo(), ((Asistente) usuario).getApellido(), ((Asistente) usuario).getFechaNacimiento(), ((Asistente) usuario).getDTCompras(), ((Asistente) usuario).getInstitucion());
					nuevo.setImagen(usuario.getImagen());
					dtUsuarios.put(nuevo.getNombre(), nuevo);
				} 
			} 
			return dtUsuarios;
		}
	
		public DTUsuario getDTUsuario(String usuario) { 
			Usuario usr= musu.getUsuario(usuario);
			if (usr.getClass() == Asistente.class) {
				DTAsistente dtBuscado = new DTAsistente(usr.getNombre(), usr.getNickName(), usr.getCorreo(), ((Asistente) usr).getApellido(), ((Asistente) usr).getFechaNacimiento(), ((Asistente) usr).getDTCompras(), ((Asistente) usr).getInstitucion());
				dtBuscado.setImagen(usr.getImagen());
				return dtBuscado;
			}else {
				DTOrganizador dtBuscado = new DTOrganizador(usr.getNombre(), usr.getNickName(), usr.getCorreo(), ((Organizador) usr).getDescripcion(), ((Organizador) usr).getPaginaWeb());
				Organizador org= (Organizador) usr;
				Set<DTEdicion>  edis = org.lisarDTEdiciones();
				dtBuscado.setEdiciones(edis);
				dtBuscado.setImagen(usr.getImagen());
				return dtBuscado; 
			}
		}
		public Set<DTEdicion> getSetEdiciones(String usuario) {
			Usuario usr= musu.getUsuario(usuario);
			Set<DTEdicion> ediciones = null;
			if (usr.getClass() == Organizador.class) {
				ediciones = new HashSet<>();
				ediciones = ((Organizador) usr).lisarDTEdiciones();
				
			}
			return ediciones;
			
		}
		public void crearPatrocinio(float aporteEcon, String codigo, LocalDate fecha, int cantGratis, ENivelPatrocinio enu, String tiporeg, String evento, String edicion, String institution) throws Exception {
			if (!musu.existeInstitucion(institution)) { 
				throw new NoExisteInstitucion("La institucion no existe");
			}else if (!medi.existeEvento(evento)) { 
				throw new NoExisteEvento("El evento no existe");
			}else if (medi.findEvento(evento).findEdicion(edicion) == null) {
				throw new NoExisteEdicionExcepcion("La edicion no existe");
			}else if (medi.findEvento(evento).findEdicion(edicion).getMisTipoRegistro().get(tiporeg) == null){
				throw new NoExisteTipoRegistro("No existe el tipo de registro");
			}else { 
				
				Institucion institucion = musu.getInstitucion(institution);
			    Evento event = medi.findEvento(evento); 
				Edicion edic = event.findEdicion(edicion);
				TipoRegistro tipoRegistro = edic.findTipoRegistro(tiporeg);
				 
				if (institucion.tienePatrocinio(tiporeg)) {
					throw new YatienePatrocinioException("Ya tiene este patrocinio, modificar datos? ");
				}else if (cantGratis*tipoRegistro.getCosto() > aporteEcon*0.2 ) {
					throw new SuperaCantidadGratuitos("Los registros gratuitos a otorgar supera el 20 % del aporte economico, modificar? ");
				}else { 
					Patrocinio patrocinio = new Patrocinio(aporteEcon, codigo, fecha, cantGratis, enu, tipoRegistro, institucion);
					institucion.addPatrocinio(patrocinio);
					tipoRegistro.addPatrocinio(patrocinio);
				}
			}
		} 
	
		public Set<DTPatrocinio> listarPatrocinios(String event, String edi) {
			Set<DTPatrocinio> resultado = new HashSet<DTPatrocinio>();
			Evento evento = medi.findEvento(event);
			if (evento != null) { 
				Edicion edicion = evento.findEdicion(edi); 
				if (edicion != null){
					DTEdicion dtedi = edicion.getDT();
					resultado = dtedi.getPatrocinios();
					if (resultado!= null) {
					}
				}
			}
			return resultado;
		}
		
		public Set<DTPatrocinio> listarPatrociniosAlt(String event, String edi) {
			Set<DTPatrocinio> resultado = new HashSet<DTPatrocinio>();
			Evento evento = medi.findEvento(event);
			if (evento != null) { 
				Edicion edicion = evento.findEdicion(edi); 
				if (edicion != null){
					Map<String, TipoRegistro> treg = edicion.getMisTipoRegistro();
					if (treg != null) {
						for (TipoRegistro reg:treg.values()) {
							if (reg.getPatrocinios()!= null) {
								Map<String, Patrocinio> patro  = reg.getPatrocinios();	
								for (Patrocinio ptrs: patro.values()) {
									resultado.add(ptrs.getDT());
								}
							}
						}
					}
				}
			}
			return resultado;
		}
	 
		public void setInstitucionAsistente(String asistente, String institucion) {
			Asistente asist = (Asistente) musu.getUsuario(asistente);
			if (asist != null) { 
				Institucion inst = musu.findInstitucion(institucion);
				asist.setInstitucion(inst);
			}
		}
		
		public Map<String, DTCompra> listarComprasDeUsuario(String nickname) throws NoExisteUsuarioExcepcion{
			Map<String, DTCompra> dtResultado = new HashMap<String, DTCompra>();
			if (!musu.existeUsuario(nickname, null)){ 
				throw new  NoExisteUsuarioExcepcion("El usuario ingresado no existe en sistema");
			}else if (esAsistente(nickname)) {
				Asistente asist = (Asistente) musu.getUsuario(nickname);
				Map<String, Compra> compras = asist.getCompras();
				if (compras.size()>0) {
					for (Compra cmp : compras.values()) {
						DTCompra nueva = new DTCompra(cmp.getId(), cmp.getFecha(), cmp.getCosto(), nickname, cmp.getEdicion().getNombre(), cmp.getTipoRegistro().getNombre(), cmp.getEdicion().getEvento().getNombre(), cmp.isAceptada());
						dtResultado.put(nueva.getId(), nueva);
					}
				} 
			}
			return dtResultado;
		}
		
		public Set<DTCompraWeb> listarComprasDeUsuarioWeb(String nickname) throws NoExisteUsuarioExcepcion{
			Map<String, DTCompra> compras=listarComprasDeUsuario(nickname);
			Set<DTCompraWeb> comprasWeb = new HashSet<DTCompraWeb>();
			for (DTCompra c : compras.values()) {
				Map<String, Edicion> edis =  medi.getEdiciones();
				String imagen ="";
				for (Edicion e: edis.values()) {
					if (e.getNombre().equals(c.getEdicion())) {
						imagen = e.getImagen();
					}
				}
				DTCompraWeb nueva = new DTCompraWeb(c.getId(), c.getFecha(), c.getCosto(), c.getAsistente(), c.getEdicion(), c.getTipoRegistro(), c.getEvento(), imagen, c.isAceptada());		
				comprasWeb.add(nueva);
			}
			return comprasWeb;
		}
		
		public void liberarManejadorUsuario() {
			musu.liberarManejador();
		}
		
		public DTCompra getDTCompra(String usuario, String idetificador) {
			if (esAsistente(usuario) && idetificador != null) {
				Asistente asist = (Asistente) musu.getUsuario(usuario);
				return asist.getCompras().get(idetificador).getDT();
			}else return null;
		}
		
		public boolean esAsistente(String usuario) { 
			if (usuario != null && musu.getUsuario(usuario) != null && musu.getUsuario(usuario).getClass().equals(Asistente.class)) {
				return true;
			}else return false;
		}
		
		public boolean tieneInstitucion(String asistente) {
			Asistente asist = (Asistente) musu.getUsuario(asistente);
			return asist.tieneInstitucion();
		}
		
		public String getInstitucionAsistente(String asistente) {
			Asistente asist = (Asistente) musu.getUsuario(asistente);
			if (tieneInstitucion(asistente)) { 
				return asist.getInstitucion().getNombre();
			}
			return "";
		}
		
		 public String findEvento(String  nickname, String edicion ) {
			 Usuario usr = musu.getUsuario(nickname);
			 Edicion edi= null;
			 if ( usr instanceof Asistente)
				 edi = ((Asistente) usr).getCompra(edicion).getEdicion();
			 if ( usr instanceof Organizador)
				 edi = ((Organizador) usr).findEdicion(edicion);
			 return edi.getEvento().getNombre();
		 }
		 
		 public boolean existeUsuario(String dato) {
			 return musu.existeUsuario(dato, dato);
		 }
	
		 public void cargarDatos(String ruta, String origen) throws Exception {
			new CargarDatos(ruta, origen);
		 }
	
		 public void setImagenUsuario(String usu, String img) {
			 Usuario usuario = musu.getUsuario(usu);
			 usuario.setImagen(img);
		 }
	 
	  	 public void setContraseniaUsuario(String usu, String contra) {
			 Usuario usuario = musu.getUsuario(usu);
			 usuario.setContrasenia(contra);
		 } 
	
		 public void setImagenInstitucion(String instit, String img) {
			Institucion inst = musu.getInstitucion(instit);
			inst.setImagen(img);
		 }
		 
		 public boolean login(String nombre, String contrasenia) { 
			Usuario usuario = musu.getUsuarioNickOrMail(nombre); 
			return usuario != null && usuario.getContrasenia().equals(contrasenia);
		 }
		 
		 public boolean loginAsistente(String nombre, String contrasenia) {
			 Usuario usuario = musu.getUsuarioNickOrMail(nombre);
			 return usuario != null && usuario.getContrasenia().equals(contrasenia) && usuario.getClass() == Asistente.class;
		 }
	
	
		 public Set<DTPatrocinio> listarPatrociniosregistro(String edicion, String registro) {
			 Edicion edi = medi.findEdicion(edicion);
			 Set<DTPatrocinio> ret = null;
			 Map<String, TipoRegistro> registros = null;
			 if (edi != null) {
				 registros = edi.getMisTipoRegistro();
				 TipoRegistro reg = registros.get(registro);
				 if (reg != null) {
					  ret = reg.dtPatrocinios();
				 }
			 }
			 return ret;
		 }
		 
		 public void aceptarCompraWeb(String nickAsis, String edicion) {     // PRECONDICIÓN: la compra existe en el sistema
			 Asistente asis = (Asistente) musu.getUsuario(nickAsis);
			 Compra comp = asis.getCompra(edicion);
			 comp.setAceptada(true);			 				
		 }
	}

