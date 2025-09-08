package com.utilityfiles;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.junit.Assert;

public class FileReaderManager {
		private static FileInputStream fileInputStream;
		private static Properties property;
		
		private static void SetUpProperty()
		{
			
			File file=new File("E:\\New_Project\\OpenMRS\\src\\main\\resources\\MRSData.properties");
			try {
				fileInputStream =new FileInputStream(file);
				property = new Properties();
				property.load(fileInputStream);
			} catch (FileNotFoundException e) {
				Assert.fail("ERROR: OCCUR DURING FILE LOADING  ");
			}catch (IOException e) {
				Assert.fail("ERROR: OCCUR DURING FILE READING  ");
			}
		}
		
		
		public static String getDataProperty(String keyData)
		{
			SetUpProperty();
			String data=property.getProperty(keyData);
			return data;
		}

	


}
