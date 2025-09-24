public class Pizza {
    // private static int guest = 0;
    private  static int pizzaPack = 1;
    private static int slicesRemaining = 0;
    private static int sumPizza = 0;
    private static int price;

  
        public void setSumPizzaLeft(int pizzaPerPack ){
            this.pizzaPack  = pizzaPerPack ;
        }
          public int getSumPizzaLeft(){
            return pizzaPack ;
          }
            public void setSlicesRemaining(int slicesRemaining){
                this.slicesRemaining = slicesRemaining;
            }
               public int getSlicesRemaining(){
                return slicesRemaining;
               }
                 public void setSumPizza(int sumPizza){
                    this.sumPizza = sumPizza;
                 }
                    public int getSumPizza(){
                        return sumPizza;
                    }
                      public void setPrice(int price){
                        this.price = price;
                      }
                        public int getPrice(){
                            return price;
                        }


     public static String pizzaCalculationForCaseOne(int guest){

                if (guest <= 4){
                    slicesRemaining = (pizzaPack  * 4) - guest; 
                    return "The remaining pizza is: "+ slicesRemaining+ " your price is: "+ (pizzaPack *2500);
                }
                else{
                  sumPizza = (guest / 4) + 1;
                     slicesRemaining = (sumPizza * 4) - guest;

                     price = (sumPizza * 2500);  
                     return "The remaining pizza is:"+ slicesRemaining+ " your price is: "+ price ;
                }
          
                
     }   
       public static String pizzaCalculationForCaseTwo(int guest) {
                if (guest <= 6){
                    slicesRemaining = (pizzaPack * 6) - guest;
                    return "The remaining pizza is: " + slicesRemaining+ "Your price is: "+ (pizzaPack * 2900);
                } else{
                    sumPizza = (guest / 6) + 1;
                    slicesRemaining = (sumPizza * 4) - guest;

                    price = (sumPizza * 2900);
                    return "The remaining pizza is:"+ slicesRemaining+ " your price is: "+ price ;
                }
            }
                 public static String pizzaCalculationForCaseThree(int guest){
                        if (guest <= 8){
                            slicesRemaining = (pizzaPack * 8) - guest;
                            return "The remaining pizza is: " + slicesRemaining+ "Your price is: "+ (pizzaPack * 3900);
                            }else{
                             sumPizza = (guest / 8)+ 1;
                              slicesRemaining = (sumPizza * 8) - guest;
                             return "The remaining pizza is: " + slicesRemaining+ "Your price is: "+ price;
                        }
                        
                 }

                  public static String pizzaCalculationForCaseFour(int guest){
                        if (guest <= 12){
                            slicesRemaining = (pizzaPack * 12) - guest;
                            return "The remaining pizza is: " + slicesRemaining+ "Your price is: "+ (pizzaPack * 5200);
                            }else{
                             sumPizza = (guest / 12)+ 1;
                              slicesRemaining = (sumPizza * 12) - guest;
                             return "The remaining pizza is: " + slicesRemaining+ "Your price is: "+ price;
                        }
                 }
                    
       }       
               
