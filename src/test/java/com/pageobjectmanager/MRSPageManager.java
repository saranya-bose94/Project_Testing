package com.pageobjectmanager;


import com.pageobjectmodel.MRSPage;
import com.utilityfiles.FileReaderManager;

public class MRSPageManager {

	private MRSPage mrspage;
	private FileReaderManager fileReader;
	
	public FileReaderManager getFileReader() {
		if(fileReader==null) {
			fileReader = new FileReaderManager();
			}
		return fileReader;
		
		
	}

	public MRSPage getMRSpage() {
		if(mrspage==null) {
			mrspage = new MRSPage();
			}
		return mrspage;
	}
}
