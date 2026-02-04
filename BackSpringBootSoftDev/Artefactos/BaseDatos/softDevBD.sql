
CREATE SEQUENCE public.usuarios_usu_id_seq INCREMENT BY 1 START 1;
CREATE SEQUENCE public.TipoDocumento_tdoc_id_seq INCREMENT BY 1 START 1;
CREATE SEQUENCE public.Roles_rol_id_seq INCREMENT BY 1 START 1;
CREATE SEQUENCE public.pais_idpais_seq INCREMENT BY 1 START 1;
CREATE SEQUENCE public.departamentoestado_iddepartamento_seq INCREMENT BY 1 START 1;
CREATE SEQUENCE public.ciudad_idciudad_seq INCREMENT BY 1 START 1;

CREATE SEQUENCE public.prestamo_idPrestamo_seq INCREMENT BY 1 START 1;
CREATE SEQUENCE public.solicitudes_idSolicitud_seq INCREMENT BY 1 START 1;
CREATE SEQUENCE public.TipoSolicitud_tsol_id_seq INCREMENT BY 1 START 1;
CREATE SEQUENCE public.solicitudesUsuario_idSolicitudUsu_seq INCREMENT BY 1 START 1;

CREATE SEQUENCE public.persona_idpersona_seq INCREMENT BY 1 START 1;


CREATE SEQUENCE public.rolusuario_ruIdpu_seq INCREMENT BY 1 START 1;


CREATE SEQUENCE public.Secciones_secc_id_seq INCREMENT BY 1 START 1;

CREATE SEQUENCE public.noticias_notiIdNoticia_seq INCREMENT BY 1 START 1;

CREATE SEQUENCE public.SeccionNoticia_ruIdSeccNoti_seq INCREMENT BY 1 START 1;

CREATE SEQUENCE public.Contactos_conIdContacto_seq INCREMENT BY 1 START 1;

CREATE SEQUENCE public.Referencia_rfIdReferencia_seq INCREMENT BY 1 START 1;
CREATE SEQUENCE public.portafolio_notiIdNoticia_seq INCREMENT BY 1 START 1;


CREATE TABLE public.Usuarios
(
	usuId INTEGER DEFAULT nextval('usuarios_usu_id_seq'::regclass) NOT NULL,
	usuIdPersona INTEGER NOT NULL,
	usuCorreo VARCHAR NULL,
	usuContrasena VARCHAR NULL,
	usuEstado Boolean NOT NULL,
	usuCambioContrasena BOOL NOT NULL
) WITHOUT OIDS;


/* Add Primary Key */
ALTER TABLE public.Usuarios ADD CONSTRAINT Usuarios_pkey
	PRIMARY KEY (usuId);
	
	
	
	
	
CREATE TABLE public.Persona
(
	idPersona BIGINT DEFAULT nextval('persona_idpersona_seq'::regclass) NOT NULL,
	perNombre VARCHAR NOT NULL,
	perApellidos VARCHAR NOT NULL,
	perTipoDocumento INTEGER NOT NULL,
	perNumDocumento NUMERIC(20, 0) NOT NULL,
	perNumtelefono NUMERIC(15, 0) NULL,
	perEmail VARCHAR NULL,
	perDireccion TEXT NULL,
	perCelular NUMERIC(10, 0) NULL,
	perIdciudad INTEGER NULL,
	perImagen VARCHAR NULL
) WITHOUT OIDS;

/* Add Primary Key */
ALTER TABLE public.Persona ADD CONSTRAINT pkpersona
	PRIMARY KEY (idpersona);
	
	


/******************** Add Table: public.perfil_has_usuario ************************/

/* Build Table Structure */
CREATE TABLE public.RolUsuario
(
	ruIdpu BIGINT DEFAULT nextval('rolusuario_ruIdpu_seq'::regclass) NOT NULL,
	ruIdRol INTEGER NOT NULL,
	ruIdUsuario INTEGER NOT NULL
) WITHOUT OIDS;

/* Add Primary Key */
ALTER TABLE public.RolUsuario ADD CONSTRAINT RolUsuario_pkey
	PRIMARY KEY (ruIdpu);

	

	
	
	CREATE TABLE public.TipoDocumento
(
	tpIdTipoDocumento INTEGER DEFAULT nextval('TipoDocumento_tdoc_id_seq'::regclass) NOT NULL,
	tpDescripcion VARCHAR NOT NULL,
	tpEstado Boolean NOT NULL
	
) WITHOUT OIDS;

/* Add Primary Key */
ALTER TABLE public.TipoDocumento ADD CONSTRAINT TipoDocumento_pkey
	PRIMARY KEY (tpIdTipoDocumento);
	
	
		CREATE TABLE public.Roles
(
	idRol INTEGER DEFAULT nextval('Roles_rol_id_seq'::regclass) NOT NULL,
	descripcion VARCHAR NOT NULL,
	usuEstado Boolean NOT NULL
	
) WITHOUT OIDS;

/* Add Primary Key */
ALTER TABLE public.Roles ADD CONSTRAINT Roles_pkey
	PRIMARY KEY (idRol);
	
	
	CREATE TABLE public.pais
(
	idpais INTEGER DEFAULT nextval('pais_idpais_seq'::regclass) NOT NULL,
	nombre VARCHAR NOT NULL,
	cod_oficial_iso VARCHAR NULL,
	iso2 VARCHAR NOT NULL,
	iso3 VARCHAR NOT NULL,
	latitud DOUBLE PRECISION NULL,
	longitud DOUBLE PRECISION NULL,
	codpostal VARCHAR NULL
) WITHOUT OIDS;

/* Add Primary Key */
ALTER TABLE public.pais ADD CONSTRAINT pais_pkey
	PRIMARY KEY (idpais);
	
	
	
	CREATE TABLE public.departamentoestado
(
	iddepartamento INTEGER DEFAULT nextval('departamentoestado_iddepartamento_seq'::regclass) NOT NULL,
	idpais INTEGER NOT NULL,
	codoficial VARCHAR NOT NULL,
	nombre VARCHAR NOT NULL,
	latitud DOUBLE PRECISION NULL,
	longitud DOUBLE PRECISION NULL
) WITHOUT OIDS;

/* Add Primary Key */
ALTER TABLE public.departamentoestado ADD CONSTRAINT departamentoestado_pkey
	PRIMARY KEY (iddepartamento);

CREATE TABLE public.ciudad
(
	idciudad INTEGER DEFAULT nextval('ciudad_idciudad_seq'::regclass) NOT NULL,
	nombre VARCHAR NOT NULL,
	codoficial VARCHAR NULL,
	latitud DOUBLE PRECISION NULL,
	longitud DOUBLE PRECISION NULL,
	iddepartamento INTEGER NOT NULL,
	codpostal VARCHAR NULL
) WITHOUT OIDS;

/* Add Primary Key */
ALTER TABLE public.ciudad ADD CONSTRAINT ciudad_pkey
	PRIMARY KEY (idciudad);
	
	
	
	CREATE TABLE public.Noticias
(
	notiIdNoticia INTEGER DEFAULT nextval('noticias_notiIdNoticia_seq'::regclass) NOT NULL,
	titulo VARCHAR NOT NULL,
	descripcion VARCHAR NULL,
	imagen VARCHAR NOT NULL,
	url VARCHAR NOT NULL,
	documento VARCHAR NOT NULL
	
) WITHOUT OIDS;

/* Add Primary Key */
ALTER TABLE public.Noticias ADD CONSTRAINT Noticias_pkey
	PRIMARY KEY (notiIdNoticia);
	
	
			CREATE TABLE public.Secciones
(
	seIdSeccion INTEGER DEFAULT nextval('Secciones_secc_id_seq'::regclass) NOT NULL,
	seDescripcion VARCHAR NOT NULL,
	seEstado Boolean NOT NULL
	
) WITHOUT OIDS;

/* Add Primary Key */
ALTER TABLE public.Secciones ADD CONSTRAINT Secciones_pkey
	PRIMARY KEY (seIdSeccion);
	
	
	/******************** Add Table: public.perfil_has_usuario ************************/

/* Build Table Structure */
CREATE TABLE public.SeccionNoticia
(
	snIdSeccNoti BIGINT DEFAULT nextval('SeccionNoticia_ruIdSeccNoti_seq'::regclass) NOT NULL,
	snIdSeccion INTEGER NOT NULL,
	snIdNoticia INTEGER NOT NULL
) WITHOUT OIDS;

/* Add Primary Key */
ALTER TABLE public.SeccionNoticia ADD CONSTRAINT SeccionNoticia_pkey
	PRIMARY KEY (snIdSeccNoti);
	
	
	
	

		CREATE TABLE public.Contactos
(
	conIdContacto INTEGER DEFAULT nextval('Contactos_conIdContacto_seq'::regclass) NOT NULL,
	conNombre VARCHAR NOT NULL,
	conIdCiudad VARCHAR NOT NULL,
	conCorreo VARCHAR NULL,
	conTelefono VARCHAR NOT NULL,
	conRefId INTEGER NOT NULL
) WITHOUT OIDS;

/* Add Primary Key */
ALTER TABLE public.Contactos ADD CONSTRAINT Contactos_pkey
	PRIMARY KEY (conIdContacto);
	
	
	
	
		CREATE TABLE public.Referencia
(
	rfIdReferencia INTEGER DEFAULT nextval('Referencia_rfIdReferencia_seq'::regclass) NOT NULL,
	rfDescripcion VARCHAR NOT NULL,
	rfEstado Boolean NOT NULL
	
) WITHOUT OIDS;

ALTER TABLE public.Referencia ADD CONSTRAINT Referencia_pkey
	PRIMARY KEY (rfIdReferencia);
	
	
	
		CREATE TABLE public.Portafolio
(
	IdPortafolio INTEGER DEFAULT nextval('portafolio_notiIdNoticia_seq'::regclass) NOT NULL,
	titulo VARCHAR NOT NULL,
	descripcion VARCHAR NOT NULL,
	imagen VARCHAR NOT NULL,
	url VARCHAR NOT NULL,
	documento VARCHAR NOT NULL
	
) WITHOUT OIDS;


ALTER TABLE public.Portafolio ADD CONSTRAINT Portafolio_pkey
	PRIMARY KEY (IdPortafolio);








		

	
		/* Add Foreign Key: fk_Usuarios_persona */
ALTER TABLE public.Usuarios ADD CONSTRAINT fk_Usuarios_Persona
	FOREIGN KEY (usuIdPersona) REFERENCES public.Persona (IdPersona)
	ON UPDATE NO ACTION ON DELETE NO ACTION;
	
		/* Add Foreign Key: fk_Persona_TipoDocumento */
ALTER TABLE public.Persona ADD CONSTRAINT fk_Persona_TipoDocumento
	FOREIGN KEY (perTipoDocumento) REFERENCES public.TipoDocumento (tpIdTipoDocumento)
	ON UPDATE NO ACTION ON DELETE NO ACTION;
	
	
			/* Add Foreign Key: fk_Persona_Ciudad */
ALTER TABLE public.Persona ADD CONSTRAINT fk_Persona_Ciudad
	FOREIGN KEY (perIdciudad) REFERENCES public.Ciudad (idciudad)
	ON UPDATE NO ACTION ON DELETE NO ACTION;
	

		/* Add Foreign Key: fk_RolUsuarios_Roles */
ALTER TABLE public.RolUsuario ADD CONSTRAINT fk_rolusuario_Roles
	FOREIGN KEY (ruIdRol) REFERENCES public.Roles (idRol)
	ON UPDATE NO ACTION ON DELETE NO ACTION;
	
	
			/* Add Foreign Key: fk_Rolusuario_Usuario */
ALTER TABLE public.RolUsuario ADD CONSTRAINT fk_rolusuario_usuario
	FOREIGN KEY (ruIdUsuario) REFERENCES public.Roles (usuId)
	ON UPDATE NO ACTION ON DELETE NO ACTION;
	
	
		/* Add Foreign Key: fk_ciudad_departamentoestado */
	ALTER TABLE public.ciudad ADD CONSTRAINT fk_ciudad_departamentoestado
	FOREIGN KEY (iddepartamento) REFERENCES public.departamentoestado (iddepartamento)
	ON UPDATE NO ACTION ON DELETE NO ACTION;
	
	/* Add Foreign Key: fk_departamentoestado_pais */
ALTER TABLE public.departamentoestado ADD CONSTRAINT fk_departamentoestado_pais
	FOREIGN KEY (idpais) REFERENCES public.pais (idpais)
	ON UPDATE NO ACTION ON DELETE NO ACTION;
	
	
	
		/* Add Foreign Key: fk_SeccionNoticia_Secciones */
ALTER TABLE public.SeccionNoticia ADD CONSTRAINT fk_SeccionNoticia_Secciones
	FOREIGN KEY (snIdSeccion) REFERENCES public.Secciones (seIdSeccion)
	ON UPDATE NO ACTION ON DELETE NO ACTION;
	
	
		/* Add Foreign Key: fk_SeccionNoticia_Noticias */
ALTER TABLE public.SeccionNoticia ADD CONSTRAINT fk_SeccionNoticia_Noticias
	FOREIGN KEY (snIdNoticia) REFERENCES public.Noticias (notiIdNoticia)
	ON UPDATE NO ACTION ON DELETE NO ACTION;
	
	
	
		/* Add Foreign Key: fk_Contactos_Noticias */
ALTER TABLE public.Contactos ADD CONSTRAINT fk_SeccionNoticia_Referencia
	FOREIGN KEY (conRefId) REFERENCES public.Referencia (rfIdReferencia)
	ON UPDATE NO ACTION ON DELETE NO ACTION;
