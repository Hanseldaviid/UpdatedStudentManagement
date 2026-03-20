public class Student {

    private String fullName;
    private double grade;

    Student(String fullName, double grade){
        this.fullName = fullName;
        this.grade = grade;
    }
    public String getFullName() {
        return fullName;
    }
    public void setFullName(String newName){
        this.fullName = newName;
    }
    public double getGrade(){
        return grade;
    }
    public void setGrade(double newGrade){
        this.grade = newGrade;
    }
    public void showInfo(){
        System.out.println("Name: " + fullName + " | Grade: " + grade);
    }
}
