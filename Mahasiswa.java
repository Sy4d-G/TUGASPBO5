package tugasprak05;

public class Mahasiswa {
    String npm;
    String nama;
    double nilaiKehadiran;
    double nilaiTugas;
    double nilaiUTS;
    double nilaiUAS;

    public Mahasiswa(String npm, String nama, double nilaiKehadiran, double nilaiTugas, double nilaiUTS, double nilaiUAS) {
        this.npm = npm;
        this.nama = nama;
        this.nilaiKehadiran = nilaiKehadiran;
        this.nilaiTugas = nilaiTugas;
        this.nilaiUTS = nilaiUTS;
        this.nilaiUAS = nilaiUAS;
    }

    public double hitungNilaiAkhir() {
        return (0.10 * this.nilaiKehadiran) + (0.20 * this.nilaiTugas) + (0.30 * this.nilaiUTS) + (0.40 * this.nilaiUAS);
    }

    public String getGrade(double nilaiAkhir) {
        if (nilaiAkhir >= 76) {
            return "A";
        } else if (nilaiAkhir >= 66) {
            return "B";
        } else if (nilaiAkhir >= 56) {
            return "C";
        } else if (nilaiAkhir >= 46) {
            return "D";
        } else {
            return "E";
        }
    }

    public String getKeterangan(String grade) {
        switch (grade) {
            case "A":
                return "ISTIMEWA";
            case "B":
                return "BAIK";
            case "C":
                return "CUKUP";
            case "D":
                return "KURANG";
            default:
                return "KURANG SEKALI";
        }
    }

    public void tampilkanInfo() {
        double nilaiAkhir = hitungNilaiAkhir();
        String grade = getGrade(nilaiAkhir);
        String keterangan = getKeterangan(grade);

        System.out.println("\nNPM Mahasiswa\t: " + this.npm);
        System.out.println("Nama Mahasiswa\t: " + this.nama);
        System.out.println("Nilai Rata-rata\t: " + nilaiAkhir);
        System.out.println("Grade\t\t: " + grade);
        System.out.println("Keterangan\t: " + keterangan);
    }
}
