<%@ page import="java.util.HashSet" %>
<%@ page import="java.util.Set" %>
<%@ page import="logica.DTUsuario" %>
<%@ page import="logica.DTOrganizador" %>
<%@ page import="logica.DTAsistente" %>

<%

DTUsuario usuario = (DTUsuario) session.getAttribute("datosUsuario");
boolean esOrganizador = (usuario != null) && (usuario instanceof DTOrganizador);
boolean esAsistente = (usuario != null) && (usuario instanceof DTAsistente);
%>

<jsp:include page="routes.jsp"></jsp:include>



<!--
<div class=" col-xl-2 col-lg-2 col-md-3 col-sm-9 col-11 mb-3 mx-auto" style="margin-left:1px; margin-right:1px;">

    <% //if (esOrganizador) { %>
    
    <div class="row c2 cLetraRelleno text-center rt">
		<h5 class="negrita mt-1">Mi Perfil</h5>
    </div>
	<div class="row cLetra  rb fondo fuente1">
	    <div class="col-12"><a class="sinSubrayado" href="SrvEvento?destino=altaEvento">Alta de Evento</a></div>
		<div class="col-12"><a class="sinSubrayado" href="SrvEdicion?destino=altaEdicion">Alta de Edición</a></div>
		<div class="col-12"><a class="sinSubrayado" href="SrvUsuario?destino=altaInstitucion">Alta de Institución</a></div>
		<div class="col-12"><a class="sinSubrayado" href="SrvPatrocinio?destino=altaPatrocinio">Alta de Patrocinio</a></div>
		<div class="col-12"><a class="sinSubrayado" href="SrvTipoRegistro?destino=altaTipoRegistro">Alta de Tipo de Registro</a></div>
		<div class="col-12"><a class="sinSubrayado" href="SrvEdicion?destino=misEdiciones&nickOrg=<%=usuario.getNickName()%>">Mis ediciones</a></div>
	</div>
	<% //} %>
	
	<% //if (esAsistente) { %>
	
	<div class="row c2 cLetraRelleno text-center rt">
		<h5 class="negrita mt-1">Mi Perfil</h5>
	</div>
		<div class="row cLetra  rb fondo fuente1">
		<div class="col-12"><a class="sinSubrayado" href="SrvEvento?destino=indexLogeado">Consulta edición</a></div>
		<div class="col-12"><a class="sinSubrayado" href="listaRegistros?soloNoConfirmadas=false">Consulta registro</a></div>
		<div class="col-12"><a class="sinSubrayado" href="listaRegistros?soloNoConfirmadas=true">Confirmar asistencia</a></div>
	</div>
	<% //} %>		
</div>

-->
