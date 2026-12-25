public class Character{
  protected int health;
  public final int MAX_HEALTH = 100;
  protected Effect effect = null;
  protected Status status = Status.ALIVE;
  protected String name;
  public Character(String name,int health){
    this.name = name;
    if (health <= MAX_HEALTH){
      this.health = health;
    } else{
      this.health = MAX_HEALTH;
    }
  }
  public String getName(){
    return name;
  }
  public void setEffect(Effect effect){
    this.effect = effect;
  }
  public Effect getEffect(){
    return effect;
  }
  public void setHealth(int health){
    if (health > MAX_HEALTH){
      this.health = MAX_HEALTH;
    } else if (health < 0){
      this.health = 0;
      status=Status.DEAD;
    } else{
      this.health = health;
    }
  }
  public int getHealth(){
    return health;
  }
  public void setStatus(Status status){
    this.status = status;
  }
  public Status getStatus(){
    return status;
  }
  @Override
  public String toString(){
    return name + " hp:" + getHealth() + " " + getStatus().name();
  }
}

