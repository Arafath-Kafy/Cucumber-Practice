package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.util.HashMap;
import java.util.Map;

public class ExcelReader {

    private static final String FILE_PATH =
            "src/test/resources/testdata/TestData.xlsx";

    public static Map<String,String> getRowData(
            String sheetName,
            String testCaseId){

        Map<String,String> rowData = new HashMap<>();

        try {

            FileInputStream fis =
                    new FileInputStream(FILE_PATH);

            Workbook workbook =
                    new XSSFWorkbook(fis);

            Sheet sheet =
                    workbook.getSheet(sheetName);

            Row headerRow =
                    sheet.getRow(0);

            for(int i=1;i<=sheet.getLastRowNum();i++){

                Row row = sheet.getRow(i);

                String currentTCID =
                        row.getCell(0).getStringCellValue();

                if(currentTCID.equalsIgnoreCase(testCaseId)){

                    for(int j=0;
                        j<headerRow.getLastCellNum();
                        j++){

                        String columnName =
                                headerRow.getCell(j)
                                        .getStringCellValue();

                        String value =
                                row.getCell(j)
                                        .toString();

                        rowData.put(columnName,value);
                    }

                    break;
                }
            }

            workbook.close();

        } catch(Exception e){

            throw new RuntimeException(e);
        }

        return rowData;
    }
}