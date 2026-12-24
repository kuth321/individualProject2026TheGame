public class Potion extends Ingredient{

  private Effect effect;
  public Potion(int id){
    super(id);
    effect = Effect.values()[id];
  }
  public void apply(Character c){
    effect.apply(c);
  }
  @Override
  public String getName(){
    return "Зелье";
  }

}
  

