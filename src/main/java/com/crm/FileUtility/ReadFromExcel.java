package com.crm.FileUtility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadFromExcel {

    //MULTIPLE DATA (Entire Sheet)
    public static String[][] readExcelData(String sheetName)
            throws EncryptedDocumentException, IOException {

        FileInputStream fis = new FileInputStream("C:\\Users\\SAMARTH\\OneDrive\\Desktop\\RUTUJA\\MultipleData.xlsx");

        Workbook wb = WorkbookFactory.create(fis);
        Sheet sh = wb.getSheet(sheetName);

        int rows = sh.getPhysicalNumberOfRows();
        int cols = sh.getRow(0).getPhysicalNumberOfCells();

        String[][] data = new String[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                data[i][j] = sh.getRow(i).getCell(j).toString();
            }
        }
        
        return data;
    }

    //SINGLE DATA (Specific Cell)
    public static String single(String sheetName, int row, int cell)
            throws EncryptedDocumentException, IOException {

        FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\CreateAdmin.xlsx");

        Workbook wb = WorkbookFactory.create(fis);
        Sheet sh = wb.getSheet(sheetName);

        return sh.getRow(row).getCell(cell).toString();

        
    }
}
