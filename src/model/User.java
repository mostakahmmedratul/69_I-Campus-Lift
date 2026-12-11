package model;

/** A student profile. The student ID is the unique key of a user. */
public class User {
    private final String studentId;
    private String name;
    private String department;
    private String phone;
    private String email;
    private final String passwordHash;

    public User(String studentId, String name, String department, String phone, String email,
                String passwordHash) {
        this.studentId = nonNull(studentId);
        this.name = nonNull(name);
        this.department = nonNull(department);
        this.phone = nonNull(phone);
        this.email = nonNull(email);
        this.passwordHash = nonNull(passwordHash);
    }

    private static String nonNull(String value) {
        return value == null ? "" : value;
    }

    public String getStudentId() { return studentId; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    public String getPasswordHash() { return passwordHash; }

    public void setName(String name) { this.name = nonNull(name); }
    public void setDepartment(String department) { this.department = nonNull(department); }
    public void setPhone(String phone) { this.phone = nonNull(phone); }
    public void setEmail(String email) { this.email = nonNull(email); }

    /** Readable text such as "Rahim Uddin (2026001)". */
    @Override
    public String toString() {
        return name + " (" + studentId + ")";
    }
}
