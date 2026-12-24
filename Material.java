public class Material extends Ingredient{
  private String name;
  private int cost;
  final public static Material NOTHING = new Material(0,"ничего",0);
  final public static Material FLOWER = new Material(13, "цветочек", 12);
  final public static Material STONE = new Material(15,"камешек",6);
  final public static Material WING = new Material(7,"крыло летучей мыши",16);
  final public static Material BONE = new Material(11,"кость",13);
  final public static Material[] MATERIALS = {NOTHING,FLOWER,STONE,WING,BONE};

  private Material(int id,String name, int cost){
    super(id);
    this.name = name;
    this.cost = cost;
  }
  public String getName(){
    return name;
  }
  public int getCost(){
    return cost;
  }
  @Override 
  public String toString(){
    return name +" $"+cost;
  }
}
