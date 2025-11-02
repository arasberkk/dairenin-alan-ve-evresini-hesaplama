import java.util.Scanner;
public class dairenin_alanı_çevresi {
    public static void main(String[] args) {
        int r;
        double pi = 3.14;

        Scanner input = new Scanner(System.in);

        System.out.print("lütfen yarı çapını giriniz");
        r = input.nextInt();
        double alan = pi * r * r;
        double cevre = 2* pi * r;

        System.out.println("dairenin alanı : "+ alan);
        System.out.println("cevre :" + cevre);
    }
}
