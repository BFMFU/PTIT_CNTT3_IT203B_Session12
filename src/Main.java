import utils.DBConnect;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try(Connection con= DBConnect.openConnection()) {
			String sql = "insert into favorite_team(team_name,price,owner) values(?,?,?)";
			PreparedStatement pst=con.prepareStatement(sql);
			System.out.println("Nhập vào tên đội bóng tôi yêu: ");
			pst.setString(1, sc.nextLine());
			System.out.println("Nhập vào giá trị đội hình: ");
			pst.setDouble(2, Double.parseDouble(sc.nextLine()));
			System.out.println("Nhập vào tên chủ tịch: ");
			pst.setString(3, sc.nextLine());
			int row=pst.executeUpdate();
			if(row>0){
				System.out.println("Thêm thành công đội bóng tôi yêu");
			} else{
				System.err.println("Có lỗi xảy ra");
			}
		} catch (SQLException e){
			System.err.println(e.getMessage());
		}
	}
}
