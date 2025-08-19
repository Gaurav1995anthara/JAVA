package exceptionHandlings;

public enum Enummm {

	running("run"),
	stoped("stp"),
	error("err"),
	pass("pass");
	public String resource;
	
	Enummm(String resource){
		this.resource = resource;
	}

	

	public String getResource() {
		return resource;
	}
}
