package JACKSON_ser_deserilization;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;
  

//  @JsonPropertyOrder(
//		  value = {
//				  
//				  "createdBy",
//				  "projectName",
//				  "status",
//				  "teamsize"
//		  })
//    
// 

  @JsonIgnoreProperties(
		  value= {
				  "teamsize"
		  },allowSetters = true
		  )
  
  
 
   class Project1 {
	private String projectName;
	@JsonProperty(value="created By")
	private String CreatedBy;
	private String status;
	private int teamsize;
	
	
	private Project1() {}


	public Project1(String projectName, String createdBy, String status, int teamsize) {
		super();
		this.projectName = projectName;
		CreatedBy = createdBy;
		this.status = status;
		this.teamsize = teamsize;
	}


	public String getProjectName() {
		return projectName;
	}


	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}


	public String getCreatedBy() {
		return CreatedBy;
	}


	public void setCreatedBy(String createdBy) {
		CreatedBy = createdBy;
	}


	public String getStatus() {
		return status;
	}


	public void setStatus(String status) {
		this.status = status;
	}


	public int getTeamsize() {
		return teamsize;
	}


	public void setTeamsize(int teamsize) {
		this.teamsize = teamsize;
	}
	 
    
}
  
	   
	public class Project{
		public static void main(String[] args) throws Throwable, DatabindException, IOException {
		Project1 pobj =new Project1("Orange","mnopq","Created",0);
	ObjectMapper objmap = new ObjectMapper();
	objmap.writeValue(new File("./projects.json"), pobj);
	
		
			System.out.println("===end====");
		}
	}   
	   
   















