package com.valoracion.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.valoraciones.controller.valoracionesController;
import com.valoraciones.Models.Clientes;
import com.valoraciones.controller.ClientesController;

/**
 * Servlet implementation class ClienteServlet
 */
@WebServlet(name = "/ClienteServlet", urlPatterns = { "/ClienteServlet" })
public class ClienteServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	String nombres = "";
	Integer codCliente = -1;
	String fecha = "";
	String correo = "";
	Integer tipoIdentificacion = -1;
	String telefono = "";
	Clientes validar = null;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public ClienteServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String accion = request.getParameter("accion");
		HttpSession session = request.getSession(false);
		Integer perfil = (Integer) session.getAttribute("usuario");
		ClientesController misDatos = new ClientesController();
		System.err.println(perfil);

		try {

			if (accion != null) {

				switch (accion) {
				case "ingresar":
					Ingresar(request, response, misDatos);
					break;
				case "agregar":
					agregar(request, response, misDatos);
					break;
				case "actualizar":
					editar(request, response, misDatos);
					break;
				case "eliminar":
					eliminar(request, response, misDatos);
					break;
				case "redirigir":
					regresar(request, response, perfil);
					break;
				default:
					response.sendRedirect("index.jsp");
					break;
				}
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

	private void Ingresar(HttpServletRequest request, HttpServletResponse response, ClientesController misDatos)
			throws Exception {

		this.getServletConfig().getServletContext().getRequestDispatcher("/app-admin/clientes.jsp").forward(request,
				response);

	}

	private void agregar(HttpServletRequest request, HttpServletResponse response, ClientesController misDatos)
			throws Exception {
		System.err.println("entra agregar");

		codCliente = Integer.parseInt(request.getParameter("codigo"));
		nombres = request.getParameter("nombre");
		fecha = request.getParameter("fecha");
		correo = request.getParameter("correo");
		tipoIdentificacion = Integer.parseInt(request.getParameter("tipo"));
		telefono = request.getParameter("telefono");
		String mensaje = "Error";
		
		Clientes dato = null;
		dato = new Clientes(nombres, fecha, correo, 0, codCliente, tipoIdentificacion, telefono);

		if (!validaciones(request, response, nombres, codCliente, fecha, correo, tipoIdentificacion, telefono,
				misDatos, dato)) {
			return;
		}

		if (misDatos.agregarCliente(dato)) {

			response.getWriter().println("El  registro se registro correctamente");

		} else {

			response.getWriter().println("El registro no se registro correctamente");

		}

	}

	private void editar(HttpServletRequest request, HttpServletResponse response, ClientesController misDatos)
			throws Exception {

		Integer id = Integer.parseInt(request.getParameter("id"));
		Integer codCliente = Integer.parseInt(request.getParameter("codigo"));

		String nombres = request.getParameter("nombre");
		String fecha = request.getParameter("fecha");
		String correo = request.getParameter("correo");
		Integer tipoIdentificacion = Integer.parseInt(request.getParameter("tipo"));
		String telefono = request.getParameter("telefono");

		Clientes validar = null;

		Clientes dato = new Clientes();
		dato.setId(id);
		dato.setCodcliente(codCliente);
		dato.setNombres(nombres);
		dato.setFecha(fecha);
		dato.setCorreo(correo);
		dato.setTipoidentificacion(tipoIdentificacion);
		dato.setTelefono(telefono);

		validar = misDatos.buscarClientePorNombres(nombres);

		if (validar == null) {
			response.getWriter().print("El cliente no existe");
		} else {
			if (misDatos.actualizarCliente(dato)) {

				response.getWriter().println("El  registro se edito correctamente");
			} else {

				response.getWriter().println("El registro no se edito correctamente");
			}
		}

	}

	private void eliminar(HttpServletRequest request, HttpServletResponse response, ClientesController misDatos)
			throws Exception {
		Integer id = Integer.parseInt(request.getParameter("id"));

		if (misDatos.eliminarCliente(id)) {

			response.getWriter().println("El  registro se elimino correctamente");
		} else {

			response.getWriter().println("El registro no se elimino correctamente");
		}

	}

	private void regresar(HttpServletRequest request, HttpServletResponse response, int perfil) throws Exception {

		if (perfil == 1) {
			this.getServletConfig().getServletContext().getRequestDispatcher("/app-admin/administrador.jsp")
					.forward(request, response);
		}
		if (perfil == 2) {
			this.getServletConfig().getServletContext().getRequestDispatcher("/app-admin/empleado.jsp").forward(request,
					response);
		}
	}

	public boolean validaciones(HttpServletRequest request, HttpServletResponse response, String nombre,
			Integer codcliente, String Fecha, String Correo, Integer TipoIdentificacion, String Telefono,
			ClientesController misDatos,Clientes dato) throws Exception {

		if(dato == null) {
			response.getWriter().println("los  Campo no pueden estar vacios");
			return false;
			
		}
		
		if (nombre.isEmpty() && codcliente > 0 && Fecha.isEmpty() && Correo.isEmpty() && TipoIdentificacion > 0
				&& Telefono.isEmpty()) {
			response.getWriter().println("los  Campo no pueden estar vacios");
			return false;

		}
		if (nombre.isEmpty()) {
			response.getWriter().println("El Campo nombre esta vacio");
			return false;
		}

		if (codcliente < 0) {
			response.getWriter().println("El Campo Numero Identificacion esta vacio");
			return false;
		}

		if (Fecha.isEmpty()) {
			response.getWriter().println("El Campo Fecha esta vacio");
			return false;
		}

		if (Correo.isEmpty()) {
			response.getWriter().println("El Campo Correo esta vacio");
			return false;
		}

		if (TipoIdentificacion < 0) {
			response.getWriter().println("El Campo TipoIdentificacion esta vacio");
			return false;
		}

		if (Telefono.isEmpty()) {
			response.getWriter().println("El Campo Telefono esta vacio");
			return false;
		}

		validar = misDatos.buscarClientePorNombres(nombre);

		if (validar != null) {
			response.getWriter().println("El cliente ya existe");
			return false;
		}

		return true;
	}

}
