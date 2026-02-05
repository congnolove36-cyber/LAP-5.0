public class Student extends Person {
    String studentId;

    @Override
    public void displayInfo() {
        System.out.println("Tên: " + name);
        System.out.println("Tuổi: " + age);
        System.out.println("Mã sinh viên: " + studentId);
    }
}