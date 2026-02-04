package com.gestion.comercio.infrastructure.security.conf;

import com.gestion.comercio.infrastructure.config.properties.Propiedad;
import com.gestion.comercio.infrastructure.controller.RolesController;
import com.gestion.comercio.infrastructure.controller.UsuariosController;
import com.gestion.comercio.domain.models.Roles;
import com.gestion.comercio.domain.models.Usuarios;
import com.gestion.comercio.domain.utils.StringUtil;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import io.jsonwebtoken.InvalidClaimException;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.*;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;


import javax.crypto.spec.SecretKeySpec;
import javax.management.openmbean.InvalidKeyException;
import javax.naming.AuthenticationException;
import java.sql.SQLException;
import java.util.*;
import java.util.concurrent.atomic.AtomicReference;


public class AuthenticationService {

}
