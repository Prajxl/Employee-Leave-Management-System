package jsp.springmvc;

public class Employee {
	private int eid;
	private int epassword;
	public int getEid() {
		return eid;
	}
	public void setEid(int eid) {
		this.eid = eid;
	}
	public int getEpassword() {
		return epassword;
	}
	public void setEpassword(int epassword) {
		this.epassword = epassword;
	}
	
	private int id=123;
	private int pass=1234;
	
	public int getId() {
		return id;
	}
	
	public int getPass() {
		return pass;
	}
	
	private String msg="Invalid Passowrd or Id";
	public String getMsg() {
		return msg;
	}


}
