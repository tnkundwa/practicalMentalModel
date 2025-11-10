package practicalMentalModel;
public class Student {
    private String name;
    private double[][] grades;
    static int count;

    Student(String name, double[][] grades) {
        this.name = name;
        this.grades = grades;
        count++;
    }

    public double averageGrade(double[][] avg) {
        int num = 0;
        double sum = 0;
        for (int i = 0; i < avg.length; i++) {
            for (int j = 0; j < grades[i].length; j++) {
                sum += avg[i][j];
                num++;
            }
        }
        double average = sum / num;
        return average;
    }

    public String studentName() {
        return name.toUpperCase();
    }

    public void displayGrades() {
        for (int i = 0; i < grades.length; i++) {
            for (int j = 0; j < grades[i].length; j++) {
                System.out.println(grades[i][j]);
            }
        }
    }

    public String showPassOrFail() {
        double av = averageGrade(grades);
        if (av >= 50) {
            return "PASS";
        }
        return "FAIL";
    }

    public static void main(String args[]) {
        double[][] grades = { { 2.6, 5.3, 5.7 }, { 7.5, 2.9, 8.7 } };
        Student student = new Student("Toussaint", grades);
        double studentaverage = student.averageGrade(grades);
        System.out.println(studentaverage);

        System.out.println(student.studentName());
        student.displayGrades();

        System.out.println(student.showPassOrFail());
    }

}