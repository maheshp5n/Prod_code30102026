package com.pratikshat.exicom.utils;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.web.multipart.MultipartFile;

import com.pratikshat.exicom.model.request.PurchaseOrderRequest;

public class PurchaseOrderParser {
	public List<PurchaseOrderRequest> parseIn(MultipartFile file) throws Exception{
		List<PurchaseOrderRequest> lst=new ArrayList<PurchaseOrderRequest>();
		DataFormatter dataFormatter=new DataFormatter();
		if(file.isEmpty())
			throw new Exception("File not found");
		ByteArrayInputStream str=new ByteArrayInputStream(file.getBytes());
		
		Workbook wb =new XSSFWorkbook(str);
		Sheet sheet=wb.getSheetAt(0);
		Iterator<Row> rows=sheet.iterator();
		rows.next();//SKIPPING FIRST ROW
		while(rows.hasNext()) {
			
			Row row =rows.next();
			
			PurchaseOrderRequest req=new PurchaseOrderRequest();
			
			req.setCircle(dataFormatter.formatCellValue(row.getCell(0)).trim());
			
			req.setCustomerName(dataFormatter.formatCellValue(row.getCell(1)).trim());
			
			req.setPoNumber(dataFormatter.formatCellValue(row.getCell(2)).trim());
			try {
				req.setPoDate(row.getCell(3).getDateCellValue());
			}catch(Exception ex) {
				
			}
			
			req.setActivity(dataFormatter.formatCellValue(row.getCell(4)).trim());
			
			req.setItemDescription(dataFormatter.formatCellValue(row.getCell(5)).trim());
			
			req.setQuantity(Integer.parseInt(dataFormatter.formatCellValue(row.getCell(6)).trim()));
			
			req.setRatePerUnit(Float.parseFloat(dataFormatter.formatCellValue(row.getCell(7)).trim()));
			
			req.setTotal(Long.parseLong(dataFormatter.formatCellValue(row.getCell(8)).trim()));
			
			lst.add(req);
		}
		return lst;
	}
}
