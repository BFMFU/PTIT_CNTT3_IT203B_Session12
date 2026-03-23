package bai5;
import java.sql.*;
import java.util.Scanner;

public class Main {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		while (true) {
			System.out.println("\n===== RHMS MENU =====");
			System.out.println("1. Danh sách bệnh nhân");
			System.out.println("2. Thêm bệnh nhân");
			System.out.println("3. Cập nhật bệnh án");
			System.out.println("4. Xuất viện & tính phí");
			System.out.println("5. Thoát");
			System.out.println("Lựa chọn của bạn là: ");

			int choice = sc.nextInt();

			switch (choice) {
				case 1: listPatients(); break;
				case 2: addPatient(); break;
				case 3: updatePatient(); break;
				case 4: discharge(); break;
				case 5: System.exit(0);
			}
		}
	}
	static void listPatients() {
		try (Connection conn = DBConnection.openConnection()) {
			String sql = "SELECT * FROM patient";
			Statement st = conn.createStatement();
			ResultSet rs = st.executeQuery(sql);

			while (rs.next()) {
				System.out.println(
						rs.getInt("id") + " | " +
								rs.getString("name") + " | " +
								rs.getInt("age") + " | " +
								rs.getString("department")
				);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	static void addPatient() {
		try (Connection conn = DBConnection.openConnection()) {

			sc.nextLine();
			System.out.print("Tên: ");
			String name = sc.nextLine();

			System.out.print("Tuổi: ");
			int age = sc.nextInt();
			sc.nextLine();

			System.out.print("Khoa: ");
			String dept = sc.nextLine();

			System.out.print("Bệnh: ");
			String disease = sc.nextLine();

			String sql = "INSERT INTO patient(name, age, department, disease, admission_date) VALUES (?, ?, ?, ?, CURDATE())";

			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, name);
			ps.setInt(2, age);
			ps.setString(3, dept);
			ps.setString(4, disease);

			ps.executeUpdate();

			System.out.println("✔ Thêm thành công!");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	static void updatePatient() {
		try (Connection conn = DBConnection.openConnection()) {

			System.out.print("Nhập ID: ");
			int id = sc.nextInt();
			sc.nextLine();

			System.out.print("Bệnh mới: ");
			String disease = sc.nextLine();

			String sql = "UPDATE patient SET disease=? WHERE id=?";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, disease);
			ps.setInt(2, id);

			int rows = ps.executeUpdate();

			if (rows > 0) System.out.println("Cập nhật thành công!");
			else System.out.println("Không tìm thấy!");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	static void discharge() {
		try (Connection conn = DBConnection.openConnection()) {

			System.out.print("Nhập ID bệnh nhân: ");
			int id = sc.nextInt();

			CallableStatement cs = conn.prepareCall("{CALL CALCULATE_DISCHARGE_FEE(?, ?)}");

			cs.setInt(1, id);
			cs.registerOutParameter(2, Types.DOUBLE);

			cs.execute();

			double fee = cs.getDouble(2);

			System.out.println("Tổng viện phí: " + fee);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
