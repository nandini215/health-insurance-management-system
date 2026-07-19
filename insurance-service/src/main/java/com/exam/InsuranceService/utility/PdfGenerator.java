package com.exam.InsuranceService.utility;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.exam.InsuranceService.model.Patientcheckup;
import com.exam.InsuranceService.repository.Patientcheckrepo;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.pdf.draw.DottedLineSeparator;
import com.itextpdf.text.pdf.draw.LineSeparator;


//@Component("pdfGenerator")
@Service
public class PdfGenerator {
	
	@Value("${pdfDir}")
	private String pdfDir;
	
	@Value("${reportFileName}")
	private String reportFileName;
	
	@Value("${doctorname}")
	private String doctorname;
	@Value("${degree}")
	private String degree;
	@Value("${mobno}")
	private String mobno;
	@Value("${clinicname}")
	private String clinicname;
	@Value("${street}")
	private String street;
	@Value("${city}")
	private String city;
	@Value("${phoneno}")
	private String phoneno;
	@Value("${timings}")
	private String timings;
	
	@Value("${reportFileNameDateFormat}")
	private String reportFileNameDateFormat;
	
	@Value("${localDateFormat}")
	private String localDateFormat;
	
	@Value("${logoImgPath}")
	private String logoImgPath;
	
	@Value("${logoImgScale}")
	private Float[] logoImgScale;
	
	@Value("${currencySymbol:}")
	private String currencySymbol;
	
	@Value("${table_noOfColumns}")
	private int noOfColumns;
	
	@Value("${table.columnNames}")
	private List<String> columnNames;
	
	@Autowired
	Patientcheckrepo eRepo;

	String patientsid=null;
	Long recordid;
	
	private static Font COURIER = new Font(Font.FontFamily.COURIER, 20, Font.BOLD);
	private static Font COURIER_SMALL = new Font(Font.FontFamily.COURIER, 12, Font.BOLD);
	private static Font COURIER_SMALL_FOOTER = new Font(Font.FontFamily.COURIER, 10, Font.NORMAL);

	public void generatePdfReport(String pid,Long id) {

		patientsid=pid;
		recordid=id;
		System.out.println("------------"+pid);
		Document document = new Document();

		try {
			System.out.println("Working Directory = " + System.getProperty("user.dir"));

			PdfWriter.getInstance(document, new FileOutputStream(getPdfNameWithDate()));
			document.open();
			//addLogo(document);
			addDocTitle(document);
			//createTable(document,noOfColumns);
			addFooter(document);
			document.close();
			System.out.println("------------------Your PDF Report is ready!-------------------------");

		} catch (FileNotFoundException | DocumentException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	private void addDocTitle(Document document) throws DocumentException {
		Patientcheckup user=eRepo.findByPatientidAndId(patientsid, recordid);
		
		PdfPTable table1 = new PdfPTable(2);

		table1.setWidthPercentage(100);

		table1.addCell(getCell(doctorname, PdfPCell.ALIGN_LEFT));

		table1.addCell(getCell(clinicname, PdfPCell.ALIGN_RIGHT));

		document.add(table1);
		document.add(addSpace(2));
		PdfPTable table2 = new PdfPTable(2);

		table2.setWidthPercentage(100);

		table2.addCell(getCell(degree, PdfPCell.ALIGN_LEFT));

		table2.addCell(getCell(street, PdfPCell.ALIGN_RIGHT));

		document.add(table2);
		document.add(addSpace(2));
		PdfPTable table3 = new PdfPTable(2);

		table3.setWidthPercentage(100);

		table3.addCell(getCell(mobno, PdfPCell.ALIGN_LEFT));

		table3.addCell(getCell(city, PdfPCell.ALIGN_RIGHT));

		document.add(table3);
		document.add(addSpace(2));
		PdfPTable table4 = new PdfPTable(2);

		table4.setWidthPercentage(100);

		table4.addCell(getCell("", PdfPCell.ALIGN_LEFT));

		table4.addCell(getCell(phoneno, PdfPCell.ALIGN_RIGHT));

		document.add(table4);
		document.add(addSpace(2));
		PdfPTable table5 = new PdfPTable(2);

		table5.setWidthPercentage(100);

		table5.addCell(getCell("", PdfPCell.ALIGN_LEFT));

		//table.addCell(getCell("Text in the middle", PdfPCell.ALIGN_CENTER));

		table5.addCell(getCell(timings, PdfPCell.ALIGN_RIGHT));

		document.add(table5);
		//Paragraph p1 = new Paragraph();
		//p1.add(new Chunk(new DottedLineSeparator()));
		//document.add(p1);
		LineSeparator ls = new LineSeparator();
		document.add(new Chunk(ls));
	
		//------------------------------------------
		
		PdfPTable table6 = new PdfPTable(2);

		table6.setWidthPercentage(100);

		table6.addCell(getCell("Patient Name:"+user.getPatientname(), PdfPCell.ALIGN_LEFT));

		//table.addCell(getCell("Text in the middle", PdfPCell.ALIGN_CENTER));

		table6.addCell(getCell("Patient id:"+user.getPatientid(), PdfPCell.ALIGN_RIGHT));

		document.add(table6);
		document.add(addSpace(2));
		
		PdfPTable table7 = new PdfPTable(2);

		table7.setWidthPercentage(100);

		table7.addCell(getCell("Patient Age:"+user.getAge(),PdfPCell.ALIGN_LEFT));

		//table.addCell(getCell("Text in the middle", PdfPCell.ALIGN_CENTER));

		table7.addCell(getCell("Gender:"+user.getSex(), PdfPCell.ALIGN_RIGHT));

		document.add(table7);
		Paragraph p2 = new Paragraph();
		leaveEmptyLine(p2, 1);
		/*p2.setAlignment(Element.ALIGN_MIDDLE);
		p2.add(new Paragraph("Patient Name:"+patientname));
		leaveEmptyLine(p2, 1);
		p2.add(new Paragraph("Patient id:"+patientname));
		leaveEmptyLine(p2, 1);
		p2.add(new Paragraph(("Patient Age:"+patientname));
		leaveEmptyLine(p2, 1);
		p2.add(new Paragraph("Gender:"+patientname));
		leaveEmptyLine(p2, 1);*/
		
		
		p2.add(new Paragraph("Diagnosis and History of Patient:",COURIER_SMALL));
		//Paragraph p3 = new Paragraph();
		p2.add(new Chunk(new DottedLineSeparator()));
		//document.add(p2);
		
		
		p2.add(new Paragraph("Chest Pain: "+user.getCp(),COURIER_SMALL_FOOTER));
		leaveEmptyLine(p2, 1);
		p2.add(new Paragraph("Rest Blood Pressure: "+user.getTrestbps(),COURIER_SMALL_FOOTER));
		leaveEmptyLine(p2, 1);
		p2.add(new Paragraph("Cholestrol: "+user.getChol(),COURIER_SMALL_FOOTER));
		leaveEmptyLine(p2, 1);
		p2.add(new Paragraph("Fasting Sugar: "+user.getFbs(),COURIER_SMALL_FOOTER));
		leaveEmptyLine(p2, 1);
		p2.add(new Paragraph("Resting ECG: "+user.getRestecg(),COURIER_SMALL_FOOTER));
		leaveEmptyLine(p2, 1);
		p2.add(new Paragraph("Heartrate: "+user.getThalach(),COURIER_SMALL_FOOTER));
		leaveEmptyLine(p2, 1);
		p2.add(new Paragraph("Exercise Induced Angina: "+user.getExang(),COURIER_SMALL_FOOTER));
		leaveEmptyLine(p2, 1);
		p2.add(new Paragraph("Old Peak: "+user.getOldpeak(),COURIER_SMALL_FOOTER));
		leaveEmptyLine(p2, 1);
		p2.add(new Paragraph("Slope: "+user.getSlope(),COURIER_SMALL_FOOTER));
		leaveEmptyLine(p2, 1);
		p2.add(new Paragraph("Major Vessel Nos: "+user.getCa(),COURIER_SMALL_FOOTER));		
		leaveEmptyLine(p2, 1);
		p2.add(new Paragraph("thalassemia: "+user.getThal(),COURIER_SMALL_FOOTER));
		
		leaveEmptyLine(p2, 1);
		leaveEmptyLine(p2, 1);
		
		document.add(p2);
	}
	
	private static Paragraph addSpace(int size  )
    {

        Font LineBreak = FontFactory.getFont("Arial", size);      
        Paragraph paragraph = new Paragraph("\n\n", LineBreak);
        return paragraph;

    }
	public PdfPCell getCell(String text, int alignment) {
	    PdfPCell cell = new PdfPCell(new Phrase(text));
	    cell.setPadding(0);
	    cell.setHorizontalAlignment(alignment);
	    cell.setBorder(PdfPCell.NO_BORDER);
	    return cell;
	}
	
/*	private void createTable(Document document, int noOfColumns) throws DocumentException {
		Paragraph paragraph = new Paragraph();
		leaveEmptyLine(paragraph, 3);
		document.add(paragraph);

		PdfPTable table = new PdfPTable(noOfColumns);
		
		for(int i=0; i<noOfColumns; i++) {
			PdfPCell cell = new PdfPCell(new Phrase(columnNames.get(i)));
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setBackgroundColor(BaseColor.CYAN);
			table.addCell(cell);
		}

		table.setHeaderRows(1);
		getDbData(table);
		document.add(table);
	}
	
	private void getDbData(PdfPTable table) {
		
		List<User> list = eRepo.getAllUserData();
		for (User user : list) {
			
			table.setWidthPercentage(100);
			table.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
			table.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
			
			table.addCell(user.getCity());
			table.addCell(user.getUsername());
			table.addCell(user.getState());
			table.addCell(user.getEmail());
			
			System.out.println(user.getUsername());
		}
		
	}*/
	
	private void addFooter(Document document) throws DocumentException {
		String localDateString = LocalDateTime.now().format(DateTimeFormatter.ofPattern(localDateFormat));
		Paragraph p2 = new Paragraph("GET WELL SOON", COURIER_SMALL);
		leaveEmptyLine(p2, 1);
		p2.setAlignment(Element.ALIGN_CENTER);

		p2.add(new Paragraph("Report generated on " + localDateString, COURIER_SMALL_FOOTER));
		document.add(p2);
		LineSeparator ls = new LineSeparator();
		document.add(new Chunk(ls));
		
	}

	private static void leaveEmptyLine(Paragraph paragraph, int number) {
		for (int i = 0; i < number; i++) {
			paragraph.add(new Paragraph(" "));
		}
	}
	
	private String getPdfNameWithDate() {
		String localDateString = LocalDateTime.now().format(DateTimeFormatter.ofPattern(reportFileNameDateFormat));
		return pdfDir+reportFileName+"-"+localDateString+".pdf";
	}
	
}
