
import java.util.Scanner;

public class PercabanganSwitchCase {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukan Warna Lampu");
        String lampu = input.next();

        switch (lampu) {
            case "merah":
            System.out.println("Anda Harus Berhenti");
            break;
            case "kuning":
                System.out.println("Pelan Pelan");
                break;
             case "hijau":
            System.out.println("Anda Boleh jalan");
            
            break;
            default:
            System.out.println("salah ketik ya");
                break;
        }
    }
    
}
