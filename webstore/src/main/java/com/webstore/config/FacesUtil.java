package com.webstore.config;

import javax.faces.context.FacesContext;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;

public class FacesUtil {
	
    FacesContext facesContext;

    private static FacesUtil facesU;

    private FacesUtil(FacesContext facesContext) {
        this.facesContext = facesContext;
    }

    public static FacesUtil currentInstance() {
        if (facesU == null) {
            facesU = new FacesUtil(FacesContext.getCurrentInstance());
        }
        return facesU;
    }
    

    public String getCookieValue(String nameCookie) {
        Cookie cook_ = (Cookie) facesContext.getExternalContext().getRequestCookieMap().get(nameCookie);
        if (cook_ != null) {
            return cook_.getValue();
        }
        return null;
    }

    public Object getSessionVar(String nombreVar) {
        return facesContext.getCurrentInstance().getExternalContext().getSessionMap().get(nombreVar);
    }

    public void setSessionVar(String nombreVar, Object valor) {
        facesContext.getCurrentInstance().getExternalContext().getSessionMap().put(nombreVar, valor);
    }

    public void destroySessionVar(String nomVar) {
        facesContext.getExternalContext().getSessionMap().remove(nomVar);
    }
    
    private void setMsg(String msg) {
        setSessionVar("msg_", msg);
    }

    private int msgCount() {
        if (getSessionVar("msgCount_") == null) {
            return 0;
        }
        return (Integer) getSessionVar("msgCount_");
    }

    private void msgCountRestart() {
        setSessionVar("msgCount_", 0);
    }

    private void msgCountAdd() {
        int n = msgCount() + 1;
        setSessionVar("msgCount_", n);
    }

    private String getMsg() {
        Object o = getSessionVar("msg_");
        if (o != null) {
            return o.toString();
        } else {
            return null;
        }
    }

    private void setMsgTitle(String msg) {
        setSessionVar("msgT_", msg);
    }

    private String getMsgTitle() {
        Object o = getSessionVar("msgT_");
        if (o != null) {
            return o.toString();
        } else {
            return null;
        }
    }

    private void setMsgStyle(String msg) {
        setSessionVar("msgS_", msg);
    }

    private String getMsgStyle() {
        Object o = getSessionVar("msgS_");
        if (o != null) {
            return o.toString();
        } else {
            return null;
        }
    }

    public String getMsgContent() {
        String t = getMsgTitle();
        String m = getMsg();
        if (t == null || t.trim().equals("")) {
            t = "";
        }
        if (m == null || m.trim().equals("")) {
            m = "";
        }
        if (t.isEmpty() && m.isEmpty()) {
            return "";
        }

        msgCountAdd();

        String s = "<div class='" + getMsgStyle() + "'><b>" + t + "</b> " + m + "</div>";

        if (msgCount() > 1) {
            setMsgTitle("");
            setMsg("");
            setMsgStyle("");
            msgCountRestart();
        }
        return s;
    }

    
    private void msg(String styleClass, String title, String msgContent) {
        setMsgTitle(title);
        setMsg(msgContent);
        setMsgStyle(styleClass);
    }

    public void msgInfo(String title, String msg) {
        msg("info-blue", title, msg);
    }

    public void msgWarning(String title, String msg) {
        msg("info-yellow", title, msg);
    }

    public void msgError(String title, String msg) {
        msg("info-red", title, msg);
    }

    public void msgOk(String title, String msg) {
        msg("info-green", title, msg);
    }
    
    public String getProtocolHostPortContext() {
        return getProtocolHostPortCP(false);
    }
    
    private String getPath() {
        HttpServletRequest r_ = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
        return r_.getContextPath();
    }
    
    private String getContext() {
        HttpServletRequest r_ = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
        return r_.getContextPath() + "/faces";
    }

    private String getProtocol() {
        HttpServletRequest r_ = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
        return r_.getScheme();
    }
    
    private String getHost() {
        HttpServletRequest r_ = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
        return r_.getServerName();
    }

    private Integer getPort() {
        HttpServletRequest r_ = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
        return r_.getServerPort();
    }
    
    private String buildProtocolPortCP(boolean isPath, String protocol, String host, Integer port) {
        String pp;
        if (isPath) {
            pp = getPath();
        } else {
            pp = getContext();
        }
        return protocol + "://" + host + ":" + port + pp;
    }
    

    
    private String getProtocolHostPortCP(boolean isPath) {
        String protocol = getProtocol();
        String host = getHost();
        Integer port = getPort();

        return buildProtocolPortCP(isPath, protocol, host, port);
    }
    

    public String getFacesParamValue(String nomParam) {
        FacesContext fc = facesContext.getCurrentInstance();
        if (fc == null) {
            fc = facesContext;
        }
        return fc.getExternalContext().getRequestParameterMap().get(nomParam);
    }
}
