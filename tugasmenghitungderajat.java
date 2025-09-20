import java.io.*;

class tugasmenghitungderajat{
    public static void main(String[] args) throws Exception{

        //Membuat Objek Baru
        InputStreamReader keyReader = new InputStreamReader(System.in);
        BufferedReader input = new BufferedReader(keyReader);

        //Mendeklarasikan Variable
        String s1;
        double celcius, fahrenheit, reamur;

        //Menginput Data
        System.out.print("Masukan Angka Nilai Derajat Celcius: ");
        s1 = input.readLine();
        
        //Konversikan String ke Double
        celcius = Double.parseDouble(s1);
        
        //Hitung Konversi ke Fahrenheit: F = (C × 9/5) + 32
        fahrenheit = (celcius * 9.0/5.0) + 32;
        
        //Hitung Konversi ke Reamur: R = C × 4/5
        reamur = celcius * 4.0/5.0;

        //Menampilkan Hasil dari Konversi Suhu
        System.out.println("\n=== HASIL KONVERSI SUHU ===");
        System.out.println("Derajat Celcius: " + celcius + "°C");
        System.out.println("Derajat Fahrenheit: " + fahrenheit + "°F");
        System.out.println("Derajat Reamur: " + reamur + "°R");
        System.out.println("===========================");

    }
}