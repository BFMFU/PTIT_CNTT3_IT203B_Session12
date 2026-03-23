package btth;

import java.util.Date;

public class Main {
	public static void main(String[] args) {
		HospitalBusiness hb=new HospitalBusiness();
		System.out.println("=== TEST UPDATE STOCK ===");
		hb.updateMedicineStock(1, 10);
		System.out.println("=== TEST FIND BY PRICE ===");
		hb.findMedicinesByPriceRange(10, 50);
		System.out.println("=== TEST PRESCRIPTION TOTAL ===");
		hb.calculatePrescriptionTotal(1);
		System.out.println("=== TEST DAILY REVENUE ===");
		hb.getDailyRevenue(new Date());
	}
}
