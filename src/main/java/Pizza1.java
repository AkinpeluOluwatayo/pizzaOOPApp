public class Pizza1 {

    private int pizzaPack = 1;
    private int slicesRemaining = 0;
    private int sumPizza = 0;
    private int price;

    public void setPizzaPack(int pizzaPack) {
        this.pizzaPack = pizzaPack;
    }

    public int getPizzaPack() {
        return pizzaPack;
    }

    public void setSlicesRemaining(int slicesRemaining) {
        this.slicesRemaining = slicesRemaining;
    }

    public int getSlicesRemaining() {
        return slicesRemaining;
    }

    public void setSumPizza(int sumPizza) {
        this.sumPizza = sumPizza;
    }

    public int getSumPizza() {
        return sumPizza;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getPrice() {
        return price;
    }

    public String pizzaCalculationForCaseOne(int guest) {
        if (guest <= 4) {
            slicesRemaining = (pizzaPack * 4) - guest;
            price = pizzaPack * 2500;
            return "The remaining pizza is " + slicesRemaining + ". Your price is: " + price;
        } else {
            sumPizza = (guest / 4) + 1;
            slicesRemaining = (sumPizza * 4) - guest;
            price = sumPizza * 2500;
            return "The remaining pizza is " + slicesRemaining + ". Your price is: " + price;
        }
    }

    public String pizzaCalculationForCaseTwo(int guest) {
        if (guest <= 6) {
            slicesRemaining = (pizzaPack * 6) - guest;
            price = pizzaPack * 2900;
            return "The remaining pizza is " + slicesRemaining + ". Your price is: " + price;
        } else {
            sumPizza = (guest / 6) + 1;
            slicesRemaining = (sumPizza * 6) - guest;
            price = sumPizza * 2900;
            return "The remaining pizza is " + slicesRemaining + ". Your price is: " + price;
        }
    }

    public String pizzaCalculationForCaseThree(int guest) {
        if (guest <= 8) {
            slicesRemaining = (pizzaPack * 8) - guest;
            price = pizzaPack * 3900;
            return "The remaining pizza is " + slicesRemaining + ". Your price is: " + price;
        } else {
            sumPizza = (guest / 8) + 1;
            slicesRemaining = (sumPizza * 8) - guest;
            price = sumPizza * 3900;
            return "The remaining pizza is " + slicesRemaining + ". Your price is: " + price;
        }
    }

    public String pizzaCalculationForCaseFour(int guest) {
        if (guest <= 12) {
            slicesRemaining = (pizzaPack * 12) - guest;
            price = pizzaPack * 5000;
            return "The remaining pizza is " + slicesRemaining + ". Your price is: " + price;
        } else {
            sumPizza = (guest / 12) + 1;
            slicesRemaining = (sumPizza * 12) - guest;
            price = sumPizza * 5000;
            return "The remaining pizza is " + slicesRemaining + ". Your price is: " + price;
        }
    }
}
