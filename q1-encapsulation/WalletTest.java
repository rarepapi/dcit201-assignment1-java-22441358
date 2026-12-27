  //Name: Samuel adriel Papa Nii Tettey
    //Student ID: 22441358
    //Question: 1 - Encapsulation




public class WalletTest {


    public static void main(String[] args) {


        // Create two wallet objects
        MoMoWallet wallet1 = new MoMoWallet(
                "Papa Nii", "0558306464", "1234");


        MoMoWallet wallet2 = new MoMoWallet(
                "Jayson Tettey", "0531101205", "5678");




        // 1. Test a valid deposit
        System.out.println("Valid deposit: " +
                wallet1.deposit(7000));




        // 2. Test an invalid deposit
        System.out.println("Invalid deposit: " +
                wallet1.deposit(-500));




        // 3. Test withdrawal with wrong PIN
        System.out.println("Wrong PIN withdrawal: " +
                wallet1.withdraw(500, "9999"));




        // 4. Test a successful withdrawal
        System.out.println("Successful withdrawal: " +
                wallet1.withdraw(1000, "1234"));




        // 5. Test transfer between wallets
        System.out.println("Successful transfer: " +
                wallet1.transfer(wallet2, 500, "1234"));




        // 6. Test withdrawal larger than balance
        System.out.println("Withdrawal above balance: " +
                wallet1.withdraw(6000, "1234"));




        // 7. Test withdrawal exceeding daily limit
        System.out.println("Withdrawal above daily limit: " +
                wallet1.withdraw(4500, "1234"));




        // 8. Test changing PIN
        System.out.println("PIN change: " +
                wallet1.changePin("1234", "4321"));




        // Test the new PIN
        System.out.println("Withdrawal with new PIN: " +
                wallet1.withdraw(200, "4321"));




        // 9. Test invalid phone number
        try {
            MoMoWallet invalidWallet = new MoMoWallet(
                    "Invalid User", "1234567890", "1111");


        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone number caught: "
                    + e.getMessage());
        }




        // Display both wallets
        System.out.println("\n--- FINAL WALLET DETAILS ---");


        System.out.println(wallet1);
        System.out.println(wallet2);


        // Display transaction counts
        System.out.println("Wallet 1 transactions: "
                + wallet1.getTransactionCount());


        System.out.println("Wallet 2 transactions: "
                + wallet2.getTransactionCount());
    }
}\