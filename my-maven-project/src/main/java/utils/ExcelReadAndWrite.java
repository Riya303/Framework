package utils;

import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReadAndWrite {
     
    public static List<Map<String, String>> ReadDataFromExcel(String filepath, String sheetName) {
        List<Map<String, String>> dataList = new ArrayList<>();
        try{
            FileInputStream fis = new FileInputStream(new File(filepath));
            Workbook workbook = new XSSFWorkbook(fis);
            Sheet sheet = workbook.getSheet(sheetName);
            Row headerRow = sheet.getRow(0);
            int rowCount = sheet.getLastRowNum();
            int cellCount = headerRow.getLastCellNum();
            for(int i=1;i<=rowCount;i++){
                Map<String, String> rowData = new HashMap<>();
                Row row = sheet.getRow(i);
                if (row == null) continue; 
                for(int j=0;j<cellCount;j++){
                    String key = headerRow.getCell(j).getStringCellValue();
                    String value = "";
                    if (row.getCell(j) != null) {
                        value = row.getCell(j).toString();  // Auto handles string/numeric
                    }
                    rowData.put(key, value);
                }
                dataList.add(rowData);
                
            }
            workbook.close();
            fis.close();
                    
        }catch (Exception e) {
                    e.printStackTrace(); 
                }
    
      return dataList;

    }
}