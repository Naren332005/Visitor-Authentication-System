public class Visitor {
    private String visitorName;
    private String studentName;
    private String phone;
    private String purpose;

    public Visitor() {}

    public Visitor(String visitorName, String studentName, String phone, String purpose) {
        this.visitorName = visitorName;
        this.studentName = studentName;
        this.phone = phone;
        this.purpose = purpose;
    }

    public String getVisitorName() { return visitorName; }
    public String getStudentName() { return studentName; }
    public String getPhone() { return phone; }
    public String getPurpose() { return purpose; }

    @Override
    public String toString() {
        return "Visitor: " + visitorName +
               ", Student: " + studentName +
               ", Phone: " + phone +
               ", Purpose: " + purpose;
    }
}
