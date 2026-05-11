import java.util.Scanner;

public class Main {
    static Menu[] daftarMenu = { 
        // Makanan  
        new Menu("Nasi Padang",     15000, "makanan"),
        new Menu("Ayam Bakar",      20000, "makanan"),
        new Menu("Mie Goreng",      12000, "makanan"),
        new Menu("Nasi Goreng",     13000, "makanan"),
        // Minuman
        new Menu("Es Teh Manis",    5000,  "minuman"),
        new Menu("Jus Alpukat",     12000, "minuman"),
        new Menu("Es Jeruk",        7000,  "minuman"),
        new Menu("Air Mineral",     4000,  "minuman")
    };

    // Array pesanan (maks 4 item)
    static Menu[]  pesananMenu   = new Menu[4];
    static int[]   pesananJumlah = new int[4];
    static int     jumlahPesanan = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        tampilkanHeader();
        tampilkanDaftarMenu();
        prosesInput(sc);
        hitungDanCetakStruk();

        sc.close();
    }

    // HEADER 
    static void tampilkanHeader() {
        System.out.println("============================================");
        System.out.println("     SELAMAT DATANG DI WARUNG BAHAGIA      ");
        System.out.println("============================================");
        System.out.println();
    }

    // DAFTAR MENU 
    static void tampilkanDaftarMenu() {
        System.out.println("========== DAFTAR MENU MAKANAN =============");
        System.out.printf("%-5s %-20s %s%n", "No.", "Nama", "Harga");
        System.out.println("--------------------------------------------");

        
        tampilkanItemMenu(0);
        tampilkanItemMenu(1);
        tampilkanItemMenu(2);
        tampilkanItemMenu(3);

        System.out.println();
        System.out.println("========== DAFTAR MENU MINUMAN =============");
        System.out.printf("%-5s %-20s %s%n", "No.", "Nama", "Harga");
        System.out.println("--------------------------------------------");

        tampilkanItemMenu(4);
        tampilkanItemMenu(5);
        tampilkanItemMenu(6);
        tampilkanItemMenu(7);

        System.out.println();
    }

    static void tampilkanItemMenu(int idx) {
        System.out.printf("%-5d %-20s Rp %,.0f%n",
            idx + 1, daftarMenu[idx].getNama(), daftarMenu[idx].getHarga());
    }

    static void prosesInput(Scanner sc) {
        System.out.println("============================================");
        System.out.println("    SILAKAN MASUKKAN PESANAN ANDA           ");
        System.out.println("  (Format: Nama Menu = Jumlah, maks 4 item) ");
        System.out.println("  (Ketik 'selesai' untuk mengakhiri input)  ");
        System.out.println("============================================");

        // Input pesanan ke-1
        if (jumlahPesanan < 4) {
            System.out.print("Pesanan 1: ");
            String input1 = sc.nextLine();
            if (!input1.equalsIgnoreCase("selesai")) {
                prosesSatuPesanan(input1);
            }
        }

        // Input pesanan ke-2
        if (jumlahPesanan < 4) {
            System.out.print("Pesanan 2: ");
            String input2 = sc.nextLine();
            if (!input2.equalsIgnoreCase("selesai")) {
                prosesSatuPesanan(input2);
            }
        }

        // Input pesanan ke-3
        if (jumlahPesanan < 4) {
            System.out.print("Pesanan 3: ");
            String input3 = sc.nextLine();
            if (!input3.equalsIgnoreCase("selesai")) {
                prosesSatuPesanan(input3);
            }
        }

        // Input pesanan ke-4
        if (jumlahPesanan < 4) {
            System.out.print("Pesanan 4: ");
            String input4 = sc.nextLine();
            if (!input4.equalsIgnoreCase("selesai")) {
                prosesSatuPesanan(input4);
            }
        }

        System.out.println();
    }

    static void prosesSatuPesanan(String input) {
        // Pisahkan "Nama Menu = Jumlah"
        String[] parts = input.split("=");
        if (parts.length != 2) {
            System.out.println("  [!] Format salah, pesanan diabaikan.");
            return;
        }

        String namaInput = parts[0].trim();
        int jumlah;
        try {
            jumlah = Integer.parseInt(parts[1].trim());
        } catch (NumberFormatException e) {
            System.out.println("  [!] Jumlah tidak valid, pesanan diabaikan.");
            return;
        }

        if (jumlah <= 0) {
            System.out.println("  [!] Jumlah harus lebih dari 0.");
            return;
        }

        
        Menu found = cariMenu(namaInput);

        if (found == null) {
            System.out.println("  [!] Menu '" + namaInput + "' tidak ditemukan.");
        } else {
            pesananMenu[jumlahPesanan]   = found;
            pesananJumlah[jumlahPesanan] = jumlah;
            jumlahPesanan++;
            System.out.println("  [✓] Ditambahkan: " + found.getNama() + " x" + jumlah);
        }
    }

    
    static Menu cariMenu(String nama) {
        if (daftarMenu[0].getNama().equalsIgnoreCase(nama)) return daftarMenu[0];
        if (daftarMenu[1].getNama().equalsIgnoreCase(nama)) return daftarMenu[1];
        if (daftarMenu[2].getNama().equalsIgnoreCase(nama)) return daftarMenu[2];
        if (daftarMenu[3].getNama().equalsIgnoreCase(nama)) return daftarMenu[3];
        if (daftarMenu[4].getNama().equalsIgnoreCase(nama)) return daftarMenu[4];
        if (daftarMenu[5].getNama().equalsIgnoreCase(nama)) return daftarMenu[5];
        if (daftarMenu[6].getNama().equalsIgnoreCase(nama)) return daftarMenu[6];
        if (daftarMenu[7].getNama().equalsIgnoreCase(nama)) return daftarMenu[7];
        return null;
    }

    // STRUK 
    static void hitungDanCetakStruk() {
        if (jumlahPesanan == 0) {
            System.out.println("Tidak ada pesanan. Terima kasih!");
            return;
        }

        // Hitung subtotal per item dan total keseluruhan
        double totalKeseluruhan = 0;

        double total0 = (pesananMenu[0] != null) ? pesananMenu[0].getHarga() * pesananJumlah[0] : 0;
        double total1 = (pesananMenu[1] != null) ? pesananMenu[1].getHarga() * pesananJumlah[1] : 0;
        double total2 = (pesananMenu[2] != null) ? pesananMenu[2].getHarga() * pesananJumlah[2] : 0;
        double total3 = (pesananMenu[3] != null) ? pesananMenu[3].getHarga() * pesananJumlah[3] : 0;

        totalKeseluruhan = total0 + total1 + total2 + total3;

        
        boolean adaDiskon10Persen     = false;
        boolean adaBeli1Gratis1       = false;
        String  namaMinumanGratis     = "";
        double  nilaiGratis           = 0;

        if (totalKeseluruhan > 100000) {
            adaDiskon10Persen = true;
        } else if (totalKeseluruhan > 50000) {
            // Cari minuman pertama dalam pesanan
            if (pesananMenu[0] != null && pesananMenu[0].getKategori().equals("minuman")) {
                adaBeli1Gratis1   = true;
                namaMinumanGratis = pesananMenu[0].getNama();
                nilaiGratis       = pesananMenu[0].getHarga();
            } else if (pesananMenu[1] != null && pesananMenu[1].getKategori().equals("minuman")) {
                adaBeli1Gratis1   = true;
                namaMinumanGratis = pesananMenu[1].getNama();
                nilaiGratis       = pesananMenu[1].getHarga();
            } else if (pesananMenu[2] != null && pesananMenu[2].getKategori().equals("minuman")) {
                adaBeli1Gratis1   = true;
                namaMinumanGratis = pesananMenu[2].getNama();
                nilaiGratis       = pesananMenu[2].getHarga();
            } else if (pesananMenu[3] != null && pesananMenu[3].getKategori().equals("minuman")) {
                adaBeli1Gratis1   = true;
                namaMinumanGratis = pesananMenu[3].getNama();
                nilaiGratis       = pesananMenu[3].getHarga();
            }
        }

        // diskon
        double nilaiDiskon = 0;
        if (adaDiskon10Persen) {
            nilaiDiskon = totalKeseluruhan * 0.10;
        } else if (adaBeli1Gratis1) {
            nilaiDiskon = nilaiGratis;
        }

        double totalSetelahDiskon = totalKeseluruhan - nilaiDiskon;

        // Pajak & Biaya Layanan
        double pajak        = totalSetelahDiskon * 0.10;
        double biayaLayanan = 20000;
        double grandTotal   = totalSetelahDiskon + pajak + biayaLayanan;

        // STRUK 
        System.out.println("============================================");
        System.out.println("              STRUK PESANAN                 ");
        System.out.println("          WARUNG BAHAGIA                    ");
        System.out.println("============================================");
        System.out.printf("%-22s %-5s %-8s %s%n", "Item", "Qty", "Harga", "Subtotal");
        System.out.println("--------------------------------------------");

        // Cetak setiap baris pesanan (tanpa loop)
        if (pesananMenu[0] != null) cetakBarisPesanan(0, total0);
        if (pesananMenu[1] != null) cetakBarisPesanan(1, total1);
        if (pesananMenu[2] != null) cetakBarisPesanan(2, total2);
        if (pesananMenu[3] != null) cetakBarisPesanan(3, total3);

        System.out.println("--------------------------------------------");
        System.out.printf("%-30s Rp %,.0f%n", "Total Keseluruhan:", totalKeseluruhan);

        // Diskon Jika Ada
        if (adaDiskon10Persen) {
            System.out.println();
            System.out.println("  *** DISKON BERLAKU ***");
            System.out.printf("  Diskon 10%% (total > Rp 100.000) : -Rp %,.0f%n", nilaiDiskon);
            System.out.printf("  Total setelah diskon             :  Rp %,.0f%n", totalSetelahDiskon);
        } else if (adaBeli1Gratis1) {
            System.out.println();
            System.out.println("  *** PENAWARAN BELI 1 GRATIS 1 ***");
            System.out.printf("  Gratis 1x %-22s: -Rp %,.0f%n", namaMinumanGratis, nilaiGratis);
            System.out.printf("  Total setelah penawaran          :  Rp %,.0f%n", totalSetelahDiskon);
        } else {
            System.out.println("  (Tidak ada diskon)");
        }

        System.out.println("--------------------------------------------");
        System.out.printf("%-30s Rp %,.0f%n", "Pajak 10%:", pajak);
        System.out.printf("%-30s Rp %,.0f%n", "Biaya Pelayanan:", biayaLayanan);
        System.out.println("============================================");
        System.out.printf("%-30s Rp %,.0f%n", "GRAND TOTAL:", grandTotal);
        System.out.println("============================================");
        System.out.println("   Terima kasih telah berkunjung!           ");
        System.out.println("============================================");
    }

    static void cetakBarisPesanan(int idx, double subtotal) {
        String hargaStr    = String.format("Rp %,.0f", pesananMenu[idx].getHarga());
        String subtotalStr = String.format("Rp %,.0f", subtotal);
        System.out.printf("%-22s x%-4d %-12s %s%n",
            pesananMenu[idx].getNama(),
            pesananJumlah[idx],
            hargaStr,
            subtotalStr);
    }
}
