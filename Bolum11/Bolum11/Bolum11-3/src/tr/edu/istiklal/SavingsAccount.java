package tr.edu.istiklal;

public class SavingsAccount extends Account {

    public SavingsAccount(int id,double balance){
        super(id,balance);
    }
    @Override
    public void withdraw(double amount) {
         if(amount>getBalance()){
             System.out.println("Hesabında bu kadar para yok çekemezsin");
         }
         else{
             setBalance(getBalance()-amount);
         }
    }
        @Override
        public String toString(){
            return  "tasaruf hesabı "+super.toString();
        }
}
