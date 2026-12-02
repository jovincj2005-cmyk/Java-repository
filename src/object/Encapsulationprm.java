package object;

public class Encapsulationprm {
	private int stdid;
	private String stname;
	private String stquali;
	
	

	public int getStdid() {
		return stdid;
	}
	public void setStdid(int stdid) {
		this.stdid = stdid;
	}
	public String getStname() {
		return stname;
	}
	public void setStname(String stname) {
		this.stname = stname;
	}
    public String getStquali() {
		return stquali;
	}
	public void setStquali(String stquali) {
		this.stquali = stquali;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Encapsulationprm bo=new Encapsulationprm();
		bo.setStdid(54);
		bo.getStdid();

	}

}
