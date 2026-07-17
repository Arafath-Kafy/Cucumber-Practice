package utils;

import java.util.Map;

public class ExcelManager {

    public static void loadTestData(String testCaseId){

        String sheetName =
                testCaseId.substring(
                        0,
                        testCaseId.lastIndexOf("_")
                );

        Map<String,String> data =
                ExcelReader.getRowData(
                        sheetName,
                        testCaseId
                );

        TestContext.setData(data);
    }

    public static String getData(String column){

        return TestContext.get(column);
    }
}