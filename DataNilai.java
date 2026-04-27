import java.util.Scanner;
import java.util.ArrayList;

// Ini adalah Class Induk yang menyimpan data dasar tiap mahasiswa
class Mahasiswa {
    String nomorIndukMahasiswa; // Nama variabel panjang (tidak disingkat)
    String namaMahasiswa;
    double nilaiAngka;
    String nilaiGrade;
    String statusKelulusan;

    // Method untuk menentukan Grade dan Status berdasarkan aturan di PDF [cite: 143-148]
    public void tentukanNilaiAkhir() {
        if (nilaiAngka >= 80 && nilaiAngka <= 100) {
            nilaiGrade = "A";
            statusKelulusan = "Lulus";
        } else if (nilaiAngka >= 70 && nilaiAngka < 80) {
            nilaiGrade = "B";
            statusKelulusan = "Lulus";
        } else if (nilaiAngka >= 60 && nilaiAngka < 70) {
            nilaiGrade = "C";
            statusKelulusan = "Lulus";
        } else if (nilaiAngka >= 50 && nilaiAngka < 60) {
            nilaiGrade = "D";
            statusKelulusan = "Tidak Lulus";
        } else if (nilaiAngka >= 0 && nilaiAngka < 50) {
            nilaiGrade = "E";
            statusKelulusan = "Tidak Lulus";
        } else {
            nilaiGrade = "Error";
            System.out.println("Input nilai anda salah (harus 0-100)");
        }
    }
}

// Class Anak yang menerapkan konsep Inheritance (Pewarisan)
public class DataNilai extends Mahasiswa {
    
    public static void main(String[] args) {
        Scanner inputScanner = new Scanner(System.in);
        // Menggunakan ArrayList untuk menampung objek mahasiswa
        ArrayList<DataNilai> daftarObjekMahasiswa = new ArrayList<>();
        
        System.out.print("Masukkan Jumlah Mahasiswa: ");
        int jumlahMahasiswaInput = inputScanner.nextInt();
        
        double totalNilaiSeluruhMahasiswa = 0;
        int jumlahMahasiswaLulus = 0;
        int jumlahMahasiswaTidakLulus = 0;
        
        // Variabel untuk menghitung jumlah tiap grade
        int totalGradeA = 0;
        int totalGradeB = 0;
        int totalGradeD = 0;
        
        // Penampung nama untuk laporan akhir
        String listNamaLulus = "";
        String listNamaTidakLulus = "";
        String listNamaGradeA = "";

        // Proses perulangan input
        for (int i = 0; i < jumlahMahasiswaInput; i++) {
            DataNilai objekMahasiswa = new DataNilai();
            System.out.println("\n--- Data Mahasiswa ke-" + (i + 1) + " ---");
            
            System.out.print("NIM   : "); 
            objekMahasiswa.nomorIndukMahasiswa = inputScanner.next();
            
            System.out.print("Nama  : "); 
            objekMahasiswa.namaMahasiswa = inputScanner.next();
            
            System.out.print("Nilai : "); 
            objekMahasiswa.nilaiAngka = inputScanner.nextDouble();
            
            // Panggil method dari class induk
            objekMahasiswa.tentukanNilaiAkhir();
            daftarObjekMahasiswa.add(objekMahasiswa);
            
            totalNilaiSeluruhMahasiswa += objekMahasiswa.nilaiAngka;

            // Logika pengecekan status lulus [cite: 150]
            if (objekMahasiswa.statusKelulusan.equals("Lulus")) {
                jumlahMahasiswaLulus++;
                listNamaLulus += objekMahasiswa.namaMahasiswa + ", ";
            } else {
                jumlahMahasiswaTidakLulus++;
                listNamaTidakLulus += objekMahasiswa.namaMahasiswa + ", ";
            }

            // Logika hitung jumlah grade
            if (objekMahasiswa.nilaiGrade.equals("A")) {
                totalGradeA++;
                listNamaGradeA += objekMahasiswa.namaMahasiswa + ", ";
            } else if (objekMahasiswa.nilaiGrade.equals("B")) {
                totalGradeB++;
            } else if (objekMahasiswa.nilaiGrade.equals("D")) {
                totalGradeD++;
            }
        }

        // Output Layout sesuai permintaan soal [cite: 150]
        System.out.println("\n========== TAMPILAN DATA ==========");
        for (DataNilai data : daftarObjekMahasiswa) {
            System.out.println("NIM: " + data.nomorIndukMahasiswa);
            System.out.println("Nama: " + data.namaMahasiswa);
            System.out.println("Nilai: " + data.nilaiAngka);
            System.out.println("Grade: " + data.nilaiGrade);
            System.out.println("===");
        }

        // Statistik Akhir
        System.out.println("Jumlah Mahasiswa: " + jumlahMahasiswaInput);
        System.out.println("Jumlah Mahasiswa yg Lulus: " + jumlahMahasiswaLulus + " yaitu " + listNamaLulus);
        System.out.println("Jumlah Mahasiswa yg Tidak Lulus: " + jumlahMahasiswaTidakLulus + " yaitu " + listNamaTidakLulus);
        System.out.println("Jumlah Mahasiswa dengan Nilai A = " + totalGradeA + " yaitu " + listNamaGradeA);
        System.out.println("Jumlah Mahasiswa dengan Nilai B = " + totalGradeB);
        System.out.println("Jumlah Mahasiswa dengan Nilai D = " + totalGradeD);
        
        double rataRataKeseluruhan = totalNilaiSeluruhMahasiswa / jumlahMahasiswaInput;
        System.out.println("Rata-rata nilai mahasiswa adalah: " + rataRataKeseluruhan);
    }
}