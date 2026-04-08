package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProjectPage {
	

		WebDriver driver;
		
		public ProjectPage(WebDriver driver) {
			this.driver = driver;
			PageFactory.initElements(driver, this);
		}
		
		@FindBy(xpath = "//span[text()='Create Project']")
		private WebElement createProject;

		public WebElement getCreateProject() {
			return createProject;
		}
		
		@FindBy(name = "projectName")
		private WebElement projectNameTextfield;
		
		@FindBy(name = "createdBy")
		private WebElement createdByTextfield;
		
		@FindBy(xpath = "//label[text()='Project Manager*']/../following-sibling::div//select[@name='status']")
		private WebElement projectStatusDD;
		
		@FindBy(xpath = "//input[@value='Add Project']")
		private WebElement addProjectButton;

		@FindBy(xpath = "//div[@role='alert']")
		private WebElement successMessage;
		
		@FindBy(xpath = "//button[@class='btn btn-success']/../following-sibling::*//select[@class='form-control']")
		private WebElement searchProjectDropDown;
		
		@FindBy(xpath = "//input[@placeholder='Search by Project Name']")
		private WebElement searchByProjectNametextfield;
		
		@FindBy(xpath = "//table[@class='table table-striped table-hover']//td[1]")
		private WebElement projectId;
		
		@FindBy(xpath = "//input[@placeholder='Search by Project Id']")
		private WebElement searchByProjectIdtextfield;
		
		@FindBy(xpath = "//i[@title='Delete']")
		private WebElement deleteprojectimg;
		
		@FindBy(xpath = "//form//input[@value='Delete']")
		private WebElement deleteButtonInPopup;

		public WebElement getProjectNameTextfield() {
			return projectNameTextfield;
		}

		public WebElement getCreatedByTextfield() {
			return createdByTextfield;
		}

		public WebElement getProjectStatusDD() {
			return projectStatusDD;
		}

		public WebElement getAddProjectButton() {
			return addProjectButton;
		}

		public WebElement getSuccessMessage() {
			return successMessage;
		}

		public WebElement getSearchProjectDropDown() {
			return searchProjectDropDown;
		}

		public WebElement getSearchByProjectNametextfield() {
			return searchByProjectNametextfield;
		}

		public WebElement getProjectId() {
			return projectId;
		}

		public WebElement getSearchByProjectIdtextfield() {
			return searchByProjectIdtextfield;
		}

		public WebElement getDeleteprojectimg() {
			return deleteprojectimg;
		}

		public WebElement getDeleteButtonInPopup() {
			return deleteButtonInPopup;
		}
		
	}
	
	

