package btth;

import bai4.LabResult;
import utils.DBConnect;

import java.math.BigDecimal;
import java.sql.*;
import java.util.Date;
import java.util.List;

public class HospitalBusiness {
	public void updateMedicineStock(int id, int addedQuantity){
		try(Connection con = DBConnect.openConnection()){
			String sql = "update medicines set stock=stock+? where id=?";
			PreparedStatement ps= con.prepareStatement(sql);
			ps.setInt(1, addedQuantity);
			ps.setInt(2, id);
			int row=ps.executeUpdate();
			if(row>0){
				System.out.println("Đã cập nhật số lượng tồn kho");
			} else {
				System.err.println("Không tìm thấy id để sửa");
			}
		} catch (SQLException e){
			System.err.println(e.getMessage());
		}
	}
	public void findMedicinesByPriceRange(double minPrice, double maxPrice){
		String sql = "SELECT * FROM medicines WHERE price BETWEEN ? AND ?";

		try(Connection con = DBConnect.openConnection();
		    PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setDouble(1, minPrice);
			ps.setDouble(2, maxPrice);

			ResultSet rs = ps.executeQuery();

			while(rs.next()){
				System.out.println(
						"ID: " + rs.getInt("id") +
								" | Name: " + rs.getString("name") +
								" | Price: " + rs.getDouble("price") +
								" | Stock: " + rs.getInt("stock")
				);
			}

		} catch (SQLException e){
			System.err.println(e.getMessage());
		}
	}
	public void calculatePrescriptionTotal(int id){
		String sql = "{call CalculatePrescriptionTotal(?, ?)}";

		try(Connection con = DBConnect.openConnection();
		    CallableStatement cs = con.prepareCall(sql)) {

			cs.setInt(1, id);
			cs.registerOutParameter(2, Types.DECIMAL);

			cs.execute();

			BigDecimal total = cs.getBigDecimal(2);

			System.out.println("Tổng tiền đơn thuốc: " + total);

		} catch (SQLException e){
			System.err.println(e.getMessage());
		}
	}
	public void getDailyRevenue(Date date){
		try(Connection con = DBConnect.openConnection()){
			CallableStatement cs= con.prepareCall("{call get_daily_revenue(?,?)}");
			cs.setDate(1, new java.sql.Date(date.getTime()));
			cs.registerOutParameter(2, Types.DECIMAL);
			cs.execute();
			BigDecimal revenue=cs.getBigDecimal(2);
			System.out.println(revenue);
		}catch(SQLException e){
			System.err.println(e.getMessage());
		}
	}
	// Bài 02
	public void updateVitals(int patientId, double temperature, int heartRate){
		String sql = "UPDATE Vitals SET temperature = ?, heart_rate = ? WHERE p_id = ?";

		try(Connection con = DBConnect.openConnection();
		    PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setDouble(1, temperature);
			ps.setInt(2, heartRate);
			ps.setInt(3, patientId);

			int row = ps.executeUpdate();

			if(row > 0){
				System.out.println("Cập nhật chỉ số thành công!");
			} else {
				System.out.println("Không tìm thấy bệnh nhân!");
			}

		} catch (SQLException e){
			System.err.println(e.getMessage());
		}
	}
	// Bài 03
	public void calculateTotalCost(int patientId){
		String sql = "{call CalculateTotalCost(?, ?)}";

		try(Connection con = DBConnect.openConnection();
		    CallableStatement cs = con.prepareCall(sql)) {

			cs.setInt(1, patientId);
			cs.registerOutParameter(2, Types.DOUBLE);

			cs.execute();

			double cost = cs.getDouble(2);

			System.out.println("Tổng chi phí: " + cost);

		} catch (SQLException e){
			System.err.println(e.getMessage());
		}
	}

	public void insertLabResultsBatch(List<LabResult> list){
		String sql = "INSERT INTO LabResults(patient_id, test_name, result_value) VALUES (?, ?, ?)";

		try(Connection con = DBConnect.openConnection();
		    PreparedStatement ps = con.prepareStatement(sql)) {

			for(LabResult r : list){
				ps.setInt(1, r.getPatientId());
				ps.setString(2, r.getTestName());
				ps.setDouble(3, r.getResultValue());

				ps.addBatch();
			}

			ps.executeBatch();

			System.out.println("Batch insert thành công!");

		} catch (SQLException e){
			System.err.println(e.getMessage());
		}
	}
}
