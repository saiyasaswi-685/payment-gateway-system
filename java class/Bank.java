
    class InsufficientBalanceException extends Exception{
        public InsufficientBalanceException(){
            super();
        }
        public InsufficientBalanceException(String msg){
            super(msg);
        }
    }
    class Bank{
        String acno,custName;
        double balance;
        public Bank(String acno,String custName, double balance){
            this.acno = acno;
            this.custName = custName;
            this.balance = balance;
        }
        public void displayCustInfo(){
            System.out.println("Acno ->"+acno);
            System.out.println("Cust Name ->"+custName);
            System.out.println("Balance =>"+balance);
        }
        public void withdraw(double amt)throws InsufficientBalanceException{
            if(balance - amt <500)
            throw new InsufficientBalanceException("Minimum amount is 500 to maintain an account");
            balance = balance - amt;
        }
    
        public static void main(String[] args)throws InsufficientBalanceException {
            Bank cust1 = new Bank("343191884652862","Rajesh",5000);
            cust1.displayCustInfo();
            try{
            cust1.withdraw(4600);
            }
            catch(InsufficientBalanceException ie){
                System.out.println(ie);
            }
            cust1.displayCustInfo();
        }
    }
