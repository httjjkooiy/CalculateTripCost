package utilities;

import factory.BaseClass;
import java.io.IOException;

public class DataProvider {

    // 1. Centralized Path Helper
    public static String getExcelPath() throws IOException {
        return System.getProperty("user.dir") + "/src/test/java/resources/" +
                BaseClass.getProperties().getProperty("testDataPath");
    }

    // 2. Updated Save Method: Now accepts rowNum so it saves next to the correct city
    public void saveHotelResult(String hotelName, int rowNum) throws IOException {
        String path = getExcelPath();

        // Column 4 is usually where we store results/output
        // rowNum is passed from the Step Definition
        ExcelUtils.setCellData(path, "Sheet1", rowNum, 4, hotelName);

        BaseClass.getLogger().info("Saved hotel name '" + hotelName + "' to Excel row " + rowNum);
    }
}