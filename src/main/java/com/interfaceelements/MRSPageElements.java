package com.interfaceelements;

public interface MRSPageElements {
	
		String username_id="username";
		String password_id="password";
		String location_id= "Inpatient Ward";
		String clickButton_id="loginButton"; 
		String validate_xpath="//*[@id='content']/child::div[2]/child::div";
		String patientReg_id="referenceapplication-registrationapp-registerPatient-homepageLink-referenceapplication-registrationapp-registerPatient-homepageLink-extension";
		String name_name="givenName";
		String familyName_name="familyName";
		String nxtButton_id="next-button";
		String gender_name="gender"; 
		String birthDate_id ="birthdateDay-field";
		String month_name="birthdateMonth"; 
		String year_id="birthdateYear-field";
		String add1_id="address1";
		String add2_id="address2";
		String city_id="cityVillage";
		String state_id="stateProvince";
		String country_id="country";
		String postalCode_id ="postalCode";
		String phoneNum_name="phoneNumber";
		String relation_id="relationship_type";  
		String PersonName_xpath="//*[@placeholder='Person Name']";
		
		String nameValid_xpath="//div[@id='dataCanvas']/div[1]/p[1]";
		//String nameValid_xpath="//span[text()='Name: ']/following-sibling::text()";
		//String nameValid_xpath="//div[@id='dataCanvas']/child::div/child::p[1]/child::span[@class='title']";
		String genderValid_xpath="//div[@id='dataCanvas']/div[1]/p[2]";
		String birthDateValid_xpath="//div[@id='dataCanvas']/div[1]/p[3]";
		String addressValid_xpath="//div[@id='dataCanvas']/div[1]/p[4]";
		String phoneNumberValid_xpath="//div[@id='dataCanvas']/div[1]/p[5]";
		String relativesValid_xpath="//div[@id='dataCanvas']/div[1]/p[6]";
		
		String confirm_id="submit";
		
		
		String startVisit_xpath="//*[@class='float-left']/child::div[1]/child::div[2]";
		String confirmButn_xpath="//button[@id='start-visit-with-visittype-confirm']";
		String clickAttach_id="attachments.attachments.visitActions.default";
		//String dropBox_id="visit-documents-dropzone";
		String dropBoxi_xpath="//*[@class='dz-default dz-message ng-binding']";
		String caption_xpath="//*[@placeholder='Enter a caption']";
		String uploadFile_xpath="//*[@class='confirm ng-binding']";
		//String validMsg_xpath="//p[text()='The attachment was successfully uploaded.']";
		String validMsg_xpath="//*[normalize-space(text())='The attachment was successfully uploaded.']";
		
		
		//String clickOnName_xpath="//*[@class='col-12 col-sm-auto']/child::h1/child::span/child::span[@class='PersonName-givenName']";
				//String clickOnName_xpath="//*[text()='Nan L']";
				String clickOnName_xpath="//h1[@class='mt-0 mb-2 name']//child::span//child::span[@class='PersonName-givenName']";
				//String checkFile_xapth="(//p[@class='ng-binding'])[3]";
				String checkFile_xapth="//p[@ng-show='obs.comment']";
				//div[@class='att_file-name ng-hide']/following-sibling::p[1]
				String dateLocation_xpath="//h3[text()='RECENT VISITS']//following::div[@class='info-body']/child::visitbyencountertype/child::ul/child::li[1]/child::a";
				String fileValidation_xpath="//div[@class='tag ng-binding ng-scope']";
				String endVisit_Xpath="//*[@class='action-section col-12 order-first d-lg-none']//child::ul/child::li[1]/child::a/child::div/child::div[2]";
				String clkYes_xpath="//div[@id='end-visit-dialog']//button[text()='Yes']";  //todo
				String startVisit2_xpath="//*[normalize-space(text())='Start Visit']";
				String clkConfirm_id="start-visit-with-visittype-confirm"; //todo
				String captureVitals_id="referenceapplication.realTime.vitals";
				String height_id="w8";
				String nxtBtn_id="next-button";
				String weight_id="w10";
				String calculateBMI_id="calculated-bmi";
				String saveForm_id="save-form";
				String save_xpath="//button[@type='submit']";
				//String endVisit2_xpath="//*[@id=\"visit-details\"]/div[2]/a[1]"; // clkyes
				//String endVisit2_xpath="(//a[contains(@class,'button task')])[1]";
				String endVisit2_xpath="//div[@class='visit-actions active-visit']//a[1]";
				//clk on name
				//
				//String actions_xpath="//div[@class='actions dropdown actioncog']";
				//String strtAction_xpath="//div[@class='actions dropdown actioncog']/child::ul/child::li[1]";
				//String mergeclk_xpath="//div[@class='actions dropdown actioncog']/child::ul/child::li[3]";
				String weightValue_xpath="//div//span[contains(text(), 'Weight (kg)')]//following::span//strong//preceding::span[@style ='float: left']//strong";
				String heightValue_xpath="//li//div//span//strong//following::li//div//span//strong";
				String calculatedBMI_id="calculated-bmi-wrapper";
				String reVisitDate1_xpath="//h3[text()='RECENT VISITS']//following::div[@class='info-body']/child::visitbyencountertype/child::ul/child::li[1]/child::a";
				String reVisitDate2_xpath="//h3[text()='RECENT VISITS']//following::div[@class='info-body']/child::visitbyencountertype/child::ul/child::li[2]/child::a";
				String reVisitVitalTag_xpath="//h3[text()='RECENT VISITS']//following::div[@class='info-body']/child::visitbyencountertype/child::ul/child::li[1]/child::div";
				String reVisitAttachTag_xpath="//h3[text()='RECENT VISITS']//following::div[@class='info-body']/child::visitbyencountertype/child::ul/child::li[2]/child::div";
				String mergeVisit_xpath="//div[normalize-space(text())='Merge Visits']";
				
				//String sltVital_xpath="//table/tbody/tr[1]/td[1]";
				String sltVital_xpath="//*[@id='mergeVisit-2912']";
				String sltAttach_xpath="//table/tbody/tr[2]/td[1]";
				String clkMerge_id="mergeVisitsBtn";
				String clkReturn_xpath="//input[@value='Return']";
				String dateVerify_xpath="//h3[text()='RECENT VISITS']//following::div[@class='info-body']/child::visitbyencountertype/child::ul/child::li/child::a";
				String tagVerify_xpath="//h3[text()='RECENT VISITS']//following::div[@class='info-body']/child::visitbyencountertype/child::ul/child::li/child::div";
				
				String clkAddPastVisit_xpath="//div[normalize-space(text())='Add Past Visit']";
				String disableDate_xpath="/html/body/div[2]/div[3]/table/tbody/tr[3]/td[2]";
				//String disableDate_xpath="//td[contains(@class,'day') and contains(@class,'disabled') and text()='14']";
				String clkCancel_xpath="//div[@class='dialog-content form']/child::p[2]/following::button[1]"; //clkonName
				String dltBtn_xpath="//div[normalize-space(text())='Delete Patient']";
				String reason_id="delete-reason";
				String clkCnfrm_xpath="//input[@id='delete-reason']/following::button[@class='confirm right' and text()='Confirm']";
				String toasterMsg_xpath="//div[@class='toast-item-wrapper']";
				String searchBtn_id="patient-search";
				String noResult_xpath="//*[@class='dataTables_empty']";

				
	

}
