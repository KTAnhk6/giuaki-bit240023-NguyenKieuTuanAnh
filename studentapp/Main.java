
package studentapp;
public class Main {
    public static void main(String[] args) {
        StudentManager<Student> manager = new StudentManager<>();
        manager.add(new Student("1", "Nguyễn Văn A", 3.5));
        manager.add(new Student("2", "Trần Thị B", 3.8));
        manager.add(new Student("3", "Lê Văn C", 2.9));
        System.out.println("Danh sách sinh viên:");
        for (Student s : manager.getAll()) {
            System.out.println(s);
        }
    }
}
