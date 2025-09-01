package utils;

import java.util.List;
import java.util.Map;
import org.testng.annotations.DataProvider;

public class DataProviderUtil {
    @DataProvider(name = "usernameAndPassword")
    public Object[][] getExcelData() {
        String filePath = "src/test/resources/TestData.xlsx";
        List<Map<String, String>> list = ExcelReadAndWrite.ReadDataFromExcel(filePath, "Sheet1");

        Object[][] data = new Object[list.size()][1];
        for (int i = 0; i < list.size(); i++) {
            data[i][0] = list.get(i); // each test gets one map
        }
        return data;
    }
}
