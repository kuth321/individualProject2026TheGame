public abstract class Ingredient{

  protected byte id;
  public Ingredient(int id){
    this.id = (byte) id;
  }

  public Potion mix(Ingredient ingredient){
    if (this.id != ingredient.id){
      return new Potion(this.id^ingredient.id);
    }
    return new Potion(this.id);
  }
  abstract public String getName();
  
}
