//aturcara ini adalah paAmali untuk mengira gaji pekerja//
import java.util.Scanner;
public class paAmali{
	public static void main(String args[]) {
		Scanner input = new Scanner(System.in);

		String namaPekerja;
		int bilhari;
		int jumlahgaji;

		System.out.println("Masukkan nama: ");
		namaPekerja = input.nextLine();

		System.out.println("Masukkan bilangan hari bekerja: ");
		bilhari = input.nextInt();

		// Ulang selagi bilangan hari berkerja lebih 31
		while (bilhari >31) {
			System.out.println("Bilangan hari tidak boleh melebihi 31 hari");
			System.out.println("Masukkan semula bilangan hari bekerja: ");
			bilhari = input.nextInt();
			
		}

		jumlahgaji = bilhari * 160;
        
	
		
		System.out.println("Rumusan gaji bulanan bagi" + namaPekerja);
		System.out.println("Jumlah hari berkerja " + bilhari);
		System.out.println("GAJI SEBULAN ADALAH " + jumlahgaji);
		
	}
}
 