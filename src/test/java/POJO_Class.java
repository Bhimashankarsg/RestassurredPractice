import java.util.ArrayList;
import java.util.List;


public class POJO_Class {
     String projectName;
     String projectstatus;
     List<String>teammember;
     List<projectmanager>pobj;
     
     
	public POJO_Class(String projectName, String projectstatus, List<String> teammember, List<projectmanager> pobj) {
		super();
		this.projectName = projectName;
		this.projectstatus = projectstatus;
		this.teammember = teammember;
		this.pobj = pobj;
	}
	public String getProjectName() {
		return projectName;
	}
	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}
	public String getProjectstatus() {
		return projectstatus;
	}
	public void setProjectstatus(String projectstatus) {
		this.projectstatus = projectstatus;
	}
	public List<String> getTeammember() {
		return teammember;
	}
	public void setTeammember(List<String> teammember) {
		this.teammember = teammember;
	}
	public List<projectmanager> getPobj() {
		return pobj;
	}
	public void setPobj(List<projectmanager> pobj) {
		this.pobj = pobj;
	}
	  
     class projectmanager{
    	 String name;
    	 String id ;
		public projectmanager(String name, String id) {
			super();
			this.name = name;
			this.id = id;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getId() {
			return id;
		}
		public void setId(String id) {
			this.id = id;
		}
    	 
    	 
     }
     
    
     
}

     class Run3_Pojo{
	 
	 public static void main(String[] args) {
		List<String>lst = new ArrayList<String>();
		lst.add("jhon");
		lst.add("devid");
		lst.add("stev");
	 
		
		
	}
 }




