public class Account {
    private float income;

    Account(float income)
    {
        this.income = income;
    }

    public void deposit(float value)
    {
        if(value > 0)
        {
        System.out.printf("Depositing %f", value);
        income += value;
        }
        else
        {
            System.out.println("The value is better than 0");
        }
    }    

    public void withdraw(float value)
    {
        if(value > 0)
        {
            System.out.printf("Withdrawing %f", value);
            income -= value;
        }
        else()
        {
            System.out.println("Erro in withdraw the money");
        }
    }

    
}
