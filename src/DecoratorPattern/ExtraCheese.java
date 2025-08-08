package DecoratorPattern;

public class ExtraCheese extends ToppingDecotator{
    BasePizza basePizza;

    public ExtraCheese(BasePizza pizza){
        this.basePizza=pizza;
    }
    @Override
    public int cost() {
        return this.basePizza.cost()+10;
    }
}
