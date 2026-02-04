<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>

<%
Integer perfil = (Integer) session.getAttribute("usuario");
if (perfil == 1 || perfil == 2) {
%>

<%@ page
	import="com.valoraciones.controller.ClientesController ,com.valoraciones.Models.Clientes, java.util.Iterator
,java.util.List"%>
<html>
<head>
<meta charset="utf-8">
<meta http-equiv="X-UA-Compatible" content="IE=edge">
<title>Sistema Clientes| Inicio</title>
 <link rel="stylesheet" href="bower_components/bootstrap/dist/css/bootstrap.min.css">
        <!-- Font Awesome -->
        <link rel="stylesheet" href="bower_components/font-awesome/css/font-awesome.min.css">
        <!-- Ionicons -->
        <link rel="stylesheet" href="bower_components/Ionicons/css/ionicons.min.css">
        <!-- Theme style -->
        <link href="dist/css/AdminLTE.min.css" rel="stylesheet" type="text/css"/>

        <!-- AdminLTE Skins. We have chosen the skin-blue for this starter
              page. However, you can choose any other skin. Make sure you
              apply the skin class to the body tag so the changes take effect. -->
        <link rel="stylesheet" href="dist/css/skins/skin-blue.min.css">
        <link rel="stylesheet"
              href="https://fonts.googleapis.com/css?family=Source+Sans+Pro:300,400,600,700,300italic,400italic,600italic">
  <!-- Font Awesome -->
  <link rel="stylesheet" href="plugins/fontawesome-free/css/all.min.css">
  <!-- DataTables -->
  <link rel="stylesheet" href="plugins/datatables-bs4/css/dataTables.bootstrap4.min.css">
  <link rel="stylesheet" href="plugins/datatables-responsive/css/responsive.bootstrap4.min.css">
  <link rel="stylesheet" href="plugins/datatables-buttons/css/buttons.bootstrap4.min.css">
  <!-- Theme style -->
  <link rel="stylesheet" href="dist/css/adminlte.min.css">


<link rel="stylesheet"
	href="https://maxcdn.bootstrapcdn.com/bootstrap/4.0.0/css/bootstrap.min.css"
	integrity="sha384-Gn5384xqQ1aoWXA+058RXPxPg6fy4IWvTNh0E263XmFcJlSAwiGgFAW/dAiS6JXm"
	crossorigin="anonymous">


<link rel="stylesheet"
	href="https://cdn.datatables.net/2.1.6/css/dataTables.bootstrap5.css">

</head>

<body class="hold-transition skin-blue sidebar-mini">
	<div class="wrapper">

		<!-- Main Header -->
		<header class="main-header">
			<a href="#" class="logo"> <!-- mini logo for sidebar mini 50x50 pixels -->
				<span class="logo-mini"><b>S</b>SC</span> <!-- logo for regular state and mobile devices -->
				<span class="logo-lg"><b>Sistema </b>Clientes</span>
			</a>

			<!-- Header Navbar -->
			<nav class="navbar navbar-static-top" role="navigation">
				<!-- Sidebar toggle button-->
				<a href="#" class="sidebar-toggle" data-toggle="push-menu"
					role="button"> <span class="sr-only">Toggle navigation</span>
				</a>
				<!-- Navbar Right Menu -->
				<div class="navbar-custom-menu">
					<ul class="nav navbar-nav">
						<!-- User Account Menu -->
						<li class="dropdown user user-menu">
							<!-- Menu Toggle Button --> <a href="#" class="dropdown-toggle"
							data-toggle="dropdown"> <!-- The user image in the navbar-->
								<img src="dist/img/user2-160x160.jpg" class="user-image"
								alt="User Image"> <!-- hidden-xs hides the username on small devices so only the image appears. -->
								<span class="hidden-xs"> </span>
						</a>
							<ul class="dropdown-menu">
								<!-- The user image in the menu -->
								<li class="user-header"><img
									src="dist/img/user2-160x160.jpg" class="img-circle"
									alt="User Image">

									<p>
										- Administrador Contenidos <small> Usted es Super
											Administrador </small>
									</p></li>
								<!-- Menu Footer-->
								<li class="user-footer">
									<div class="pull-right">
										<a href="SeguridadServlet?accion=cerrar"
											class="btn btn-default btn-flat">Cerrar Session</a>
									</div>
								</li>
							</ul>
						</li>
					</ul>
				</div>
			</nav>
		</header>
		<!-- Left side column. contains the logo and sidebar -->
		<aside class="main-sidebar">

			<!-- sidebar: style can be found in sidebar.less -->
			<section class="sidebar">

				<!-- Sidebar user panel (optional) -->
				<div class="user-panel">
					<div class="pull-left image">
						<img src="dist/img/user2-160x160.jpg" class="img-circle"
							alt="User Image">
					</div>
					<div class="pull-left info">
						<p>Administrador Contenidos</p>
						<!-- Status -->
						<a href="#"><i class="fa fa-circle text-success"></i> Online</a>
					</div>
				</div>

				<!-- search form (Optional) -->
				<form action="#" method="get" class="sidebar-form">
					<div class="input-group">
						<input type="text" name="q" class="form-control"
							placeholder="Search..."> <span class="input-group-btn">
							<button type="submit" name="search" id="search-btn"
								class="btn btn-flat">
								<i class="fa fa-search"></i>
							</button>
						</span>
					</div>
				</form>
				<!-- /.search form -->

				<!-- Sidebar Menu -->
				<ul class="sidebar-menu" data-widget="tree">
					<li class="header">INICIO</li>
					<!-- Optionally, you can add icons to the links -->
					<li class="active"><a href="#"><i class="fa fa-link"></i>
							<span>Panel Administrativo</span></a></li>
					<li class="treeview"><a href="#"><i
							class="glyphicon glyphicon-th-large"></i> <span>Registros</span>
							<span class="pull-right-container"> <i
								class="fa fa-angle-left pull-right"></i>
						</span> </a>
						<ul class="treeview-menu">
							<li><a href="ClienteServlet"><i class="fa fa-archive"></i>Clientes</a></li>
							<li><a href="#"><i class="fa fa-tags"></i>Establecimientos</a></li>
							<li><a href="#"><i class="fa fa-cube"></i>Servicios</a></li>
							<li><a href="#"><i class="fa fa-users"></i>Usuarios</a></li>
							<li><a href="#"><i class="fa fa-users"></i>Valoracion</a></li>
						</ul></li>
					<li class="treeview"><a href="#"><i
							class="fa fa-cart-arrow-down"></i> <span>Opinion</span> <span
							class="pull-right-container"> <i
								class="fa fa-angle-left pull-right"></i>
						</span> </a>
						<ul class="treeview-menu">
							<li><a href="#"><i class="fa fa-cart-arrow-down"></i>Valoracion</a></li>
							<li><a href="#"><i class="fa fa-tags"></i>Quejas</a></li>
						</ul></li>
					<li class="treeview"><a href="#"><i
							class="fa fa-area-chart"></i> <span>Reportes</span> <span
							class="pull-right-container"> <i
								class="fa fa-angle-left pull-right"></i>
						</span> </a>
						<ul class="treeview-menu">
							<li><a href="#"><i class="fa fa-bar-chart"></i>Reportes
									Valoracion</a></li>
						</ul></li>
				</ul>
				<!-- /.sidebar-menu -->
			</section>
			<!-- /.sidebar -->
		</aside>

		<!-- Content Wrapper. Contains page content -->
		<div class="content-wrapper">
			<!-- Content Header (Page header) -->
			<section class="content-header">
				<h1>
					Cliente <small>Cliente</small>
				</h1>
				<ol class="breadcrumb">
					<li><a href="ClienteServlet?accion=redirigir"><i
							class="fa fa-dashboard"></i> Inicio</a></li>
					<li class="active">Panel Administrativo</li>
				</ol>
			</section>

			<section class="content">
				<div class="card">
					<div class="card-header">
						<h3 class="card-title">Listado de Clientes</h3>
					</div>
					<div class="card-body">
						<div
							style="float: left; margin: 0% 0% 0% 0%; width: 15%; padding: 0% 0% 0% 0%">




							<button type="button"
								class="btn btn-block btn-success  btn-lg add"
								data-toggle="modal" name="add" id="adds" data-target="#venModal">Agregar</button>
						</div>
						  <table id="example1" class="table table-bordered table-striped dataTable dtr-inline"
							style="width: 100%" aria-describedby="example1_info">
							<thead>
								<tr>
									<th>id</th>
									<th>Codigo Cliente</th>
									<th>Nombres</th>
									<th>Tipo Identificacion</th>
									<th>Telefono</th>
									<th>Correo</th>
									<th>Fecha</th>
									<th>Accion</th>
								</tr>
							</thead>
							<%
							ClientesController dao = new ClientesController();
							List<Clientes> ListClientes = dao.devolverListaClientes();
							Iterator<Clientes> iter = ListClientes.iterator();
							Clientes c = null;

							while (iter.hasNext()) {

								c = iter.next();
							%>
							<tbody>
								<tr>
									<td class="id"><%=c.getId()%></td>
									<td class="codigo"><%=c.getCodcliente()%></td>
									<td class="nombre"><%=c.getNombres()%></td>
									<td class="tipo"><%=c.getTipoidentificacion()%></td>
									<td class="telefono"><%=c.getTelefono()%></td>
									<td class="correo"><%=c.getCorreo()%></td>
									<td class="fecha"><%=c.getFecha()%></td>
									<td>
										<div
											style="float: left; margin: 0% 0% 0% 0%; width: 40%; padding: 0% 0% 0% 0%">


											<button type="submit" data-toggle="modal"
												data-target="#venModal" name="edit"
												class="btn btn-primary btn-xs edit btnEditar"
												id="edits">Editar</button>


                          	
										</div>
										<div
											style="float: left; margin: 0% 0% 0% 0%; width: 40%; padding: 0% 0% 0% 10%">

											<button type="submit" data-toggle="modal"
												data-target="#venModal" name="drop"
												class="btn btn-block btn-danger btn-lg  drop btnEliminar"
												id="drops">Eliminar</button>



										</div>
									</td>
								</tr>
								<%
								}
								%>

							</tbody>
							<tfoot>
								<tr>
									<th>id</th>
									<th>Codigo Cliente</th>
									<th>Nombres</th>
									<th>Tipo Identificacion</th>
									<th>Telefono</th>
									<th>Correo</th>
									<th>Fecha</th>
									<th>Accion</th>
								</tr>
							</tfoot>
						</table>

					</div>





					<div class="modal fade" id="venModal" tabindex="-1" role="dialog"
						aria-hidden="true">
						<div class="modal-dialog">
							<div class="modal-content">
								<form id="form_1" name="form_1"
									action="${pageContext.servletContext.contextPath}/ClienteServlet?accion=ingresar"
									role="form" method="Post">
									<div class="modal-header">
										<h4 class="modal-title"><div id="txtTilte"><p></p></div></h4>
										<button type="button" class="close" data-dismiss="modal"
											aria-label="Close">
											<span aria-hidden="true">&times;</span>
										</button>
									</div>
									<div class="modal-body">



										<div class="form-row">

											<div class="form-group col-md-6">
												<label>Tipo Identificacion</label> <select
													class="form-control" name="txtTipo" id="txtTipo">
													<option value="">--Por Favor Seleccione una Opcion--</option>
													<option value="1">Cedula Ciudadania</option>
													<option value="2">Tarjeta Identidad</option>
													<option value="3">Cedula Extrangeria</option>
												</select>

											</div>

											<div class="form-group col-md-6">
												<label>Numero Identificacion</label> <input type="text"
													name="txtCod" class="form-control" id="txtCod" value=""
													placeholder="Digite CodigoCliente">
													
														<input type="hidden" name="txtId" class="form-control"
													id="txtId" value="" placeholder="Digite CodigoCliente">
											</div>

										</div>

										<div class="form-row">
											<div class="form-group col-md-6">
												<label>nombres</label> <input type="text" name="txtNom"
													class="form-control" id="txtNom" value=""
													placeholder="Digite Nombre Cliente">
											</div>

											<div class="form-group col-md-6">
												<label>Telefono</label> <input type="text" name="txtTel"
													class="form-control" id="txtTel" value=""
													placeholder="Digite Fecha">
											</div>
										</div>

										<div class="form-row">
											<div class="form-group col-md-6">
												<label>fecha</label> <input type="text" name="txtFech"
													class="form-control" id="txtFech" value=""
													placeholder="Digite Nombre Cliente">
											</div>

											<div class="form-group col-md-6">
												<label>correo</label> <input type="text" name="txtCorr"
													class="form-control" id="txtCorr" value=""
													placeholder="Digite Fecha">
											</div>
										</div>

									</div>
									<div class="modal-footer justify-content-between">
										<button type="button" class="btn btn-default "
											data-dismiss="modal">Close</button>
											
											
										<button type="button" class="btn btn-primary btnOcultar1"
											name="btnGuardar" id="Registrar">Save
											changes</button>
											
										<button type="button" class="btn btn-secondary btnOcultar2"
											name="btnEditar" id="Editar">Edit
											changes</button>
											
												<button class="btn btn-danger btnOcultar3"
											name="btnEliminar" id="Eliminar"  >Drop
											changes</button>
											
											
												
									</div>
								</form>
							</div>

						</div>

					</div>

					


	
		<!-- /eliminar -->
		</section>
		<!-- /.content -->
	</div>
	<!-- /.content-wrapper -->

	<!-- Main Footer -->
	<footer class="main-footer">
		<!-- To the right -->
		<div class="pull-right hidden-xs">Anything you want</div>
		<!-- Default to the left -->
		<strong>Copyright &copy; 2024 <a href="#">SAC</a>.
		</strong> Todos los derechos reservados.
	</footer>

	<div class="control-sidebar-bg"></div>
	</div>

<!-- ./wrapper -->

<!-- jQuery -->
<script src="plugins/jquery/jquery.min.js"></script>
<!-- Bootstrap 4 -->
<script src="plugins/bootstrap/js/bootstrap.bundle.min.js"></script>
<!-- DataTables  & Plugins -->
<script src="plugins/datatables/jquery.dataTables.min.js"></script>
<script src="plugins/datatables-bs4/js/dataTables.bootstrap4.min.js"></script>
<script src="plugins/datatables-responsive/js/dataTables.responsive.min.js"></script>
<script src="plugins/datatables-responsive/js/responsive.bootstrap4.min.js"></script>
<script src="plugins/datatables-buttons/js/dataTables.buttons.min.js"></script>
<script src="plugins/datatables-buttons/js/buttons.bootstrap4.min.js"></script>
<script src="plugins/jszip/jszip.min.js"></script>
<script src="plugins/pdfmake/pdfmake.min.js"></script>
<script src="plugins/pdfmake/vfs_fonts.js"></script>
<script src="plugins/datatables-buttons/js/buttons.html5.min.js"></script>
<script src="plugins/datatables-buttons/js/buttons.print.min.js"></script>
<script src="plugins/datatables-buttons/js/buttons.colVis.min.js"></script>
<!-- AdminLTE App -->
<script src="dist/js/adminlte.min.js"></script>
<!-- AdminLTE for demo purposes -->
<script src="dist/js/demo.js"></script>
<!-- Page specific script -->

	<script src="https://code.jquery.com/jquery-3.2.1.slim.min.js"></script>



	<script
		src="https://cdnjs.cloudflare.com/ajax/libs/twitter-bootstrap/5.3.0/js/bootstrap.bundle.min.js"></script>
	<script src="https://cdn.datatables.net/2.1.6/js/dataTables.js"></script>
	<script
		src="https://cdn.datatables.net/2.1.6/js/dataTables.bootstrap5.js"></script>

	<script src="funciones/funcion.js"></script>


	<!-- Optionally, you can add Slimscroll and FastClick plugins.
             Both of these plugins are recommended to enhance the
             user experience. -->

<script>
  $(function () {
    $("#example1").DataTable({
      "responsive": true, "lengthChange": false, "autoWidth": false,
      "buttons": ["copy", "csv", "excel", "pdf", "print", "colvis"]
    }).buttons().container().appendTo('#example1_wrapper .col-md-6:eq(0)');
    $('#example2').DataTable({
      "paging": true,
      "lengthChange": false,
      "searching": false,
      "ordering": true,
      "info": true,
      "autoWidth": false,
      "responsive": true,
    });
  });
</script>

</body>
</html>
<%
} else {
response.sendRedirect("index.jsp");
}
%>