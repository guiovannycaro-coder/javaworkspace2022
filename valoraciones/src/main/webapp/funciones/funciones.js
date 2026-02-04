function agregardatos(datos) {
alert(datos);
	d = datos.split('||');
	$('#txtIdu').val(d[0]);
	$('#txtTipou').val(d[1]);
	$('#txtCodu').val(d[2]);
	$('#txtNomu').val(d[3]);
	$('#txtTelu').val(d[4]);
	$('#txtFechu').val(d[5]);
	$('#txtCorru').val(d[6]);
}