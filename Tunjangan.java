import java.util.Scanner;

public class Tunjangan {
    public static void main(String[] args) {
        int anak = anak();
        int gaji = gaji();
        int tunjangan;

        if (anak < 3){
            tunjangan = gaji * 2/10;
        } else {
            tunjangan = gaji * 3/10;
        }
       System.out.println("Total tunjangan adalah " + tunjangan);
    }
public static int anak() {
    int anak;
    Scanner input = new Scanner(System.in);
    System.out.print("Masukkan jumlah anak: ");
    anak= input.nextInt();
    return anak;
}

public static int gaji() {
    int gaji;
    Scanner input = new Scanner(System.in);
    System.out.print("Masukkan gaji pegawai: ");
    gaji = input.nextInt();
    return gaji;
}
}