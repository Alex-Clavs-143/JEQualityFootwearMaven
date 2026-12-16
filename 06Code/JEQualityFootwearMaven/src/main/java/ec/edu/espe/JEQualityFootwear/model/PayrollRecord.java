package ec.edu.espe.JEQualityFootwear.model;

import java.util.Date;

public class PayrollRecord {
    private String payrollId;
    private int employeeCode;
    private String employeeName;
    private String role;
    private float baseSalary;
    private float commissionPaid;
    private float totalPaid;
    private int salesCount;
    private Date paymentDate;

    public PayrollRecord() {
        this.paymentDate = new Date();
    }

    public PayrollRecord(int employeeCode, String employeeName, String role, float baseSalary, float commissionPaid, float totalPaid, int salesCount) {
        this.payrollId = "PAY-" + employeeCode + "-" + System.currentTimeMillis();
        this.employeeCode = employeeCode;
        this.employeeName = employeeName;
        this.role = role;
        this.baseSalary = baseSalary;
        this.commissionPaid = commissionPaid;
        this.totalPaid = totalPaid;
        this.salesCount = salesCount;
        this.paymentDate = new Date();
    }

    public String getPayrollId() { return payrollId; }
    public int getEmployeeCode() { return employeeCode; }
    public String getEmployeeName() { return employeeName; }
    public String getRole() { return role; }
    public float getBaseSalary() { return baseSalary; }
    public float getCommissionPaid() { return commissionPaid; }
    public float getTotalPaid() { return totalPaid; }
    public int getSalesCount() { return salesCount; }
    public Date getPaymentDate() { return paymentDate; }
}