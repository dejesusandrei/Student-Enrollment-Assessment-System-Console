import java.util.*;

public class Main {
    private static ArrayList<Student> students = new ArrayList<>();
    private static final String adminUsername = "Group1rootsystem";
    private static final String adminPassword = "group1system12345";
    private static Scanner scan = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("---------- LOGIN TO THE SYSTEM ----------");
        System.out.println("=========================================");
        int errorCount = 0;

        do {
            System.out.print("Enter username: ");
            String username = scan.nextLine();
            System.out.print("Enter password: ");
            String password = scan.nextLine();

            if(username.equals(adminUsername) && password.equals(adminPassword)){
                System.out.println();
                adminLogin(scan);
                break;
            } else {
                errorCount++;
                System.out.println("Invalid username or password. Please try again.");
            }
            System.out.println();

        } while (errorCount < 3);

        if(errorCount == 3){
            System.out.println("Access temporarily locked due to multiple failed attempts.");
            System.out.println("Exiting the system for your security.");
            System.exit(0);
        }
    }

    // TO FIND THE STUDENT
    static Student findStudent(String id) {
        for (Student s : students) {
            if (s.getId().equals(id)) {
                return s;
            }
        }
        return null;
    }

    private static void adminLogin(Scanner scan) {
        Student student1 = new Student();
        Subject subject = null;
        Enrollee enrollee = null;
        int choice, age;
        String id, fullName, gender, course, yearLevel, scholarshipType;
        String exitChoice = "";

        System.out.println("=========================================");
        System.out.println("STUDENT ENROLLMENT AND ASSESSMENT SYSTEM");
        System.out.println("=========================================");
        do {
            System.out.println("1. Add Student");
            System.out.println("2. Enroll Student in Subject");
            System.out.println("3. Assign Grades");
            System.out.println("4. Compute Final Grade");
            System.out.println("5. Display Student Report");
            System.out.println("6. Search Student by ID");
            System.out.println("7. Exit");
            System.out.print("Enter a choice: ");
            choice = scan.nextInt();
            scan.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("--- ADD STUDENT ---");
                    System.out.print("Enter Student ID: ");
                    id = scan.nextLine();
                    System.out.print("Enter Full Name: ");
                    fullName = scan.nextLine();
                    System.out.print("Enter Age: ");
                    age = scan.nextInt();
                    scan.nextLine();
                    System.out.print("Enter Gender: ");
                    gender = scan.nextLine();
                    System.out.print("Enter Course: ");
                    course = scan.nextLine();
                    System.out.print("Enter Year Level: ");
                    yearLevel = scan.nextLine();
                    System.out.print("Scholarship Type: ");
                    scholarshipType = scan.nextLine();

                    students.add(new Student(id, fullName, age, gender, course, yearLevel, scholarshipType));
                    System.out.println("Student added successfully!.");
                    break;

                case 2:
                    System.out.println("--- ENROLL STUDENT IN SUBJECT ---");
                    System.out.print("Enter Student ID: ");
                    String id2 = scan.nextLine();

                    // TO SEE IF THE STUDENT IS ENROLLED
                    if (findStudent(id2) == null) {
                        System.out.println("Student not found");
                        return;
                    }

                    System.out.print("Enter Subject Code: ");
                    String subjectCode = scan.nextLine();
                    System.out.print("Enter Subject Title: ");
                    String subjectTitle = scan.nextLine();
                    System.out.print("Enter Units: ");
                    int units = scan.nextInt();
                    scan.nextLine();

                    // kukunin or i-stored kay student1 ang nakuhang id2 para makapag proceed sa
                    // next validation
                    student1 = findStudent(id2);

                    if (student1 != null) {
                        subject = new Subject(subjectCode, subjectTitle, units);
                        enrollee = new Enrollee(student1, subject);
                        student1.addEnrollment(enrollee);
                        System.out.println("Student Enrolled successfully!.");
                    }
                    break;

                case 3:
                    System.out.println("--- ASSIGN GRADES ---");
                    System.out.print("Enter Student ID: ");
                    String id3 = scan.nextLine();
                    // TO SEE IF THE STUDENT IS ENROLLED
                    if (findStudent(id3) == null) {
                        System.out.println("Student not found");
                        return;
                    }

                    System.out.print("Enter Subject Code: ");
                    String subjectCode1 = scan.nextLine();

                    // TO SEE IF THE STUDENT IS ENROLLED IN THE SUBJECT
                    Enrollee find = enrollee.findEnrollment(subjectCode1);
                    if (find == null) {
                        System.out.println("Subject Code not found");
                        return;
                    }

                    System.out.print("Enter Prelim Grade: ");
                    double prelim = scan.nextDouble();
                    scan.nextLine();
                    System.out.print("Enter Midterm Grade: ");
                    double midterm = scan.nextDouble();
                    scan.nextLine();
                    System.out.print("Enter Final Grade: ");
                    double finalGrade = scan.nextDouble();
                    scan.nextLine();

                    // For loop para kunin ang student enrollments, which is naka ArrayList
                    // sa if condition is tinitingnan kung yung subject and subject code ba
                    // ay equals subjectCode1.
                    // after that mag se-save na sya sa setGradeRecords
                    for (Enrollee e : student1.getEnrollments()) {
                        if (e.getSubject().getSubjectCode().equals(subjectCode1)) {
                            e.setGradeRecord(new GradeRecord(prelim, midterm, finalGrade));
                            System.out.println("Grades Recorded successfully!.");
                        }
                    }
                    break;
                case 4:
                    System.out.println("--- COMPUTING FINAL GRADES ---");
                    enrollee.computeAverage();
                    break;
                case 5:
                    ReportGenerator reportGenerator = new ReportGenerator();
                    reportGenerator.generateReport(student1);
                    enrollee.displayEnrollmentDetails();
                    break;
                case 6:
                    System.out.println("--- SEARCH STUDENT BY ID ---");
                    System.out.print("Enter Student ID: ");
                    String searchID = scan.nextLine();
                    System.out.println();

                    // SEARCH ID LOOP
                    // tinitingnan yung ArrayList student na kug meron bang student
                    // na enrolled sa school. sa if condition ay kinukuha ang id ng student
                    // at icocomapre sa searchId. kung tama naman lalabas  na info ng student
                    for (Student s : students) {
                        if (s.getId().equals(searchID)) {
                            System.out.println("Student found!");
                            System.out.println("Name        : " + s.getFullName());
                            System.out.println("Course      : " + s.getCourse());
                            System.out.println("Year Level  : " + s.getYearLevel());
                        } else
                            System.out.println("Student not found!.");
                    }
                    break;
                case 7:
                    System.out.println("--- EXITING THE SYSTEM ---");
                    System.out.print("Are you sure do you want to exit?  ( Yes / No ): ");
                    exitChoice = scan.nextLine();

                    if (exitChoice.equalsIgnoreCase("yes")) {
                        System.out.println("--- Thank you for using our system! ---");
                        System.exit(0);
                    }
                    break;

                default:
                    System.out.println("Invalid input. Choose between ( 1 - 7 ).");
                    break;
            }
            System.out.println();
            System.out.println("=========================================");
        } while (exitChoice != "No" || exitChoice != "no");
        scan.close();
    }
}

// INTERFACE
interface ReportPrintable {
    void generateReport(Student student);
}

// REPORT GENERATOR
class ReportGenerator implements ReportPrintable {
    @Override
    public void generateReport(Student student) {
        student.displayInfo();
    }
}

// PERSON CLASS
abstract class Person {
    private String id, fullName, gender;
    private int age;

    Person() {
        this.id = null;
        this.fullName = null;
        this.age = 0;
        this.gender = null;
    }

    Person(String id, String fullName, int age, String gender) {
        this.id = id;
        this.fullName = fullName;
        this.age = age;
        this.gender = gender;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    abstract void displayInfo();
}

// STUDENT CLASS
class Student extends Person {
    private String course, yearLevel, scholarshipType;
    private ArrayList<Enrollee> enrollments = new ArrayList<>();

    Student() {
        super();
        this.course = null;
        this.yearLevel = null;
        this.scholarshipType = null;
    }

    // STUDENT CONSTRUCTOR
    Student(String id, String fullName, int age, String gender, String course, String yearLevel,
            String scholarshipType) {
        super(id, fullName, age, gender);
        this.course = course;
        this.yearLevel = yearLevel;
        this.scholarshipType = scholarshipType;
    }

    // SETTERS FOR STUDENT
    public void setCourse(String course) {
        this.course = course;
    }

    public void setYearLevel(String yearLevel) {
        this.yearLevel = yearLevel;
    }

    public void setScholarshipType(String scholarshipType) {
        this.scholarshipType = scholarshipType;
    }

    // GETTERS FOR STUDENT
    public String getCourse() {
        return course;
    }

    public String getYearLevel() {
        return yearLevel;
    }

    public String getScholarshipType() {
        return scholarshipType;
    }

    public ArrayList<Enrollee> getEnrollments() {
        return enrollments;
    }

    // ADD ENROLLMENTS
    public void addEnrollment(Enrollee enrollee) {
        enrollments.add(enrollee);
    }

    @Override
    public void displayInfo() {
        System.out.println("========== STUDENT REPORT ==========");
        System.out.println("Student ID       : " + getId());
        System.out.println("Name             : " + getFullName());
        System.out.println("Course           : " + getCourse());
        System.out.println("Year Level       : " + getYearLevel());
        System.out.println("Scholarship Type : " + getScholarshipType());
        System.out.println("Discount Rate    : " + getScholarshipDiscount() + "%\n");
    }

    // SCHOLARSHIP_DISCOUNT
    // Ginawa kona kasi may bonus daw sabi ni sir
    public String getScholarshipDiscount() {
        if (getScholarshipType().equalsIgnoreCase("None"))
            return "0";
        else
            return "50";
    }
}

// ENROLLEE CLASS
class Enrollee {
    private Student student;
    private Subject subject;
    private GradeRecord gradeRecord;

    // CONSTRUCTOR)
    Enrollee(Student student, Subject subject) {
        this.student = student;
        this.subject = subject;
        this.gradeRecord = new GradeRecord();
    }

    // SETTERS
    public void setStudent(Student student) {
        this.student = student;
    }

    public void setSubject(Subject subject) {
        this.subject = subject;
    }

    public void setGradeCompute() {
        gradeRecord.computeFinalGrade();
    }

    public void setGradeRecord(GradeRecord gradeRecord) {
        this.gradeRecord = gradeRecord;
    }

    public void displayStudentInfo() {
        student.displayInfo();
    }

    public Subject getSubject() {
        return subject;
    }

    // FIND THE SUBJECT CODE
    // Same explanation lang to sa case 2 ng switch
    public Enrollee findEnrollment(String subjectCode) {
        for (Enrollee enrollee : student.getEnrollments()) {
            if (enrollee.getSubject().getSubjectCode().equals(subjectCode)) {
                return enrollee;
            }
        }
        return null;
    }

    public void displayEnrollmentDetails() {

        // as usual same explanation lang din  sa  case 2, but need idisplay 
        // yung Enrollment Details
        for (Enrollee enrollee : student.getEnrollments()) {
            System.out.println("Subject Code     : " + enrollee.subject.getSubjectCode());
            System.out.println("Subject Title    : " + enrollee.subject.getSubjectTitle());
            System.out.println("Units            : " + enrollee.subject.getUnits());
            System.out.printf("Prelim            : %.2f\n", enrollee.gradeRecord.getPrelim());
            System.out.printf("Midterm           : %.2f\n", enrollee.gradeRecord.getMidterm());
            System.out.printf("Final Exam        : %.2f\n", enrollee.gradeRecord.getFinalExam());
            System.out.printf("Final Grade       : %.2f\n", enrollee.gradeRecord.computeFinalGrade());
            System.out.println("Remarks          : " + enrollee.gradeRecord.getRemarks());
            System.out.println();
        }
    }

    // AVERAGE COMPUTATION
    public void computeAverage() {
        double deansList = 0;
        int countSubject = 0;

        // Bawat loop pinag pa-plus nya yung bawat final grades sa mga subjects
        // and nag lagaya ako ng countSubject para hindi fix na 2 subs lang,
        // para makapag lagay tayo ng kahit ilang subjects
        for (Enrollee e : student.getEnrollments()) {
            countSubject++;
            deansList += e.gradeRecord.getFinalGrade();
        }

        // Ex: 290 / 3 subs = 96.67 Average Grade
        deansList /= countSubject;

        if (deansList >= 87) {
            System.out.printf("Overall Average : %.2f\n", deansList);
            System.out.println("Dean's List     :" + "QUALIFIED");
        } else {
            System.out.printf("Overall Average: %.2f\n", deansList);
            System.out.println("Dean's List     : " + "NOT QUALIFIED");
        }
    }
}

// SUBJECT CLASS
class Subject {
    private String subjectCode, subjectTitle;
    private int units;

    Subject() {
        this.subjectCode = null;
        this.subjectTitle = null;
        this.units = 0;
    }

    // CONSTRUCTOR SUBJECT
    Subject(String subjectCode, String subjectTitle, int units) {
        this.subjectCode = subjectCode;
        this.subjectTitle = subjectTitle;
        this.units = units;
    }

    // SETTERS
    public void setSubjectCode(String subjectCode) {
        this.subjectCode = subjectCode;
    }

    public void setSubjectTitle(String subjectTitle) {
        this.subjectTitle = subjectTitle;
    }

    public void setUnits(int units) {
        this.units = units;
    }

    // GETTERS
    public String getSubjectCode() {
        return subjectCode;
    }

    public String getSubjectTitle() {
        return subjectTitle;
    }

    public int getUnits() {
        return units;
    }

    public void displaySubject() {
        System.out.println("Subject  Code    : " + getSubjectCode());
        System.out.println("Subject  Title   : " + getSubjectTitle());
        System.out.println("Units            : " + getUnits());
    }
}

// GRADE_RECORD CLASS
class GradeRecord {
    private double prelim, midterm, finalExam, finalGrade;

    GradeRecord() {
        this.prelim = 0;
        this.midterm = 0;
        this.finalExam = 0;
        this.finalGrade = 0;
    }

    // CONSTRUCTOR GRADE_RECORD
    GradeRecord(double prelim, double midterm, double finalExam) {
        this.prelim = prelim;
        this.midterm = midterm;
        this.finalExam = finalExam;
    }

    // SETTERS
    public void setPrelim(double prelim) {
        this.prelim = prelim;
    }

    public void setMidterm(double midterm) {
        this.midterm = midterm;
    }

    public void setFinalExam(double finalExam) {
        this.finalExam = finalExam;
    }

    // GETTERS
    public double getPrelim() {
        return prelim;
    }

    public double getMidterm() {
        return midterm;
    }

    public double getFinalExam() {
        return finalExam;
    }

    public double getFinalGrade() {
        return finalGrade;
    }

    // COMPUTE FINAL GRADE
    public double computeFinalGrade() {
        finalGrade = (prelim + midterm + finalExam) / 3;
        return finalGrade;
    }

    // REMARKS
    public String getRemarks() {
        if (finalGrade > 75)
            return "PASSED";
        else
            return "FAILED";
    }
}