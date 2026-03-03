
package studentapp;
import java.util.ArrayList;
import java.util.List;

public class StudentManager<T> {
    // Sử dụng ArrayList để lưu trữ
    private List<T> data = new ArrayList<>();

    // Thêm đối tượng vào danh sách
    public void add(T item) {
        data.add(item);
    }

    // Trả về toàn bộ danh sách
    public List<T> getAll() {
        return data;
    }
}