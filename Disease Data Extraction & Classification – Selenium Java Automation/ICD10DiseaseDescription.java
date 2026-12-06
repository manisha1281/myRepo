package CodeConversion;

import java.util.List;
import java.util.NoSuchElementException;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.poi.poifs.filesystem.FilteringDirectoryNode;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchWindowException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Convert3Update {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\manishas\\Desktop\\chromedriver.exe");

		WebDriver d = new ChromeDriver();

		d.get("http://www.icd10data.com/ICD10CM/Codes");
		int i, j, k, l, m;

		String Header = "Code,DiseaseCode,DiseaseDesc";
		ArrayList records = new ArrayList();
		try {

			for (i = 1; i <= 14; i++) // first page
			{
				String P1 = d.findElement(By.xpath("//HTML/body/div[2]/div/ul/li[" + i + "]")).getText();// A00-B99

				String ParentCode = P1.substring(0, 7);

				d.findElement(By.cssSelector("body > div.container.vp > div > ul > li:nth-child(" + i + ") > a"))
						.click();

				List<WebElement> sublinks = d.findElements(By.cssSelector("ul.i51 > li")); // A00-A09
				for (j = 1; j <= sublinks.size(); j++) // second page
				{
					String S1 = d
							.findElement(
									By.cssSelector("body > div.container.vp > div > ul > li:nth-child(" + j + ") > a"))
							.getText();
					String subCode = S1.substring(0, 7);
					System.out.println(subCode);
					// records.add("\""+subCode+ "\""+",");
					d.findElement(By.cssSelector("body > div.container.vp > div > ul > li:nth-child(" + j + ") > a"))
							.click();

					List<WebElement> sub2links = d
							.findElements(By.cssSelector("body > div.container.vp > div > ul > li")); // A00
					for (k = 1; k <= sub2links.size(); k++) // third page
					{

						String code = d
								.findElement(
										By.cssSelector("body > div.container.vp > div > ul > li:nth-child(" + k + ")"))
								.getText();
						String first = code.substring(0, 3);
						String main1 = code.substring(4);

						// d.findElement(By.cssSelector("body > div.container.vp > div > ul >
						// li:nth-child("+k+")")).click();

						System.out.println("first " + first);
						System.out.println("second " + main1);

// d.findElement(By.cssSelector("body > div.container.vp > div > ul > li:nth-child("+k+") > a")).click();

						records.add("\"" + subCode + "\"" + "," + "\"" + first + "\"" + "," + "\"" + main1 + "\"" + ","
								+ "\r\n");

						// d.findElement(By.cssSelector("body > div.container.vp > div > ul >
						// li:nth-child("+k+")> a")).click();
						// Thread.sleep(1000);

						/*
						 * if (!d.findElements(By.cssSelector("body > div.container.vp > div > span")).
						 * isEmpty())
						 * 
						 * { List <WebElement> info =
						 * d.findElements(By.xpath("/html/body/div[2]/div/ul[1]/li")); for
						 * (l=1;l<=info.size(); l++) { String text =
						 * d.findElement(By.xpath("/html/body/div[2]/div/ul[1]/li["+l+"]")).getText();
						 * System.out.println(text); records.add("\""+text+"\""+","); }
						 * 
						 * } else { System.out.println("  "); records.add("\""+"  "+"\""); }
						 */

						/*
						 * try { d.findElement(By.xpath("/html/body/div[2]/div/span"));
						 * Thread.sleep(3000); List <WebElement> info = d.findElements(By.
						 * cssSelector("body > div.container.vp > div > ul:nth-child(4) > li")); for
						 * (l=1;l<=info.size();l++) { String text = d.findElement(By.
						 * cssSelector("body > div.container.vp > div > ul:nth-child(4) > li:nth-child("
						 * +l+")")).getText(); records.add("\""+text+"\""+"\r\n"); }
						 * 
						 * d.findElement(By.
						 * cssSelector("body > div.container.vp > div > ol > li:nth-child(3) > a > span"
						 * )).click();
						 * 
						 * } catch(NoSuchElementException exception) { records.add(" ");
						 * d.findElement(By.
						 * cssSelector("body > div.container.vp > div > ol > li:nth-child(3) > a > span"
						 * )).click(); }
						 */
						// d.findElement(By.cssSelector("body > div.container.vp > div > ol >
						// li:nth-child(3) > a > span")).click();
					} // k end
					d.findElement(By.cssSelector(
							"body > div.container.vp > div > table > tbody > tr:nth-child(1) > td:nth-child(2) > a"))
							.click();

				} // j end

				// d.findElement(By.cssSelector("body > div.container.vp > div > table > tbody >
				// tr:nth-child(1) > td:nth-child(2) > a")).click();
				d.findElement(By.xpath("/html/body/div[2]/div/table/tbody/tr[1]/td[2]/a")).click();

			} // i end

		}

		catch (NoSuchWindowException e)

		{
			System.out.println(e);
		}

		catch (NoSuchElementException e) {
			System.out.println(e);
		}

		finally {

			File file = new File("C:\\Users\\manishas\\Desktop\\ICDDiseaseClinicalInfo2.txt");

			if (!file.exists()) {
				file.createNewFile();
			}

			FileWriter fw = new FileWriter(file.getAbsoluteFile());
			BufferedWriter bw = new BufferedWriter(fw);
			bw.write(Header + "\r\n");
			for (m = 0; m <= records.size() - 1; m++) {
				bw.write(records.get(m) + "");

			}
			bw.close();

		}
	}
}
