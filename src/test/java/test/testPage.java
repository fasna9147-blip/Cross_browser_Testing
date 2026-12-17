package test;



import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseClass;
import Page.GooglePage;



	public class testPage extends BaseClass{

		@Test
		
		public void OpenGoogle() {
			GooglePage gol = new GooglePage(driver);
			
			gol.openGoogle();
			String title = gol.getPageTitle();
			System.out.println("Title: " + title);
			
		
		}
		
		
		
	
			
			
		
	}

