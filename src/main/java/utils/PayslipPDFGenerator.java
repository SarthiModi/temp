package utils;

import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;

import model.Employee;
import service.PayrollService;
public class PayslipPDFGenerator {

    public static void generate(Employee e) {
        try {
            String fileName = "Payslip_" + e.getId() + ".pdf";

            PdfWriter writer = new PdfWriter(fileName);
            PdfDocument pdf = new PdfDocument(writer);
            Document document = new Document(pdf);

            PayrollService ps = new PayrollService();
            double netSalary = ps.calculateSalary(e);

            document.add(new Paragraph("========= PAYSLIP ========="));
            document.add(new Paragraph("Employee ID: " + e.getId()));
            document.add(new Paragraph("Name: " + e.getName()));
            document.add(new Paragraph("Company Type: " + e.getCompanyType()));
            document.add(new Paragraph("Employee Type: " + e.getEmployeeType()));

            document.add(new Paragraph("----------------------------"));
            document.add(new Paragraph("Base Salary: " + e.getSalary()));
            document.add(new Paragraph("HRA: " + e.getHraPercent() + "%"));
            document.add(new Paragraph("DA: " + e.getDaPercent() + "%"));
            document.add(new Paragraph("TA: " + e.getTaPercent() + "%"));

            document.add(new Paragraph("----------------------------"));
            document.add(new Paragraph("Goals: " + e.getGoals()));
            document.add(new Paragraph("Leaves: " + e.getLeaves()));
            document.add(new Paragraph("Bonus: " + e.getBonus()));
            document.add(new Paragraph("Increment: " + e.getIncrementPercent() + "%"));

            document.add(new Paragraph("----------------------------"));
            document.add(new Paragraph("Net Salary: " + netSalary));

            document.add(new Paragraph("================================"));

            document.close();

            System.out.println("PDF Generated: " + fileName);

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}