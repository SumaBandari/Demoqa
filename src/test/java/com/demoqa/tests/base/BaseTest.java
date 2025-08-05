package com.demoqa.tests.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class BaseTest {
    protected WebDriver driver;
    protected Properties config;
    protected Properties config2;

    @BeforeClass
    public void setup() throws Exception {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        config = new Properties();
        FileInputStream input = new FileInputStream("src/test/resources/config.properties");
        config.load(input);
    }

    @AfterClass
    public void teardown() {
        driver.quit();
    }
    
    public void takeScreenshot(String fileName) {   	
    	File src= ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
    	try {
    		FileUtils.copyFile(src, new File("screenshots/" + fileName + " .png"));
    	}catch (IOException e) {
    		e.printStackTrace();
    	}
    }
    
    public Object[][] getExcelData(String filePath, String sheetName) {
        Object[][] data = null;
        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            int rowCount = sheet.getPhysicalNumberOfRows();
            int colCount = sheet.getRow(0).getPhysicalNumberOfCells();

            data = new Object[rowCount - 1][colCount]; // skip header row

            for (int i = 1; i < rowCount; i++) {
                Row row = sheet.getRow(i);
                for (int j = 0; j < colCount; j++) {
                    Cell cell = row.getCell(j);
                    data[i - 1][j] = cell != null ? cell.getStringCellValue() : "";
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return data;
    }
}