package HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Service;

import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Entity.Payroll;
import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Entity.User;
import com.itextpdf.io.source.ByteArrayOutputStream;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.UnitValue;
import org.springframework.stereotype.Service;

@Service
public class PaySlipService {

    public ByteArrayOutputStream generatePayslip(Payroll payroll) throws Exception {
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        try (PdfWriter writer = new PdfWriter(out);
             PdfDocument pdfDoc = new PdfDocument(writer);
             Document document = new Document(pdfDoc)) {

            User employee = payroll.getEmployee();

            document.add(new Paragraph("Payslip")
                    .setFontSize(18)
                    .setBold());

            document.add(new Paragraph(
                    "Pay Period: " + payroll.getMonth() + "/" + payroll.getYear()));

            document.add(new Paragraph(" "));

            Table empTable = new Table(UnitValue.createPercentArray(new float[]{1, 1}))
                    .useAllAvailableWidth();
            empTable.addCell("Employee Name");
            empTable.addCell(employee.getName());
            empTable.addCell("Employee ID");
            empTable.addCell(String.valueOf(employee.getId()));
            empTable.addCell("Department");
            empTable.addCell(employee.getDepartment());
            empTable.addCell("Designation");
            empTable.addCell(employee.getDesignation());
            document.add(empTable);

            document.add(new Paragraph(" "));

            Table payTable = new Table(UnitValue.createPercentArray(new float[]{1, 1}))
                    .useAllAvailableWidth();
            payTable.addCell("Basic Salary");
            payTable.addCell(String.valueOf(payroll.getBasicSalary()));
            payTable.addCell("Allowances");
            payTable.addCell(String.valueOf(payroll.getAllowances()));
            payTable.addCell("Deductions");
            payTable.addCell(String.valueOf(payroll.getDeductions()));
            payTable.addCell("Net Pay");
            payTable.addCell(String.valueOf(payroll.getNetSalary()));
            document.add(payTable);

            document.add(new Paragraph(" "));

            document.add(new Paragraph("Payment Date: " + payroll.getPaymentDate()));
        }

        return out;
    }}