//zahra esparghami  230404904
import java.util.Scanner;

class OnlineBankingSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        bankAccount hesap = new bankAccount("123456", "zahra esparghami", 500.0);

        while (true) {
            System.out.println("\n1. Bakiye Sorgula");
            System.out.println("2. Para Yatır");
            System.out.println("3. Para Çek");
            System.out.println("4. Çıkış");
            System.out.print("Seçiminizi yapın: ");
            int seçenek = scanner.nextInt();


            switch (seçenek) {
                case 1:
                    System.out.println("Bakiye: " + hesap.getBakiye());
                    break;
                case 2:
                    System.out.print("Yatırılacak tutarı girin: ");
                    double depositMiktar = scanner.nextDouble();
                    hesap.deposit(depositMiktar);
                    break;
                case 3:
                    System.out.print("Çekilecek tutarı girin: ");
                    double cekim = scanner.nextDouble();
                    try {
                        hesap.withdraw(cekim);
                    } catch (InsufficientFundsException | DailyLimitExceededException e) {
                        System.out.println("Hata: " + e.getMessage());
                    }
                    break;
                case 4:
                    System.out.println("Çıkış yapılıyor...");
                    return;
                default:
                    System.out.println("Geçersiz seçim.");
            }
        }
    }
}