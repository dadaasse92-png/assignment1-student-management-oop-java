public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Ansar", "2604", "Big Data Analytics");
        Student s2 = new Student("Sanzhar", "2621", "Software Engineering");
        Student s3 = new Student("Ayaulym", "2605", "Big Data Analytics");
        Student s4 = new Student("Beybit", "2608", "Cybersecurity");
        Student s5 = new Student("Zhibek", "2604", "Media Technology");

        s1.updateGPA(3.0);
        s1.addCredits(20);

        s2.updateGPA(2.5);
        s2.addCredits(20);

        s3.updateGPA(3.5);
        s3.addCredits(20);

        s4.updateGPA(2.9);
        s4.addCredits(20);

        s5.updateGPA(3.6);
        s5.addCredits(20);

        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);
        System.out.println(s5);

        Course course = new Course("OOP", "Aidana Aidynkyzy", 4);
        course.addStudent(s1, 0);
        course.addStudent(s2, 1);
        course.addStudent(s3, 2);
        course.addStudent(s5, 3);
        course.addStudent(s4, 99);

        System.out.println("\n" + course);
        System.out.println("Average GPA: " + course.courseAverageGPA());
        System.out.println("Highest credit student: " + course.highestCreditStudent());

        Student[] allStudents = {s1, s2, s3, s4, s5};
        System.out.println("\nTop GPA student: " + getTopStudent(allStudents));
        System.out.println("Honors count: " + countHonors(allStudents));
        System.out.println("Total credits: " + totalCredits(allStudents));
    }

    public static Student getTopStudent(Student[] arr) {
        if (arr == null || arr.length == 0) {
            return null;
        }
        Student top = null;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                if (top == null || arr[i].getGpa() > top.getGpa()) {
                    top = arr[i];
                }
            }
        }
        return top;
    }

    public static int countHonors(Student[] arr) {
        if (arr == null) {
            return 0;
        }
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null && arr[i].isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        if (arr == null) {
            return 0;
        }
        int total = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                total += arr[i].getCredits();
            }
        }
        return total;
    }
}