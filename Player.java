public class Player extends Character{
  protected int money;
  private Ingredient[] inventory = new Ingredient[8];
  public Player(String name,int health, int money){
    super(name,health);
    this.money = money;
    for (int i=0;i<inventory.length;i++){
      inventory[i]=Material.NOTHING;
    }
  }
  public int getMoney(){
    return money;
  }
  public Ingredient getItem(int id){
    if (id>=inventory.length||id<0){
      return null;
    }
    return inventory[id];
  }
  public void mix(int a, int b){
    if (a<inventory.length || b<inventory.length){
      inventory[a]=inventory[a].mix(inventory[b]);
      inventory[b]=Material.NOTHING;
    }
  }
  public void buy(Material purchase, int slot){
    if (money >= purchase.getCost()&&0<=slot&&slot<inventory.length){
      money-=purchase.getCost();
      inventory[slot]=purchase;
    }
  }
  public void buy(Material purchase){
    for (int i = 0; i<inventory.length;i++){
      if (inventory[i]==Material.NOTHING){
        buy(purchase,i);
        break;
      }
    }
  }

  public void use(int slot,Character c){
    if (slot<inventory.length&&slot>=0){
      if (inventory[slot] instanceof Potion){
        Potion potion = (Potion) inventory[slot];
        potion.apply(c);
      }
    }
  }
  public void use(int slot){
    use(slot,this);
  }
  public void sell(int slot){
    if (slot<inventory.length&&slot>=0){
      if(inventory[slot] instanceof Potion){
        money+= 30;
      } else if (inventory[slot] instanceof Material){
          Material material = (Material) inventory[slot];
          money += (int) material.getCost()*0.8;
      }
    }
  }
}
