package tr.edu.istiklal;

public class CheckingAccount extends Account{
    private double overdraftLimit;

    public CheckingAccount(int id,double balance,double overdraftLimit){
        super(id, balance);
        this.overdraftLimit=overdraftLimit;
    }
    @Override
    public void withdraw(double amount) {
        if(getBalance()-amount < -overdraftLimit){
            System.out.println("limiti aşıyor");
        }
        else{
            setBalance(getBalance()-amount);
        }
    }

    @Override
    public String toString() {
        return "çek hesabı\n"+super.toString()+"kredili mevduat limiti"+overdraftLimit;
    }
}
