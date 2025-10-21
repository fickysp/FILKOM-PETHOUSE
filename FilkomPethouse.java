/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pemdasjava2025.CBFilkomPethouse;

import java.util.Scanner;

/**
 *
 * @author FICKY
 */
public class FilkomPethouse {

    private static final Scanner input = new Scanner(System.in); 
    //ini di atas biar bisa dipake langsung tanpa harus inisialisasi di tiap method

    public static String[] inputUser() { // method untuk input data user
        String nama, alamat, no_telp, member;
        System.out.printf("%-25s= ", "Masukan Nama");
        nama = input.nextLine();
        System.out.printf("%-25s= ", "Masukan Alamat");
        alamat = input.nextLine();
        System.out.printf("%-25s= ", "Masukan Nomor Handphone");
        no_telp = input.nextLine();
        while (true) {
            System.out.printf("%-25s= ", "Membership? yes / no");
            member = input.nextLine();
            if (member.equalsIgnoreCase("yes") || member.equalsIgnoreCase("no")) {
                break;
            } else {
                System.out.println("Pilihan hanya 'yes' atau 'no'");
            }
        }
        return new String[]{nama, alamat, no_telp, member};
    }

    static void tampilUser(String[] data) { //method untuk menampilkan data user

        String nama = data[0];
        String alamat = data[1];
        String no_telp = data[2];
        String member = data[3];

        System.out.printf("%-25s= %s %n", "Nama User", nama);
        System.out.printf("%-25s= %s %n", "Alamat User", alamat);
        System.out.printf("%-25s= %s %n", "Nomor Telpon User", no_telp);
        System.out.printf("%-25s= %s %n", "Membership", member);
        System.out.println();
    }

    public static void main(String[] args) {
        String[] dataUser = inputUser(); //perintah untuk input data
        tampilUser(dataUser); //menampilkan data user dengan @param dataUser
    }
}



