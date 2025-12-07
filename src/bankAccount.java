    //zahra esparghami 230404904
public class bankAccount {
        private String hesapNumarası;
        private String hesapSahibi;
        private double bakiye;
        private static final double DAILY_LIMIT = 1000.0;
        private double dailyWithdrawn = 0.0;

        public bankAccount(String hesapNumarası, String  hesapSahibi, double bakiye) {
            this.hesapNumarası = hesapNumarası;
            this. hesapSahibi =  hesapSahibi;
            this.bakiye = bakiye;
        }

        public void deposit(double miktar) {
            if (miktar > 0) {
                bakiye += miktar;
                System.out.println("Para yatırıldı. Yeni bakiye: " + bakiye);
            } else {
                System.out.println("Geçersiz tutar.");
            }
        }

        public void withdraw(double miktar) throws InsufficientFundsException, DailyLimitExceededException {
            if (miktar > bakiye) {
                throw new InsufficientFundsException("Yetersiz bakiye.");
            }
            if (dailyWithdrawn + miktar > DAILY_LIMIT) {
                throw new DailyLimitExceededException("Günlük para çekme limiti aşıldı.");
            }
            bakiye -= miktar;
            dailyWithdrawn += miktar;
            System.out.println("Para çekildi. Kalan bakiye: " + bakiye);
        }

        public double getBakiye() {
            return bakiye;
        }
    }


    class InsufficientFundsException extends Exception {
        public InsufficientFundsException(String message) {
            super(message);
        }
    }

    class DailyLimitExceededException extends Exception {
        public DailyLimitExceededException(String message) {
            super(message);
        }
    }


