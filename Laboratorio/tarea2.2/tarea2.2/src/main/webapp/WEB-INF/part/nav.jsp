<%@ page import="logica.DTUsuario" %>

<% 
	String sesion = (String)session.getAttribute("estadoSesion");
	
    DTUsuario usuario = (DTUsuario) session.getAttribute("datosUsuario");
    String rutaImagen ="defaultUser.png";
    String nombre = "";
    if(usuario != null){
    	rutaImagen = usuario.getImagen();
    	nombre = usuario.getNombre();
    }

%>

<jsp:include page="routes.jsp"></jsp:include>

<nav class="navbar border-bottom border-body c2">
	<% if((sesion == null)|| !sesion.equals("logeado") ){ %>
		  <div class="container-fluid d-flex justify-content-center">
				<div class="col-4 text-light a text-center">
					<p class="casinSubrayado text-center text-light negrita" style="font-size: 40px;">Eventos Uy</p>
				</div>
		  </div>		  
		  
	<% }else{ %>		  
	
	<div class="container-fluid d-flex">
		<div class="text-light text-center">
			<p class="casinSubrayado text-center text-light negrita" style="font-size: 40px;">Eventos Uy</p>
		</div>
	    <div class="btn-group">
	        <p class="d-flex align-items-center text-light barra text-decoration-none px-2"<%=usuario.getNickName() %>>
	          <img src="media/users/<%=rutaImagen%>" class="rounded-circle img-fluid me-2" alt="Imagen no disponible" width="60" height="60">
	          <span class="menu"><%=nombre%></span>
	        </p>	         
	        <button type="button" class="btn btn-sm btn-outline-light dropdown-toggle dropdown-toggle-split" data-bs-toggle="dropdown" aria-expanded="false"></button>
	        <ul class="dropdown-menu dropdown-menu-end c2">
	          <li><a class="dropdown-item text-light" href="SrvEvento?destino=indexLogeado">Consulta edición</a></li>
	          <li><a class="dropdown-item text-light" href="listaRegistros?soloNoConfirmadas=false">Consulta registro</a></li>
	          <li><a class="dropdown-item text-light" href="listaRegistros?soloNoConfirmadas=true">Confirmar asistencia</a></li>
	          <li><a class="dropdown-item text-light" href="SrvUsuario?destino=cerrarSesion">Cerrar Sesión</a></li>
	        </ul>
    	</div>
  	</div>
  	<div class="container-fluid">

	<div class="col-3">		
	</div>
  </div>
	<% } %>	
 
</nav>

<script src="js/bootstrap.bundle.js"></script>