package projects.soundequipment;

public class Rental {
    int max = 5;
    int counter;
    RentalItem[] itemlocacao;
    Client cliente;
   
    Rental(Client cliente)
    {
        this.cliente = cliente;
        itemlocacao = new RentalItem[max];
            }

    void addItem(Equipment equipament, int days)
    {
        if(counter >= max)
        {
            throw new IllegalArgumentException("The quantity of itens have to be <= 5");
        }
        else{
        itemlocacao[counter] = new RentalItem(equipament, days);
        counter++;
        System.out.println("Item adicionado!");
        }
    }
    double totalDaily(int days, int loop)
    {
        
        return itemlocacao[loop].equipament.calcularLocacao(days);
    }
    double total()
    {
        double total = 0;

        for(int i = 0; i < counter; i++)
        {
            total += totalDaily(this.itemlocacao[i].days, i);
        }
        return total;
    }
    public void list()
    {
        System.out.println("Client name: " + cliente.name);
        for(int i = 0; i < counter; i++)
        {
        System.out.printf("Id do Produto: %d\nNome do produto: %s\nValor Total da Locacao: %.2f\n", itemlocacao[i].equipament.getId(), itemlocacao[i].equipament.getName(), totalDaily(itemlocacao[i].days, i));
        }
    }
    
}