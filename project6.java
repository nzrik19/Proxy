interface Payment {
  void processPayment(double amount);
}

class BankAccount implements Payment {
  private String ownerName;
  private double balance;

  public BankAccount(String ownerName, double initialBalance) {
      this.ownerName = ownerName;
      this.balance = initialBalance;
  }

  @Override
  public void processPayment(double amount) {
      if (balance >= amount) {
          balance -= amount;
          System.out.printf("Оплата успішна! З рахунку %s знято %.2f грн. Залишок: %.2f грн.\n", 
                            ownerName, amount, balance);
      } else {
          System.out.println("Відмовлено: Недостатньо коштів на рахунку!");
      }
  }
}

// Банківський чек, що виступає замісником рахунку
class BankCheck implements Payment {
  private BankAccount realAccount;
  private double checkAmount;
  private boolean isSigned;

  public BankCheck(BankAccount account, double amount) {
      this.realAccount = account;
      this.checkAmount = amount;
      this.isSigned = false; 
  }

  public void signCheck() {
      this.isSigned = true;
      System.out.println("Чек на суму " + checkAmount + " грн успішно підписано.");
  }

  @Override
  public void processPayment(double amount) {
      System.out.println("\n--- Обробка чека на суму " + amount + " грн ---");
      
      if (!isSigned) {
          System.out.println("Помилка: Чек не дійсний без підпису!");
          return;
      }

      if (amount != checkAmount) {
          System.out.println("Помилка: Сума операції не співпадає з номіналом чека!");
          return;
      }

      System.out.println("Перевірки пройдено. Звернення до банку...");
      realAccount.processPayment(amount);
  }
}

public class project6 {
  public static void main(String[] args) {
      BankAccount myAccount = new BankAccount("User", 10000.0);

      Payment unsignedCheck = new BankCheck(myAccount, 2000.0);
      unsignedCheck.processPayment(2000.0);

      
      BankCheck modifiedCheck = new BankCheck(myAccount, 1500.0);
      modifiedCheck.signCheck();
      modifiedCheck.processPayment(2000.0); 


      BankCheck validCheck = new BankCheck(myAccount, 3500.0);
      validCheck.signCheck();
      validCheck.processPayment(3500.0);

      
      BankCheck largeCheck = new BankCheck(myAccount, 8000.0);
      largeCheck.signCheck();
      largeCheck.processPayment(8000.0);
  }
}