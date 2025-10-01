package tugasprak05;

import java.util.Scanner;

public class MahasiswaMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("NPM \t\t: ");
        String npm = scanner.nextLine();

        System.out.print("Nama Mahasiswa \t: ");
        String nama = scanner.nextLine();

        System.out.print("Nilai Kehadiran\t: ");
        double nilaiKehadiran = scanner.nextDouble();

        System.out.print("Nilai Tugas\t: ");
        double nilaiTugas = scanner.nextDouble();

        System.out.print("Nilai UTS\t: ");
        double nilaiUTS = scanner.nextDouble();

        System.out.print("Nilai UAS\t: ");
        double nilaiUAS = scanner.nextDouble();

        Mahasiswa mahasiswa = new Mahasiswa(npm, nama, nilaiKehadiran, nilaiTugas, nilaiUTS, nilaiUAS);
        mahasiswa.tampilkanInfo();

        scanner.close();
    }
}