import java.util.Scanner;

public class QuanLyMSSV {

    static Scanner scanner = new Scanner(System.in);
    static String[] mssvList = new String[100];
    static int count = 0;

    // Regex MSSV: B + 7 chữ số
    static final String MSSV_REGEX = "^B\\d{7}$";

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== MENU QUẢN LÝ MSSV =====");
            System.out.println("1. Hiển thị danh sách MSSV");
            System.out.println("2. Thêm mới MSSV");
            System.out.println("3. Cập nhật MSSV");
            System.out.println("4. Xóa MSSV");
            System.out.println("5. Tìm kiếm MSSV");
            System.out.println("6. Thoát");
            System.out.print("Chọn chức năng: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                   hienThi();
                   break;
                case 2:
                    themMoi();
                    break;
                case 3 :
                    capNhat();
                    break;
                case 4 :
                    xoa();
                    break;
                case 5:
                    timKiem();
                    break;
                case 6:
                    break;

            }
        } while (choice != 6);
    }

    // 1. Hiển thị
    static void hienThi() {
        if (count == 0) {
            System.out.println("Danh sách MSSV rỗng!");
            return;
        }

        System.out.println("Danh sách MSSV:");
        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + mssvList[i]);
        }
    }

    // 2. Thêm mới (Regex)
    static void themMoi() {
        if (count >= 100) {
            System.out.println("Danh sách đã đầy!");
            return;
        }

        String mssv;
        while (true) {
            System.out.print("Nhập MSSV mới: ");
            mssv = scanner.nextLine();

            if (mssv.matches(MSSV_REGEX)) {
                break;
            } else {
                System.out.println("Sai định dạng! Ví dụ đúng: B2101234");
            }
        }

        mssvList[count] = mssv;
        count++;
        System.out.println("Thêm MSSV thành công!");
    }

    // 3. Cập nhật
    static void capNhat() {
        if (count == 0) {
            System.out.println("Danh sách rỗng!");
            return;
        }

        System.out.print("Nhập vị trí cần sửa (1 - " + count + "): ");
        int index = scanner.nextInt();
        scanner.nextLine();

        if (index < 1 || index > count) {
            System.out.println("Vị trí không hợp lệ!");
            return;
        }

        String newMssv;
        while (true) {
            System.out.print("Nhập MSSV mới: ");
            newMssv = scanner.nextLine();

            if (newMssv.matches(MSSV_REGEX)) {
                break;
            } else {
                System.out.println("Sai định dạng MSSV!");
            }
        }

        mssvList[index - 1] = newMssv;
        System.out.println("Cập nhật thành công!");
    }

    // 4. Xóa MSSV
    static void xoa() {
        if (count == 0) {
            System.out.println("Danh sách rỗng!");
            return;
        }
        System.out.print("Nhập MSSV cần xóa: ");
        String mssv = scanner.nextLine();

        int pos = -1;
        for (int i = 0; i < count; i++) {
            if (mssvList[i].equalsIgnoreCase(mssv)) {
                pos = i;
                break;
            }
        }

        if (pos == -1) {
            System.out.println("Không tìm thấy MSSV!");
            return;
        }

        for (int i = pos; i < count - 1; i++) {
            mssvList[i] = mssvList[i + 1];
        }

        count--;
        System.out.println("Xóa MSSV thành công!");
    }

    // 5. Tìm kiếm (Regex / không phân biệt hoa thường)
    static void timKiem() {
        if (count == 0) {
            System.out.println("Danh sách rỗng!");
            return;
        }

        System.out.print("Nhập chuỗi cần tìm: ");
        String key = scanner.nextLine().toLowerCase();

        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (mssvList[i].toLowerCase().contains(key)) {
                System.out.println(mssvList[i]);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không có MSSV phù hợp!");
        }
    }
}
