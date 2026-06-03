<%@ page import="logica.DTUsuario"%>
<%@ page import="logica.DTAsistente"%>
<%@ page import="logica.DTOrganizador"%>
<%@ page import="logica.DTEdicion"%>
<%@ page import="logica.EEstadoEdicion"%>
<%@ page import="logica.DTCompraWeb"%>
<%@ page import="java.util.Set" %>
<%@ page import="java.util.List" %>
<%

	List<DTCompraWeb>  compras = null;
	DTAsistente asist = null;
	DTOrganizador organiza = null;
	Set<DTEdicion> ediciones = null;
	boolean miperfil = false;

	DTUsuario usu = (DTUsuario)request.getAttribute("detalleUsuario");
	String rutaImagen =(usu.getImagen().equals(""))?"defaultUser.png":usu.getImagen();
	
	String sesion = (String)session.getAttribute("estadoSesion");
    if(sesion != null &&  sesion.equals("logeado")){
        DTUsuario usuario = (DTUsuario) session.getAttribute("datosUsuario");
        if(usuario.getNickName().equals(usu.getNickName())){
        	miperfil = true;
        }
    }

	String tipo = (String)request.getAttribute("tipo");
	
	if(tipo.equals("asistente")){
		asist = (DTAsistente)request.getAttribute("detalleUsuario");
		compras = (List<DTCompraWeb>)request.getAttribute("comprasUsuario");
	}else{
		organiza = (DTOrganizador)request.getAttribute("detalleUsuario");
		ediciones =  organiza.getEdiciones();
	}
	
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Eventos Uy</title>
</head>
<body>
	<jsp:include page="../part/nav.jsp"></jsp:include>
	<div class="container-fluid text-center mt-3 mx-auto ">    
		<div class="row">
		    <jsp:include page="../part/leftNav.jsp"></jsp:include>
			<div class="col-11 col-xl-9 col-lg-9 col-md-8 col-sm-9 mx-auto">
				<div class="row">
					<div class="row rt c2 cLetraRelleno text-start mx-auto ">
						<h5 class="negrita mt-1 ms-1 ">Perfil del usuario:</h5>
					</div>
					<div class="col-md-9 mt-2">
				  		<div class="row text-start">
				  			<div class="col-xl-4 col-lg-4 col-md-6 col-sm-7 col-5 col ">
				  				<img src="media/users/<%=rutaImagen%>" class="imgorigin rounded float-start img-fluid bordes" alt="Imagen no disponible" width="230" height="220">
				  			</div>
				  			<div class="col-xl-8 col-lg-8 col-md-6 col-sm-5 col-7">
				  				<h3 class="fuente1 resptext negrita "><%=usu.getNombre()%></h3>
				  			</div>
				  		</div>
				  		<div class="row mt-4 text-start ">
						  			<p class=" lh-1"><span class="negrita fuente1 ajustarTexto"> Nickname:</span><span class="ajustarTexto"> <%=usu.getNickName()%></span> </p>
						  			<p class=" lh-1"><span class="negrita fuente1 ajustarTexto"> Email:</span><span class="ajustarTexto"> <%=usu.getCorreo()%></span> </p>
				  			<% if(tipo.equals("asistente")){ %>
						  			<p  class="lh-1"><span class="negrita fuente1 ajustarTexto"> Apellido:</span><span class="ajustarTexto"><%=asist.getApellido()%></span></p>
						  			<p  class="lh-1"><span class="negrita fuente1 ajustarTexto"> Fecha de nacimiento:</span><span class="ajustarTexto"><%=asist.getFechaNacimiento()%></span></p>
						  		    <p  class="lh-1"><span class="negrita fuente1 ajustarTexto"> Institución:</span><span class="ajustarTexto"><%=asist.getInstitucion()%></span></p>	
				  		    <% }else{ %>
				  		          	<p class="lh-1"><span class="negrita fuente1 ajustarTexto">Descripción: </span><span class="ajustarTexto"><%=organiza.getDescripcion()%></span></p>
      								<p class="lh-1"><span class="negrita fuente1 ajustarTexto">Sitio Web: </span><span class="ajustarTexto"><%=organiza.getPaginaWeb()%></span></p>	
				  		    <% } %>
				  		</div>
					</div>
					<div class="col-md-3"><!-- NAV DERECHO -->
						<% if(tipo.equals("asistente") && compras != null){ %>
							<div class="row  c5 cLetraRelleno text-center bordes mt-4 ">
							   	<h6 class="negrita">Registros a ediciones:</h6>
							</div>
							<div class="rounded mx-auto rb">
								<% if(compras != null){ %>
									<% for(DTCompraWeb c : compras){ %>
										<% String imgCompra =(c.getImagenEdicion().equals(""))?"defaultCompra.png":c.getImagenEdicion();  %>
										<div class="row fondo">
										   	<a class="mid sinSubrayado" href="detalleCompra?edicion=<%=c.getEdicion()%>&nickname=<%=usu.getNickName()%>">
										   		<img src="media/ediciones/<%=imgCompra%>" class="imgorigin rounded img-fluid mt-1" alt="Imagen no disponible" width="150" height="150" style="display: block; margin: 0 auto;">  
										   	</a>
										   	<a class="sinSubrayado" href="detalleCompra?edicion=<%=c.getEdicion()%>&nickname=<%=usu.getNickName()%>" style="text-align: center;"> <%=c.getEdicion()%></a>
										</div>
									<% } %>
								<% } %>
							</div>
						<% }else if(tipo.equals("organizador")){ %>
							<div class="row  c5 cLetraRelleno text-center bordes mt-4 ">
							   	<h6 class="negrita">Ediciones de eventos:</h6>
							</div>
							<div class="rounded mx-auto rb">
								<% if(ediciones != null){ %>
									<% for(DTEdicion e : ediciones){ %>
										<% if(e.getEstado().equals(EEstadoEdicion.CONFIRMADA)){ %>
											<% String imgCompra =(e.getImagen().equals(""))?"defaultCompra.png":e.getImagen();  %>
											<div class="row fondo">
											   	<a class="mid sinSubrayado" href="SrvEdicion?destino=detalleEdiciono&edicion=<%=e.getNombre()%>">
											   		<img src="media/ediciones/<%=imgCompra%>" class="imgorigin rounded img-fluid mt-1" alt="Imagen no disponible" width="150" height="150" style="display: block; margin: 0 auto;">  
											   	</a>
											   	<a class="sinSubrayado" href="SrvEdicion?destino=detalleEdiciono&edicion=<%=e.getNombre()%>&evento=noEsNecesario" style="text-align: center;"> <%=e.getNombre()%></a>
											</div>
										<% } %>
									<% } %>
								<% } %>
							</div>
							<% if(miperfil){ %>
								<div class="row  c5 cLetraRelleno text-center bordes mt-4 ">
								   	<h6 class="negrita">Ediciones de eventos Ingresadas:</h6>
								</div>
								<div class="rounded mx-auto rb">
									<% if(ediciones != null){ %>
										<% for(DTEdicion e : ediciones){ %>
											<% if(e.getEstado().equals(EEstadoEdicion.INGRESADA)){ %>
												<% String imgCompra =(e.getImagen().equals(""))?"defaultCompra.png":e.getImagen();  %>
												<div class="row fondo">
												   	<a class="mid sinSubrayado" href="SrvEdicion?destino=detalleEdiciono&edicion=<%=e.getNombre()%>&evento=noEsNecesario">
												   		<img src="media/ediciones/<%=imgCompra%>" class="imgorigin rounded img-fluid mt-1" alt="Imagen no disponible" width="150" height="150" style="display: block; margin: 0 auto;">  
												   	</a>
												   	<a class="sinSubrayado" href="SrvEdicion?destino=detalleEdiciono&edicion=<%=e.getNombre()%>&evento=noEsNecesario" style="text-align: center;"> <%=e.getNombre()%></a>
												</div>
											<% } %>
										<% } %>
									<% } %>
								</div>
								<div class="row  c5 cLetraRelleno text-center bordes mt-4 ">
								   	<h6 class="negrita">Ediciones de eventos Rechazadas:</h6>
								</div>
								<div class="rounded mx-auto rb">
									<% if(ediciones != null){ %>
										<% for(DTEdicion e : ediciones){ %>
											<% if(e.getEstado().equals(EEstadoEdicion.RECHAZADA)){ %>
												<% String imgCompra =(e.getImagen().equals(""))?"defaultCompra.png":e.getImagen();  %>
												<div class="row fondo">
												   	<a class="mid sinSubrayado" href="SrvEdicion?destino=detalleEdiciono&edicion=<%=e.getNombre()%>&evento=noEsNecesario">
												   		<img src="media/ediciones/<%=imgCompra%>" class="imgorigin rounded img-fluid mt-1" alt="Imagen no disponible" width="150" height="150" style="display: block; margin: 0 auto;">  
												   	</a>
												   	<a class="sinSubrayado" href="SrvEdicion?destino=detalleEdiciono&edicion=<%=e.getNombre()%>&evento=noEsNecesario" style="text-align: center;"> <%=e.getNombre()%></a>
												</div>
											<% } %>
										<% } %>
									<% } %>
								</div>
							<% } %>
						<% } %>
					</div>
				</div>
			</div>
		</div>
	</div>
</body>
</html>