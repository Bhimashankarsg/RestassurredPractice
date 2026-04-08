package JACKSON_ser_deserilization;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Jackson_DeseTest {

	public static void main(String[] args) throws Throwable, DatabindException, IOException {
	
		
		
       ObjectMapper objmap = new ObjectMapper();
       Project1 pobj =objmap.readValue(new File("./projects.json"), Project1.class);
       System.out.println(pobj.getProjectName());
       System.out.println(pobj.getTeamsize());
       System.out.println(pobj.getStatus());
       System.out.println(pobj.getCreatedBy());
	}

}
