package com.stepdefinition;

import com.base.BaseClass;
import com.pageobjectmanager.MRSPageManager;


import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class MRSstepDeff extends BaseClass {
	MRSPageManager pageManager = new MRSPageManager();
	
	@Given("User launch the Browser")
	public void user_launch_the_browser() {
		browserLaunch(pageManager.getFileReader().getDataProperty("browser"));
	}

	@When("User launch the URL")
	public void user_launch_the_url() {
		getUrl(pageManager.getFileReader().getDataProperty("url"));  

	 }

	@When("User enters username")
	public void user_enters_username() {
		pageManager.getMRSpage().getUsername();

	    	}

	@When("User enter password")
	public void user_enter_password() {
		pageManager.getMRSpage().getPassword();

	}

	@When("User Select any one location")
	public void user_select_any_one_location() {
		pageManager.getMRSpage().getLocation();	

	}

	@When("click on Login button")
	public void click_on_login_button() {
		pageManager.getMRSpage().getlogin();

	}

	@Then("validate that dashboard page {string}")
	public void validate_that_dashboard_page(String string) {
		pageManager.getMRSpage().getValidate(string);

	    	}

	@When("User click on Register")
	public void user_click_on_register() {
		pageManager.getMRSpage().getReg(); 

	}

	@When("User enters personal details name")
	public void user_enters_personal_details_name() {
		pageManager.getMRSpage().getname(); 

	    	}

	@When("User enter familyname")
	public void user_enter_familyname() {
		pageManager.getMRSpage().getFamilyName();

	    	}

	@When("click next button")
	public void click_next_button() {
		pageManager.getMRSpage().getNxtBtn(); 

	    	}

	@When("User select gender")
	public void user_select_gender() {
		pageManager.getMRSpage().getGender();

	}

	@When("User enter date")
	public void user_enter_date() {
		pageManager.getMRSpage().getDate();  

	    	}

	@When("User enter year")
	public void user_enter_year() {
		pageManager.getMRSpage().getYear();

	    	}

	@When("User select month")
	public void user_select_month() {
		pageManager.getMRSpage().getMonth(); 

	}

	@When("User enters address1")
	public void user_enters_address1() {
		pageManager.getMRSpage().getAddress();

	    	}

	@When("User enters address2")
	public void user_enters_address2() {
		pageManager.getMRSpage().getAddress2(); 

	    	}

	@When("User enter city")
	public void user_enter_city() {
		pageManager.getMRSpage().getCity();

	}

	@When("User enter state")
	public void user_enter_state() {
		pageManager.getMRSpage().getState();
	}

	@When("User enter country")
	public void user_enter_country() {
		pageManager.getMRSpage().getCountry();

	}

	@When("User enters phone number")
	public void user_enters_phone_number() {
		pageManager.getMRSpage().getPhoneNum();

	}

	@When("User select the relationship")
	public void user_select_the_relationship() {
		pageManager.getMRSpage().getRelation(); 

	}

	@When("User enter the relative name")
	public void user_enter_the_relative_name() {
		pageManager.getMRSpage().getRelativeName();

	}

	@Then("Verify the personal details")
	public void verify_the_personal_details() {
		pageManager.getMRSpage().getDetailsValidation();

	}

	@Then("click confirm button")
	public void click_confirm_button() {
		pageManager.getMRSpage().getConfirm(); 

	}
	
	@Given("User must click on Start Visit")
	public void user_must_click_on_start_visit() {
		pageManager.getMRSpage().getStartVisit();

	}

	@When("User must click confirm")
	public void user_must_click_confirm() {
		pageManager.getMRSpage().getconfirmButton();

	}

	@When("User must click Attachment")
	public void user_must_click_attachment() {
		pageManager.getMRSpage().getAttach();

	}

	@When("User should click dropzone")
	public void user_should_click_dropzone() {
		pageManager.getMRSpage().getDropBox();

	}

	@When("User must enter the caption")
	public void user_must_enter_the_caption() {
		pageManager.getMRSpage().getCaption();

	}

	@When("click upload button")
	public void click_upload_button() {
		pageManager.getMRSpage().getUploadFile();

	}

	@Then("User must validate the successfull message")
	public void user_must_validate_the_successfull_message() {
		pageManager.getMRSpage().getMessageValidation();

	}

	@Given("User Redirected to Person detail Page")
	public void user_redirected_to_person_detail_page() {
		pageManager.getMRSpage().getClickName();
  
	}

	@Then("Verify attachement section has attached")
	public void verify_attachement_section_has_attached() {
		pageManager.getMRSpage().getCheckFile();

	}

	@Then("Verify recent visit entry on current date and attachement Tag")
	public void verify_recent_visit_entry_on_current_date_and_attachement_tag() {
		pageManager.getMRSpage().getDates();
		pageManager.getMRSpage().getAttachementTag();
	}

	@When("User must click on End Visit action")
	public void user_must_click_on_end_visit_action() {
		pageManager.getMRSpage().getEndVisit();

	}

	@When("User must again  start visit action")
	public void user_must_again_start_visit_action() {
		pageManager.getMRSpage().getStartVisit2();

	}

	@When("User Click on Capture vitals menu")
	public void user_click_on_capture_vitals_menu() {
		pageManager.getMRSpage().getCaptureVitals();

	}

	@When("User Must enter Height and Weight")
	public void user_must_enter_height_and_weight() {
		pageManager.getMRSpage().getHeightAndWeight();

	}

	@Then("Verify Displayed BMI based on given Height and Weight")
	public void verify_displayed_bmi_based_on_given_height_and_weight() {
		pageManager.getMRSpage().getBMI();

	}

	@When("User must click Save form to Save")
	public void user_must_click_save_form_to_save() {
		pageManager.getMRSpage().getSaveForm();

	}

	@When("Click on End Visit")
	public void click_on_end_visit() {
		pageManager.getMRSpage().getEnd();

	}

	@Given("User must redirected to Patient Detail Page")
	public void user_must_redirected_to_patient_detail_page() {
	   pageManager.getMRSpage().getStart3();
	}

	@Then("Verify given Height and Weight is displayed correctly")
	public void verify_given_height_and_weight_is_displayed_correctly() {
	   pageManager.getMRSpage().getValid();
	   pageManager.getMRSpage().getBMI();
	}

	@Then("Verify Recent Visit has one more Entry for current date with Vitals Tag")
	public void verify_recent_visit_has_one_more_entry_for_current_date_with_vitals_tag() {
		pageManager.getMRSpage().getVitalValid();
	}

	@Then("User must click on Merge Visit")
	public void user_must_click_on_merge_visit() {
		pageManager.getMRSpage().getMergeAction();
	}

	@Then("User must select Vital and Attachment to merge")
	public void user_must_select_vital_and_attachment_to_merge() {
	    pageManager.getMRSpage().getSelectVital();	}

	@Then("User must click Merge Selected Visit")
	public void user_must_click_merge_selected_visit() {
		pageManager.getMRSpage().getclkMerge();
	}

	@Then("User must click Return button to Redirected to Patient details")
	public void user_must_click_return_button_to_redirected_to_patient_details() {
		pageManager.getMRSpage().getReturn();
	}

	@Then("Verify Recent visit has one entry with merged visits.")
	public void verify_recent_visit_has_one_entry_with_merged_visits() {
		pageManager.getMRSpage().getVerification();
	}

	@Then("User must click on Add Past Visit")
	public void user_must_click_on_add_past_visit() {
		pageManager.getMRSpage().getClkPastVisit();
	}

	@Then("Verify Future Date is Not Clickable")
	public void verify_future_date_is_not_clickable() {
		pageManager.getMRSpage().getDisableDate();
	}

	@Then("User must click cancel")
	public void user_must_click_cancel() {
		pageManager.getMRSpage().getCancel();
	}

	@Then("User Redirected to Patient Details")
	public void user_redirected_to_patient_details() {
		pageManager.getMRSpage().getRedirection();
	}

	@Then("User must click Delete button")
	public void user_must_click_delete_button() {
		pageManager.getMRSpage().getClkDelete();
	}

	@Then("User should Provide Reason to delete the Patient Details")
	public void user_should_provide_reason_to_delete_the_patient_details() {
		pageManager.getMRSpage().getReason();
	}

	@Then("User must click on confirm button")
	public void user_must_click_on_confirm_button() {
		pageManager.getMRSpage().getconfirm();
	}

	@Then("Verify the Toaster Message")
	public void verify_the_toaster_message() {
		pageManager.getMRSpage().getToaster();
	}

	@Then("Verify the deleted patient should not listed out in the table using search options")
	public void verify_the_deleted_patient_should_not_listed_out_in_the_table_using_search_options() {
		pageManager.getMRSpage().getDeletedDetail();
	}



}
