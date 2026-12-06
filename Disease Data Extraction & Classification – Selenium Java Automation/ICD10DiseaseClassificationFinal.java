package CodeConversion;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchWindowException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class codeConvert4same {

	
	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub

		
	System.setProperty("webdriver.chrome.driver", "C:\\Users\\manishas\\Desktop\\chromedriver.exe");
	WebDriver d = new ChromeDriver();
	
	d.get("http://www.icd10data.com/ICD10CM/Codes");
	

	int i,j,k,l,m,n ;
	String first, second;
	String Header = "Subcode,Description,sub2code,Description";
	
	ArrayList records = new ArrayList();
	
	
	
	// List <WebElement>  info = d.findElements(By.cssSelector("body > div.container.vp > div > ul.codeHierarchy > li > ul > li"));
	try
	{
	 
	 for (i=19; i<=21; i++)
		 
	 {		
		
				String P1 =  d.findElement(By.xpath("//HTML/body/div[2]/div/ul/li["+i+"]")).getText(); //text of A00-B99
				
				String ParentCode =  P1.substring(0, 7); 
				String ParentCodeDesc = P1.substring(8);
				
				System.out.println(ParentCode + " " + ParentCodeDesc);
				
				records.add("\""+ ParentCode + "\""+","+ ParentCodeDesc);
				
				d.findElement(By.cssSelector("body > div.container.vp > div > ul > li:nth-child("+i+") > a")).click(); // A00-B99 click
				
				List <WebElement> sublinks = d.findElements(By.cssSelector("ul.i51 > li"));
	
	for (j =1; j<=sublinks.size(); j++)
	{
		
		
		String SubCode = d.findElement(By.cssSelector("body > div.container.vp > div > ul > li:nth-child("+j+")")).getText();// text of A00-A09
		
		String f1 = SubCode.substring(0, 7);
		String s1 = SubCode.substring(8);
		
		System.out.println(f1);
		System.out.println(s1);
		records.add(","+"\""+ f1 +"\""+","+s1);
		
		d.findElement(By.cssSelector("body > div.container.vp > div > ul > li:nth-child("+j+") > a")).click();  //A00-A09 click
		List <WebElement> sub2links = d.findElements(By.cssSelector("body > div.container.vp > div > ul > li"));
		
		for(k= 1; k<=sub2links.size();k++)
		{
		String Sub3code = d.findElement(By.cssSelector("body > div.container.vp > div > ul > li:nth-child("+k+")")).getText(); //A00 get text
		
		String one = Sub3code.substring(0, 3);
		String two = Sub3code.substring(4);
		System.out.println(one  + ", " + two);
		
		records.add("\r\n"+"\""+one+"\""+","+"\""+two+"\"");
		
		d.findElement(By.cssSelector("body > div.container.vp > div > ul > li:nth-child("+k+") > a")).click();// A00 click
		
		List  <WebElement> sub3links = d.findElements(By.cssSelector("body > div.container.vp > div > ul.codeHierarchy > li > ul.tree > li"));
		
		for (l=1; l<=sub3links.size(); l++)
			
		{
		
	String classific = d.findElement(By.cssSelector("body > div.container.vp > div > ul.codeHierarchy > li > ul.tree > li:nth-child("+l+") > span")).getText(); //A00.0 
	
     first = classific.substring(0, 5);
    second = classific.substring(6);
    
	System.out.println("First = "+ first);
	System.out.println("second =" + second);
	
	records.add(","+"\""+first+"\""+","+"\""+second+"\"");
	// Thread.sleep(1000);
	if (!d.findElements(By.cssSelector("body > div.container.vp > div > ul.codeHierarchy > li > ul.tree > li:nth-child("+l+") > ul.tree > li")).isEmpty())
		
	{
	
	List <WebElement>  sub4links = d.findElements(By.cssSelector("body > div.container.vp > div > ul.codeHierarchy > li > ul.tree > li:nth-child("+l+") > ul.tree > li"));
	
	for (m = 1; m<= sub4links.size(); m++)
		
	{
	 String classific2 = d.findElement(By.cssSelector("body > div.container.vp > div > ul.codeHierarchy > li > ul.tree > li:nth-child("+l+") > ul.tree > li:nth-child("+m+") > span")).getText();
	 
	  String f4 = classific2.substring(0, 6);
	String s4 = classific2.substring(7);
	System.out.println(f4);
	System.out.println(s4);
	 
	records.add(","+"\""+f4+"\""+","+"\""+s4+"\"" +"\r\n");
	 
	}
	
	}
	
	
		} // end l
		
		d.findElement(By.xpath("/html/body/div[2]/div/ol/li[3]/a/span")).click();
		// d.findElement(By.cssSelector("body > div.container.vp > div > ol > li:nth-child(3) > a > span"));  // for back  click  A00-A09
		} //end k
	    d.findElement(By.xpath("/html/body/div[2]/div/table/tbody/tr[1]/td[2]/a")).click();
	    
		// d.findElement(By.cssSelector("body > div.container.vp > div > table > tbody > tr:nth-child(1) > td:nth-child(2) > a")).click(); // for back click A00-B99
		
	}//end j
	
	d.findElement(By.xpath("/html/body/div[2]/div/table/tbody/tr[1]/td[2]/a")).click();
	// d.findElement(By.cssSelector("body > div.container.vp > div > table > tbody > tr:nth-child(1) > td:nth-child(2) > a")).click();
	 } //end i
	
	}
	
	catch (NoSuchWindowException e)
	
	{
		System.out.println(e);
	}
	
	finally 
	{
File file = new File ("C:\\Users\\manishas\\Desktop\\CodeClinicalClassificFinal3.txt");
	
	if (!file.exists())
	{
		file.createNewFile();
	}

	  FileWriter fw = new FileWriter(file.getAbsoluteFile());
	  BufferedWriter  bw = new BufferedWriter(fw);
	  bw.write(Header +"\r\n");
	  for(n =0; n<=records.size()-1; n++)
	  {
	  bw.write(records.get(n)+ "");
	  
	  }
	  bw.close();
	  
	}
}
	
}
	