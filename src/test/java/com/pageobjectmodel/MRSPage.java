package com.pageobjectmodel;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.BaseClass;
import com.interfaceelements.MRSPageElements;
import com.utilityfiles.ExcelUtility;

public class MRSPage extends BaseClass implements MRSPageElements {
	
		@FindBy(id = username_id)
		private WebElement username;
		
		@FindBy(id  =password_id)
		private WebElement password;
		
		@FindBy(id  =location_id)
		private WebElement location;
		
		@FindBy(id  =clickButton_id)
		private WebElement clkButn;
		
		@FindBy (xpath= validate_xpath)
		private WebElement txtValidate;
		
		@FindBy(id  =patientReg_id)
		private WebElement patientReg;
		
		@FindBy(name =name_name)
		private WebElement name;
		
		@FindBy(name=familyName_name)
		private WebElement familyName;
		
		@FindBy(id  =nxtButton_id)
		private WebElement nxtBtn;
		
		@FindBy(name=gender_name)
		private WebElement gender;
		
		@FindBy(id  =birthDate_id)
		private WebElement birthDate;
		
		@FindBy(name =month_name)
		private WebElement month;
		
		@FindBy(id  =year_id)
		private WebElement year;
		
		@FindBy(id  =add1_id)
		private WebElement address1;
		
		@FindBy(id  =add2_id)
		private WebElement address2;
		
		@FindBy(id  =city_id)
		private WebElement city;
		
		@FindBy(id  =state_id)
		private WebElement state;
		
		@FindBy(id  =country_id)
		private WebElement country;
		
		@FindBy (id=postalCode_id)
		private WebElement postalcode;
		
		@FindBy(name=phoneNum_name)
		private WebElement phoneNum;
		
		@FindBy(id  = relation_id)
		private WebElement relation;
		
		@FindBy(xpath =PersonName_xpath)
		private WebElement personName;
		
		@FindBy(xpath =nameValid_xpath)
		private WebElement nameValidate;
		
		@FindBy(xpath =genderValid_xpath)
		private WebElement genderValid;
		
		@FindBy(xpath =birthDateValid_xpath)
		private WebElement birthDateValid;
		
		@FindBy(xpath =addressValid_xpath)
		private WebElement addressValid;
		
		@FindBy(xpath =phoneNumberValid_xpath)
		private WebElement phoneNumberValid;
		
		@FindBy(xpath =relativesValid_xpath)
		private WebElement relativesValid;
		
		@FindBy(id  =confirm_id)
		private WebElement confirm;
		
		@FindBy (xpath=startVisit_xpath)
		private WebElement startVisitclk;
		
		@FindBy (xpath=confirmButn_xpath)
		private WebElement confirmBtn;
		
		@FindBy (id=clickAttach_id)
		private WebElement clickAttach;
		
		@FindBy (xpath=dropBoxi_xpath)
		private WebElement dropBox;
		
		@FindBy (xpath=caption_xpath)
		private WebElement caption;
		
		@FindBy (xpath=uploadFile_xpath)
		private WebElement uploadFile;
		
		@FindBy (xpath=validMsg_xpath)
		private WebElement validMsg;
		

		@FindBy (xpath=clickOnName_xpath)
		private WebElement clkOnName;
		
		@FindBy (xpath=checkFile_xapth)
		private WebElement checkFile;
		
		@FindBy (xpath=dateLocation_xpath)
		private WebElement dateLocation;
		
		@FindBy (xpath=fileValidation_xpath)
		private WebElement fileValidation;
		
		@FindBy (xpath=endVisit_Xpath)
		private WebElement endVisit;
		
		@FindBy (xpath=clkYes_xpath)
		private WebElement clkYes;
		
		@FindBy (xpath=startVisit_xpath)
		private WebElement startVisit2;
		
		@FindBy (id=clkConfirm_id)
		private WebElement clkConfirm;
		
		@FindBy (id=captureVitals_id)
		private WebElement captureVitals;
		
		@FindBy (id=height_id)
		private WebElement height;
		
		@FindBy (id=nxtBtn_id)
		private WebElement nxtBtn2;
		
		@FindBy (id=weight_id)
		private WebElement weight;
		
		@FindBy (id=calculateBMI_id)
		private WebElement calculateBMI;
		
		@FindBy (id=saveForm_id)
		private WebElement saveForm;
		
		@FindBy (xpath=save_xpath)
		private WebElement save;
		
		@FindBy (xpath=endVisit2_xpath)
		private WebElement endVisit2;
		
		@FindBy (xpath=weightValue_xpath)
		private WebElement weightValue;
		
		@FindBy (xpath=heightValue_xpath)
		private WebElement heightValue;
		
		@FindBy (id=calculatedBMI_id)
		private WebElement calculatedBMI;
		
		@FindBy (xpath=reVisitDate1_xpath)
		private WebElement reVisitDate1;
		
		@FindBy (xpath=reVisitDate2_xpath)
		private WebElement reVisitDate2;
		
		@FindBy (xpath=reVisitVitalTag_xpath)
		private WebElement reVisitVitalTag;
		
		@FindBy (xpath=reVisitAttachTag_xpath)
		private WebElement reVisitAttachTag;
		
		@FindBy (xpath=mergeVisit_xpath)
		private WebElement mergeVisit;
		
		@FindBy (xpath=sltVital_xpath)
		private WebElement sltVital;
		
		@FindBy (xpath=sltAttach_xpath)
		private WebElement sltAttach;
		
		@FindBy (id=clkMerge_id)
		private WebElement clkMerge;
		
		@FindBy (xpath=clkReturn_xpath)
		private WebElement clkReturn;
		
		@FindBy (xpath=dateVerify_xpath)
		private WebElement dateVerify;
		
		@FindBy (xpath=tagVerify_xpath)
		private WebElement tagVerify;
		
		@FindBy (xpath=clkAddPastVisit_xpath)
		private WebElement clkAddPastVisit;
		
		@FindBy (xpath=disableDate_xpath)
		private WebElement disableDate;
		
		@FindBy (xpath=clkCancel_xpath)
		private WebElement clkCancel;
		
		@FindBy (xpath=dltBtn_xpath)
		private WebElement dltBtn;
		
		@FindBy (id=reason_id)
		private WebElement reason;
		
		@FindBy (xpath=clkCnfrm_xpath)
		private WebElement clkCnfrm;
		
		@FindBy (xpath=toasterMsg_xpath)
		private WebElement toasterMsg;
		
		@FindBy (id=searchBtn_id)
		private WebElement searchBtn;
		
		@FindBy (xpath=noResult_xpath)
		private WebElement noResult;
	
		
		
		
		
		public MRSPage() {
			PageFactory.initElements(driver, this);
		}
		
		public void getUsername() {
			inputValues(username,ExcelUtility.getCellValue("ExcelSheet","UserName","Input"));
		}
		public void getPassword() {
			inputValues(password,ExcelUtility.getCellValue("ExcelSheet","Password","Input"));
		}
		public void getLocation() {
			elementClick(location);
		}
		public void getlogin() {
			elementClick(clkButn);
		}
		public void getValidate(String expected) {
			validation(txtValidate.getText(),expected);
		}
		public void getReg() {
			elementClick(patientReg);
		}
		public void getname() {
			inputValues(name,ExcelUtility.getCellValue("ExcelSheet","Name","Input"));
		}
		public void getFamilyName() {
			inputValues(familyName,ExcelUtility.getCellValue("ExcelSheet","FamilyName","Input"));
		}
		public void getNxtBtn() {
			elementClick(nxtBtn);
		}
		
		public void getGender() {
			selectDropDown(gender,"Index","1");
		}
		public void getDate() {
			inputValues(birthDate,ExcelUtility.getCellValue("ExcelSheet","BirthDate","Input"));
		}
		public void getMonth() {
			selectDropDown(month,"Index",ExcelUtility.getCellValue("ExcelSheet","Month","Input"));
		}
		public void getYear() {
			inputValues(year,ExcelUtility.getCellValue("ExcelSheet","Year","Input"));
		}
		public void getAddress() {
			inputValues(address1,ExcelUtility.getCellValue("ExcelSheet","Address1","Input"));
		}
		public void getAddress2() {
			inputValues(address2,ExcelUtility.getCellValue("ExcelSheet","Address2","Input"));
		}
		public void getCity() {
			inputValues(city,ExcelUtility.getCellValue("ExcelSheet","City","Input"));
		}
		public void getState() {
			inputValues(state,ExcelUtility.getCellValue("ExcelSheet","State","Input"));
		}
		public void getCountry() {
			inputValues(country,ExcelUtility.getCellValue("ExcelSheet","Country","Input"));
		}
		public void getCode() {
			inputValues(postalcode,ExcelUtility.getCellValue("ExcelSheet","PostalCode","Input"));
		}
		public void getPhoneNum() {
			inputValues(phoneNum,ExcelUtility.getCellValue("ExcelSheet","PhoneNum","Input"));
		}
		public void getRelation() {
			selectDropDown(relation,"index","5");
		}
		public void getRelativeName() {
			inputValues(personName,ExcelUtility.getCellValue("ExcelSheet","RelativeName","Input"));
			localWait(5000);	
		}
		
		public void getDetailsValidation() {
		validation((nameValidate.getText().replace("Name: ","").trim()),((ExcelUtility.getCellValue("ExcelSheet","Name","Input"))+", "+(ExcelUtility.getCellValue("ExcelSheet","FamilyName","Input"))));
		explicitWait(3000, "visibility", genderValid);
		validation(genderValid.getText().replace("Gender: ","").trim(),ExcelUtility.getCellValue("ExcelSheet","GenderValidation","Input"));
		validation(birthDateValid.getText().replace("Birthdate: ","").trim(),ExcelUtility.getCellValue("ExcelSheet","BirthDateValidation","Input"));
		validation((addressValid.getText().replace("Address: ","").trim()),ExcelUtility.getCellValue("ExcelSheet","AddressValidation","Input"));
		explicitWait(8000, "visibility", phoneNumberValid);
		validation((phoneNumberValid.getText().replace("Phone Number: ","")).trim(),ExcelUtility.getCellValue("ExcelSheet","PhoneNumValidation","Input"));
		System.out.println("Personal details validation success");	
		    
		}
		public void getConfirm() {
			elementClick(confirm);
		}
		
		public void getStartVisit() {
			localWait(3000);
			explicitWait(5000,"elementToBeClickable",startVisitclk);
			elementClick(startVisitclk);
		}
		public void getconfirmButton() {
			elementClick(confirmBtn);
		}
		public void getAttach() {
			explicitWait(5000,"elementToBeClickable",clickAttach);
			elementClick(clickAttach);
			localWait(3000);
	    }
		public void getDropBox() {
			explicitWait(5000,"elementToBeClickable",dropBox);
			elementClick(dropBox);
			fileUpload();
			localWait(3000);
		
	    }

		public void getCaption() {
			inputValues(caption,"WordFile");
	    }
		public void getUploadFile() {
			elementClick(uploadFile);
	    }
		public void getMessageValidation() {
			explicitWait(5000,"visibility",validMsg);
			validation(validMsg.getText(),ExcelUtility.getCellValue("ExcelSheet","Validation Message","Message"));
	    }
		public boolean getClickName(){
			localWait(5000);
			boolean enabled = clkOnName.isEnabled();
			elementClick(clkOnName);
			return enabled;
		}
		public void getCheckFile() {
			localWait(3000);
			validation(checkFile.getText(),ExcelUtility.getCellValue("ExcelSheet","Validation File","Message"));
			System.out.println("File is Uploaded");
		}
		
		public void getDates() {
			localWait(2000);
			String currentDate=datevalidation(dateLocation);
		    validation(dateLocation.getText(),currentDate);
			
		}
		public void getAttachementTag() {
		    validation(fileValidation.getText(),ExcelUtility.getCellValue("ExcelSheet","Validation File Tag","Message"));
		}
		
		public void getEndVisit() {
			navigateMethods("refresh");
			javaScriptExecutor(endVisit);
			elementClick(clkYes);
		}
		
		public void getStartVisit2() {
			explicitWait(5000,"elementToBeClickable",startVisit2);
			elementClick(startVisit2);
			elementClick(clkConfirm);
		}
		
		public void getCaptureVitals() {
			explicitWait(5000,"elementToBeClickable",captureVitals);
			elementClick(captureVitals);
		}
		
		public void getHeightAndWeight() {
			inputValues(height,ExcelUtility.getCellValue("ExcelSheet","Height","Input"));
			elementClick(nxtBtn);
			inputValues(weight,ExcelUtility.getCellValue("ExcelSheet","Weight","Input"));
			elementClick(nxtBtn);
		}
		
		
		public void getSaveForm() {
			elementClick(saveForm);
			elementClick(save);
		}
		public void getEnd() {
			explicitWait(5000,"elementToBeClickable",endVisit2);
			elementClick(endVisit2);
			elementClick(clkYes);
		}
		
		public void getStart3() {
			localWait(5000);
			elementClick(clkOnName);
		}
		public void getValid() {
			localWait(5000);
			validation(weightValue.getText(),ExcelUtility.getCellValue("ExcelSheet", "Weight", "Input"));
			validation(heightValue.getText(),ExcelUtility.getCellValue("ExcelSheet", "Height", "Input"));
		}
		
		public void getBMI() {
			String height = ExcelUtility.getCellValue("ExcelSheet", "Height", "Input");
		    String weight = ExcelUtility.getCellValue("ExcelSheet", "Weight", "Input");
			String bmi=bmiCalculation(height,weight);
			validation(calculatedBMI.getText().replace("Patient's BMI is: ","").trim(),bmi);
			
		}
		public void getVitalValid() {
			String currentDate=datevalidation(dateLocation);
			validation(reVisitDate1.getText(),currentDate);
			validation(reVisitVitalTag.getText(),ExcelUtility.getCellValue("ExcelSheet", "VitalValidation", "Message"));
			validation(reVisitDate2.getText(),currentDate);
			validation(reVisitAttachTag.getText(),ExcelUtility.getCellValue("ExcelSheet", "AttachmentValidation", "Message"));
		}
		
		public void getMergeAction() {
			elementClick(mergeVisit);
			
		}
		public void getSelectVital() {
			localWait(5000);
			checkBoxSelect();
		}
		public void getclkMerge() {
			elementClick(clkMerge);
		}
		
		public void getReturn() {
		     elementClick(clkReturn);
		}
		
		public void getVerification() {
			localWait(5000);
			String currentDate=datevalidation(dateLocation);
			validation(dateVerify.getText(),currentDate);}
		/*{
			String uploadedDate=dateLocation.getText().split("\\.")[0].trim();
    		DateTimeFormatter formatter=DateTimeFormatter.ofPattern("dd.MMM.yyyy", Locale.ENGLISH);
    		String currentDate=LocalDate.now().format(formatter);
    		if(uploadedDate.equals(currentDate)) {
    			System.out.println("File uploaded on "+ currentDate);
    		}
		    validation(dateVerify.getText(),currentDate);
			validation(tagVerify.getText(),ExcelUtility.getCellValue("ExcelSheet", "Tag Verify", "Message"));
		}*/
	
		public void getClkPastVisit() {
			elementClick(clkAddPastVisit);
		}

		public 	boolean getDisableDate() {
			localWait(3000);
			boolean disabled = disableDate.isEnabled();
			System.out.println(disabled);
			elementClick(disableDate);
			System.out.println("Date is Disabled");
			return disabled;
		}
		
		public void getCancel() {
			elementClick(clkCancel);
		}
		
		public void getRedirection() {
			elementClick(clkOnName);
		}
		public void getClkDelete() {
			elementClick(dltBtn);
		}
		public void getReason() {
			inputValues(reason,"I want to Delete");
		}
		public void getconfirm() {
			elementClick(clkCnfrm);
		}
		public void getToaster() {
			explicitWait(3000,"visibility", toasterMsg);
		    System.out.println("Toaster Message: "+toasterMsg.getText());
		}
	    public void getDeletedDetail() {
	    	explicitWait(3000,"visibility", searchBtn);
	    	inputValues(searchBtn,"Saranya");
	    	localWait(3000);
	    	System.out.println(noResult.getText());
	    	System.out.println("------- Project End-------");
	    }
}
