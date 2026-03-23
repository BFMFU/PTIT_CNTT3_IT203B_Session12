package bai4;

import btth.HospitalBusiness;

import java.util.ArrayList;
import java.util.List;

public class Main {
	public static void main(String[] args) {
		HospitalBusiness hb = new HospitalBusiness();

		List<LabResult> data = generateTestData();

		hb.insertLabResultsBatch(data);
	}
	public static List<LabResult> generateTestData(){
		List<LabResult> list = new ArrayList<>();

		for(int i = 1; i <= 1000; i++){
			list.add(new LabResult(
					1,
					"Blood Test " + i,
					30 + Math.random() * 10
			));
		}

		return list;
	}
}


/*
Khi sử dụng Statement và nối chuỗi SQL trong vòng lặp, mỗi lần thực thi
Database phải thực hiện lại toàn bộ quá trình: parse (phân tích cú pháp),
compile và tạo execution plan. Với 1000 bản ghi, quá trình này lặp lại 1000 lần
gây lãng phí tài nguyên CPU và làm giảm hiệu năng hệ thống.

PreparedStatement giúp khắc phục bằng cách biên dịch câu lệnh SQL một lần duy nhất,
sau đó tái sử dụng execution plan cho nhiều lần thực thi với các tham số khác nhau.
Nhờ đó giảm đáng kể thời gian xử lý và tăng tốc độ nạp dữ liệu.
*/