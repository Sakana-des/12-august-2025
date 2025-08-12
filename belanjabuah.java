import java.util.Scanner;

public class belanjabuah {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int stockdurian = 10;
        int stockmangga = 20;
        System.out.println("jumlah stock"+"durian= " + stockdurian );
        System.out.println("jumlah stock"+"mangga= " + stockmangga );
        int durian, mangga;
        double hargaDurian = 10000, hargaMangga = 5000;
        double total, bayar, kembalian;

        System.out.print("Masukkan jumlah durian yang dibeli: ");
        durian = input.nextInt();
        System.out.print("Masukkan jumlah mangga yang dibeli: ");
        mangga = input.nextInt();

        total = (durian * hargaDurian) + (mangga * hargaMangga);
        System.out.println("jumlah anggaran yang dibeli: durian " + durian + " dan mangga " + mangga);
        System.out.println("total pembayaran: " + total);
        System.out.print("Masukkan jumlah uang yang dibawa: ");
        bayar = input.nextDouble();
        kembalian = bayar - total;
        System.out.println("Kembalian anda: " + kembalian);

        int sisaDurian = stockdurian - durian;
        int sisaMangga = stockmangga - mangga; //gimana ini bu ngurangnya,saya taunya cuma gini,gomen >___< dibantu copilot juga
        System.out.println("Sisa stock durian: " + sisaDurian);
        System.out.println("Sisa stock mangga: " + sisaMangga);

        System.out.println("ingin beli lagi? (ya/tidak)");
        String jawab = input.next();
    if (jawab.equalsIgnoreCase("ya")) {
        belanjabuah.main(args);
    } else if (jawab.equalsIgnoreCase("tidak")) {
        System.out.println("Terima kasih telah berbelanja!");
    }
}
}