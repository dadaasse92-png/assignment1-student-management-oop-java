public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int size) {
        this.courseName = courseName;
        this.instructor = instructor;
        if (size > 0) {
            this.students = new Student[size];
        } else {
            System.out.println("Course size must be positive. Set to 1.");
            this.students = new Student[1];
        }
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        if (courseName != null && !courseName.isEmpty()) {
            this.courseName = courseName;
        }
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        if (instructor != null && !instructor.isEmpty()) {
            this.instructor = instructor;
        }
    }

    public Student[] getStudents() {
        return students;
    }

    public void addStudent(Student s, int index) {
        if (s == null) {
            System.out.println("Cannot add null student");
            return;
        }
        if (index < 0 || index >= students.length) {
            System.out.println("Invalid index: " + index);
            return;
        }
        students[index] = s;
    }

    public double courseAverageGPA() {
        double sum = 0.0;
        int count = 0;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                sum += students[i].getGpa();
                count++;
            }
        }
        if (count == 0) {
            return 0.0;
        }
        return sum / count;
    }

    public Student highestCreditStudent() {
        Student best = null;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                if (best == null || students[i].getCredits() > best.getCredits()) {
                    best = students[i];
                }
            }
        }
        return best;
    }

    @Override
    public String toString() {
        int count = 0;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                count++;
            }
        }
        return "Course{courseName='" + courseName + "', instructor='" + instructor +
                "', students=" + count + "/" + students.length +
                ", avgGPA=" + String.format("%.2f", courseAverageGPA()) + "}";
    }
}