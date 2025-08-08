package DecoratorPattern;

public class Mushroom extends ToppingDecotator{
    BasePizza basePizza;

    public Mushroom(BasePizza pizza){
        this.basePizza=pizza;
    }
    @Override
    public int cost() {
        return this.basePizza.cost()+15;
    }
}
