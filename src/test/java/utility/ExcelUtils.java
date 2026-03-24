package utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.util.NumberToTextConverter;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {

	private static Workbook workbook;
	private static Sheet sheet;

	public static void loadExcel(String filePath, String sheetName) throws IOException {

	    FileInputStream file = new FileInputStream(filePath);
	    workbook = new XSSFWorkbook(file);

	    sheet = null;

	    // 🔍 Match sheet name safely (ignores spaces & case)
	    for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
	        String actualSheetName = workbook.getSheetName(i).trim();

	        if (actualSheetName.equalsIgnoreCase(sheetName.trim())) {
	            sheet = workbook.getSheetAt(i);
	            break;
	        }
	    }

	    // ❌ If still null → clear error
	    if (sheet == null) {
	        throw new RuntimeException("Sheet NOT FOUND: '" + sheetName + "'");
	    }
	}

	public static int getRowCount() {
	    if (sheet == null) {
	        throw new RuntimeException("Sheet is not initialized. Did you call loadExcel()?");
	    }
	    return sheet.getPhysicalNumberOfRows();
	}

	public static void closeExcel() throws IOException {
		workbook.close();
	}
	public static String getCellData(int row, int col) {
	    Cell cell = sheet.getRow(row).getCell(col);

	    if (cell == null) return "";

	    if (cell.getCellType() == CellType.STRING) {
	        return cell.getStringCellValue().trim();
	    } else if (cell.getCellType() == CellType.NUMERIC) {
	        return NumberToTextConverter.toText(cell.getNumericCellValue()).trim();
	    }

	    return "";
	}

}
