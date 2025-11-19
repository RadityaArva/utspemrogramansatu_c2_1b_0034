import java.util.Scanner;

public class gajidesaingrafis{
    public static void main(String[] args) {
        Scanner Input = new Scanner(System.in);

        double jumlahProyek, tarifProyek, bonusRevisi, bonus, langgananApk, internet, gajikotor , totalGaji, totalBiayaProyek;

        System.out.println("=== Pendapatan Bersi Freelancer ===");
        System.out.print("Jumlah proyek yang di selesaikan :");
        jumlahProyek = Input.nextDouble();
        System.out.print("Tarif per Proyek :");
        tarifProyek = Input.nextDouble();
        System.out.print("Bonus Revisi :");
        bonusRevisi = Input.nextDouble();
        System.out.print("Biaya langganan Aplikasi :");
        langgananApk = Input.nextDouble();
        System.out.print("Biaya Internet Bulanan :");
        internet = Input.nextDouble();
        System.out.print("Bonus seluruh projek dalam nominal :");
        bonus = Input.nextDouble();

        totalBiayaProyek = tarifProyek * jumlahProyek;
        gajikotor = (totalBiayaProyek * 0.12) - langgananApk - internet;
        totalGaji = gajikotor + bonus;

        System.out.print("Total Gaji bersih anda adalah :" +totalGaji);

        Input.close();
    }
}