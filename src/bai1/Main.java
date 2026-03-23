package bai1;

import utils.DBConnect;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Main {
	public static void main(String[] args) {
		boolean login = loginDoctor("doctor1", "doctor123");
	}
	public static boolean loginDoctor(String code, String pass){
		String sql = "SELECT * FROM doctor01 WHERE code = ? AND password = ?";

		try(Connection conn = DBConnect.openConnection();
		    PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setString(1, code);
			ps.setString(2, pass);

			ResultSet rs = ps.executeQuery();

			if(rs.next()){
				System.out.println("Đăng nhập thành công!");
				return true;
			} else {
				System.out.println("Sai tài khoản hoặc mật khẩu!");
				return false;
			}

		} catch (SQLException e){
			System.err.println(e.getMessage());
			return false;
		}
	}
}

/*
PreparedStatement giúp chống SQL Injection vì câu lệnh SQL được biên dịch trước (pre-compiled)
với các dấu ? làm placeholder. Dữ liệu người dùng được truyền vào riêng biệt thông qua setXXX(),
không bị nối trực tiếp vào chuỗi SQL. Nhờ đó, input độc hại (như ' OR '1'='1) chỉ được coi là dữ liệu
bình thường, không thể làm thay đổi cấu trúc câu lệnh SQL.
*/