package bai2;

import btth.HospitalBusiness;

public class Main {
	public static void main(String[] args) {
		HospitalBusiness hb = new HospitalBusiness();

		hb.updateVitals(1, 37.5, 80);
		hb.updateVitals(1, 38.2, 95);
		hb.updateVitals(999, 36.8, 70);
	}
}

/*
PreparedStatement giúp xử lý đúng kiểu dữ liệu nhờ các phương thức như setDouble(), setInt().
Dữ liệu được truyền trực tiếp theo kiểu tương ứng thay vì nối chuỗi SQL, nên không bị ảnh hưởng
bởi định dạng vùng miền (locale), ví dụ dấu phẩy (,) hay dấu chấm (.) trong số thực.
Nhờ đó tránh lỗi cú pháp SQL khi làm việc với kiểu số.
*/