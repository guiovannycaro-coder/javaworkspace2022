package com.ingenio.gestion_logistica.model;

public class Login {
	String useremail;
	String password;
	
	public Login(String useremail, String password) {
		this.useremail = useremail;
		this.password = password;
	}
	
	public Login() {
		this.useremail = useremail;
		this.password = password;
	}

	public String getUseremail() {
		return useremail;
	}

	public void setUseremail(String useremail) {
		this.useremail = useremail;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	@Override
	public String toString() {
		return "Login [useremail=" + useremail + ", password=" + password + "]";
	}
	
	
	
	
}
