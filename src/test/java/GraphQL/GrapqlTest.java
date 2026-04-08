package GraphQL;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static  io.restassured.RestAssured.*;



public class GrapqlTest {
	
	@Test
	public void sampleTest() {
		
		String query ="{ getAllProjects{ projectId projectName status } }";
		
		given()
		.contentType(ContentType.JSON)
		.body(query)
		.when()
		.post("http://49.249.28.218:8091/getAll")
		.then().log().all();
	
		
	}



    @Test
    public void sampletest01() {
       	
String query ="{ getAllProjects{ projectId projectName  } }";
		
		given()
		.contentType(ContentType.JSON)
		.body(query)
		.when()
		.post("http://49.249.28.218:8091/getAll")
		.then().log().all();
	
    }
    
    @Test
    public void addProject() {
    	
    	String query ="mutation { addProject( projectName: \"abcd1234\", teamSize: 0, createdBy: \"John\", createdOn: \"2025-07-05\", status: \"Created\" ) { projectId projectName teamSize createdBy createdOn status } }";
    	given()
		.contentType(ContentType.JSON)
		.body(query)
		.when()
		.post("http://49.249.28.218:8091/addProject-graphql")
		.then().log().all();
    	
    }
    
    
    @Test
    public void getEmployeesByProjectId() {
    	String query ="{ findProject(projectId:\"NH_PROJ_2320\"){ projectId projectName status createdBy teamSize } }";
    	given()
		.contentType(ContentType.JSON)
		.body(query)
		.when()
		.post("http://49.249.28.218:8091/getProjectByProjectId")
		.then().log().all();
    	
    	
    }
    
    @Test
    public void updateProjectTest() {
    	String query ="mutation { updateProject( projectId: \"NH_PROJ_2320\" projectName: \"Airtel0998\", teamSize: 0, createdBy: \"mnopp\", createdOn: \"2025-05-05\", status: \"Created\" ) { projectId projectName teamSize createdBy createdOn status } }";
    	given()
		.contentType(ContentType.JSON)
		.body(query)
		.when()
		.post("http://49.249.28.218:8091/updateProject-graphql")
		.then().log().all();
    	
    }

}













