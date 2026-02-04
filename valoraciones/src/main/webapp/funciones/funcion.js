function llenarFormulario(fila) {
	var id = $(fila).find(".id").text();
	var codigo = $(fila).find(".codigo").text();
	var nombre = $(fila).find(".nombre").text();
	var tipo = $(fila).find(".tipo").text();
	var telefono = $(fila).find(".telefono").text();
	var correo = $(fila).find(".correo").text();
	var fecha = $(fila).find(".fecha").text();

	$('#txtId').val(id);
	$('#txtTipo').val(tipo);
	$('#txtCod').val(codigo);
	$('#txtNom').val(nombre);
	$('#txtTel').val(telefono);
	$('#txtFech').val(fecha);
	$('#txtCorr').val(correo);

}

$(document).ready(function() {

	$(document).on('click', '.add', function() {
		$('#Registrar').click(function() {
			var tipo = $('#txtTipo').val();
			var codigo = $('#txtCod').val();
			var nombre = $('#txtNom').val();
			var telefono = $('#txtTel').val();
			var fecha = $('#txtFech').val();
			var correo = $('#txtCorr').val();

			datos = "tipo=" + tipo + "&codigo=" + codigo
				+ "&nombre=" + nombre + "&telefono=" + telefono
				+ "&fecha=" + fecha + "&correo=" + correo;

			$.ajax({
				type: "POST",
				method: "post",
				url: 'ClienteServlet?accion=agregar',
				data: datos,
				success: function(data) {
					alert(data);
				}
			});
		});
	});


	$(document).on('click', '.edit', function() {
		$('#Editar').click(function() {
			var id = $('#txtId').val();
			var tipo = $('#txtTipo').val();
			var codigo = $('#txtCod').val();
			var nombre = $('#txtNom').val();
			var telefono = $('#txtTel').val();
			var fecha = $('#txtFech').val();
			var correo = $('#txtCorr').val();

			datos = "id=" + id + "&tipo=" + tipo + "&codigo=" + codigo
				+ "&nombre=" + nombre + "&telefono=" + telefono
				+ "&fecha=" + fecha + "&correo=" + correo;
			alert(datos);
			$.ajax({
				type: "POST",
				method: "post",
				url: 'ClienteServlet?accion=actualizar',
				data: datos,
				success: function(data) {
					alert(data);
				}
			});
		});
	});


	$(document).on('click', '.drop', function() {
		$('#Eliminar').click(function() {
			var id = $('#txtId').val();
			var tipo = $('#txtTipo').val();
			var codigo = $('#txtCod').val();
			var nombre = $('#txtNom').val();
			var telefono = $('#txtTel').val();
			var fecha = $('#txtFech').val();
			var correo = $('#txtCorr').val();

			datos = "id=" + id + "&tipo=" + tipo + "&codigo=" + codigo
				+ "&nombre=" + nombre + "&telefono=" + telefono
				+ "&fecha=" + fecha + "&correo=" + correo;
		

			let text = "Esta seguro de eliminar el registro.";
			if (confirm(text) == true) {

				$.ajax({
					type: "POST",
					method: "post",
					url: 'ClienteServlet?accion=eliminar',
					data: datos,
					success: function(data) {
						alert(data);
					}
				});
			}



		});
	});


	$('#adds').click(function(e) {
		$('#txtTilte p').text("Agregar Cliente");
		$('#Editar').prop('disabled', true);
		$('#Eliminar').prop('disabled', true);
		$('#Registrar').removeAttr('disabled');
	});

	$('#edits').click(function(e) {
		$('#txtTilte p').text("Editar Cliente");
		llenarFormulario($(this).closest('tr'));
		$('#Registrar').attr('disabled', true);
		$('#Eliminar').attr('disabled', true);
		$('#Editar').removeAttr('disabled');
	});

	$('#drops').click(function(e) {
		$('#txtTilte p').text("Eliminar Cliente");
		llenarFormulario($(this).closest('tr'));
		$('#Registrar').attr('disabled', true);
		$('#Editar').attr('disabled', true);
		$('#Eliminar').removeAttr('disabled');
	});


});

