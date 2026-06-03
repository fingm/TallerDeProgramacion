<%@ page import="java.util.HashSet" %>
<%@ page import="java.util.Set" %>
<%@ page import="logica.DTEdicion" %>

<%
	Set<DTEdicion> ediciones = (Set<DTEdicion>)request.getAttribute("ediciones");

%>

<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Principal</title>
</head>
<body>
	<jsp:include page="../part/nav.jsp"></jsp:include>
		<div class="container mt-3 text-center ">
		    <div class="row justify-content-md-center">
		    <div class="col col-lg-6 fondosuave rt rb">
		      <div class="row text-center c2 cLetraRelleno rts">
		        <h5 class="negrita">Alta de Tipo de Registro</h5>
		      </div>

		      <form id="formUsuario" class="needs-validation" name="altaUsu" method="POST" action="SrvTipoRegistro?formulario=altaTipoRegistro" novalidate>
				<div class="mb-3 text-start">
				<label for="edicion" class="altaUsuLetra">Edicion:</label>
				<select class="form-select" id="Evento" name="Evento" required>
		            <option selected disabled value="">Seleccione un edicion</option>
		            <option value="1">Maratón de Montevideo 2024</option>
					<option value="2">Tecnología Punta del Este 2026</option>
		            <option value="3">Web Summit 2026</option>
		          </select>
		        </div>
		        <div class="invalid-feedback">Seleccione una edicion</div>
		        <div class="mb-3 text-start">	
		          <label for="nombreTipo" class="altaUsuLetra">Nombre del tipo de registro:</label>
		          <input type="text" class="form-control" id="nombreTipo" name="nombreTipo" required>
		          <div class="invalid-feedback">Ingrese un nombre válido.</div>
		
		          <label for="descripcion" class="altaUsuLetra">Descripción:</label>
		          <input type="text" class="form-control" id="descripcion" name="descripcion" required>
		          <div class="invalid-feedback">Ingrese una descripcion.</div>
		
		          <label for="costo" class="altaUsuLetra">Costo:</label>
		          <input type="number" class="form-control" id="costo" name="costo" min="0" required>
		          <div class="invalid-feedback">Ingrese el costo.</div>
		
		          <label for="cupo" class="altaUsuLetra">Cupo:</label>
		          <input type="number" class="form-control" id="cupo" name="cupo" min="0" required>
		          <div class="invalid-feedback">Ingrese el cupo.</div>
		        </div>
		
		        <div class="d-grid gap-2 d-md-flex justify-content-md-end mt-3">
		          <button type="submit" class="btn btn-primary me-md-2 mb-2 c2 btn-sm negrita fuente1">Confirmar</button>
		        </div>
		      </form>
		    </div>
	    </div>
    </div>
<script type="text/javascript">
	(() => {
	  'use strict'

	  // Fetch all the forms we want to apply custom Bootstrap validation styles to
	  const forms = document.querySelectorAll('.needs-validation')

	  // Loop over them and prevent submission
	  Array.from(forms).forEach(form => {
	    form.addEventListener('submit', event => {
	      if (!form.checkValidity()) {
	        event.preventDefault()
	        event.stopPropagation()
	      }

	      form.classList.add('was-validated')
	    }, false)
	  })
	})()
</script>




