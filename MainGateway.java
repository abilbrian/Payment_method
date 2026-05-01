public class MainGateway {
    public static void main(String[] args) {

        // UPCASTING: objek EWallet & CreditCard disimpan sebagai tipe Payment
        Payment[] payments = {
            new EWallet(),     // upcasting
            new CreditCard()   // upcasting
        };

        // Looping untuk polymorphism
        for (Payment p : payments) {
            p.process(100000);

            // Mengecek apakah objek aslinya EWallet
            if (p instanceof EWallet) {

                // DOWNCASTING: mengubah kembali ke tipe asli (EWallet)
                EWallet e = (EWallet) p;

                e.inputPin();
            }
        }
    }
}