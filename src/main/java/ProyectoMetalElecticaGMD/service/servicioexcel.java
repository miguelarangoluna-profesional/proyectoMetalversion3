package ProyectoMetalElecticaGMD.service;

import ProyectoMetalElecticaGMD.domain.elemento;
import java.io.InputStream;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class servicioexcel {

    @Autowired
    private elementoservice eservice;

    public void procesarexcel(MultipartFile archivo) {
        try (InputStream is = archivo.getInputStream(); Workbook workbook = new XSSFWorkbook(is)) {
            Sheet sheet = workbook.getSheetAt(0);
            for (Row row : sheet) {
                if (row.getRowNum() == 0) {
                    continue;
                }
                elemento e = new elemento();
                e.setNumeropartelemento(row.getCell(0).getStringCellValue());
                e.setDescripcion(row.getCell(1).getStringCellValue());
                e.setUnidadmedida(row.getCell(2).getStringCellValue());
                e.setMaterial(row.getCell(3).getStringCellValue());
                e.setMedida(row.getCell(4).getStringCellValue());
                eservice.guardarelemento(e);
            }
        } catch (Exception e) {  
            e.printStackTrace();
        }
    }
}
