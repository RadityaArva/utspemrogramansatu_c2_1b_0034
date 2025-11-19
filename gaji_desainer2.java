import java.util.Scanner;

public class gaji_desainer2 {
    public static void main(String[] args) {
        Scanner Inputan = new Scanner(System.in);

        double jumlahProyek, bonusRevisi, bonus, langgananApk, internet = 0, gajikotor = 0, totalGaji = 0,
                totalBiayaProyek = 0, tarifProyek = 0;
        boolean SudahInputGaji = false, pengulangan = true;
        int pilihan;

        do{
            System.out.println("=== Gaji Bersih Freelancer Desain Grafis ===");
            System.out.println("1. Hitung Pendapatan Bersih Perbulan");
            System.out.println("2. Hitung Pendapatan Bersih Pertahun");
            System.out.println("3. Total Potongan Platform Setahun");
            System.out.println("4. Keluar");
            System.out.println("Pilih Menu (1-4) :");
            pilihan = Inputan.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.println("=== Pendapatan Bersi Freelancer ===");
                    System.out.print("Jumlah proyek yang di selesaikan :");
                    jumlahProyek = Inputan.nextDouble();
                    System.out.print("Tarif per Proyek :");
                    tarifProyek = Inputan.nextDouble();
                    System.out.print("Bonus Revisi :");
                    bonusRevisi = Inputan.nextDouble();
                    System.out.print("Biaya langganan Aplikasi :");
                    langgananApk = Inputan.nextDouble();
                    System.out.print("Biaya Internet Bulanan :");
                    internet = Inputan.nextDouble();
                    System.out.print("Bonus seluruh projek dalam nominal :");
                    bonus = Inputan.nextDouble();

                    totalBiayaProyek = tarifProyek * jumlahProyek;
                    gajikotor = (totalBiayaProyek * 0.12) - langgananApk - internet;
                    totalGaji = gajikotor + bonus;

                    System.out.println("Total Gaji bersih anda adalah :" + totalGaji);
                    if (totalGaji < gajikotor) {
                        System.out.println("Pendapatan Anda Terlalu Kecil");
                    } else if (totalGaji <= gajikotor) {
                        System.out.println("Pendapatan Anda Cukup");
                    } else {
                        System.out.println("Pendapatan Anda Besar");
                    }

                    SudahInputGaji = true;
                    break;

                // Biaya Pertahun
                case 2:
                    if (!SudahInputGaji) {
                        System.out.println("Pendapatan Bulanan Anda Belum di Inputkan");
                    } else {
                        System.err.println("=== Pendapatan Pertahun ===");
                        double gajitahunan = totalGaji * 12;

                        System.err.println("Total gaji bersih anda setahun :" +gajitahunan);

                        if (gajitahunan < gajikotor) {
                            System.out.println("Pendapatan Anda Terlalu Kecil");
                        } else if (gajitahunan <= gajikotor) {
                            System.out.println("Pendapatan Anda Cukup");
                        } else {
                            System.out.println("Pendapatan Anda Besar");
                        }
                    }
                    break;

                    case 3:
                    if (!SudahInputGaji) {
                        System.err.println("Pendapatan Bulanan Anda Belum di Inputkan");
                    }else{
                        System.out.println("=== Potongan Platfrom Setahun ===");
                        double potonganTahunan = gajikotor * 12;
                        
                        System.out.println("Potongan Platform Anda Setahun :" +potonganTahunan);
                    }
                    break;

                    case 4:
                        System.out.println("Anda Keluar dari Program");
                        pengulangan = false;
                        continue;
                    default:
                        System.out.println("Pilihan anda invalid");
                        break;
            }
        }while (pilihan !=4);
    }
}
