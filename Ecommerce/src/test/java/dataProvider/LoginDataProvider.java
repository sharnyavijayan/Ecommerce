package dataProvider;

import org.testng.annotations.DataProvider;

import pages.ExcelUtil;



public class LoginDataProvider {

	@DataProvider(name = "loginData")
    public Object[][] getLoginData() {

        String path = System.getProperty("excelFilePath","C:\\Users\\sharn\\eclipse-workspace\\Ecommerce\\src\\test\\resources\\TestData\\LogInputs.xlsx");
             
        return ExcelUtil.getData(path, "login");
    }
}

