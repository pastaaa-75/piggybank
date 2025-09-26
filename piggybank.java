import java.util.Scanner;

public class piggybank {
	private String ownerName;
	private Double money;

	public piggybank(String ownerName) {
		this.ownerName = ownerName;
		this.money = 0.0;
	}

	public void addmoney(double amount) {
		this.money += amount;
		System.out.println("หยอดเงินใส่กระปุกของ " + ownerName + " จำนวน " + amount + "บาท");
	}

	public void showmoney() {
		System.out.println("หยอดเงินใส่กระปุกของ " + ownerName + " มีเงินจำนวนทั้งหมด " + money + "บาท");
	}
}


class Main {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("กรุณากรอกชื่อเจ้าของกระปุก: ");
		String name = scanner.nextLine();
		piggybank bank = new piggybank(name);

		// ดูเงินครั้งแรก
		bank.showmoney();

		while (true) {
			System.out.print("พิมพ์จำนวนเงินที่ต้องการหยอด (พิมพ์ exit' เพื่อออก): ");
			String input = scanner.nextLine().trim();
			if (input.equalsIgnoreCase("exit")) {
				break;
			}
			try {
				double amount = Double.parseDouble(input);
				bank.addmoney(amount);
			} catch (NumberFormatException e) {
				System.out.println("กรุณาพิมพ์ตัวเลขที่ถูกต้อง หรือ 'exit' เพื่อออก");
			}
		}

		bank.showmoney();
		System.out.println("ออกจากโปรแกรมแล้ว ขอบคุณที่ใช้งาน");
		scanner.close();
	}
}
