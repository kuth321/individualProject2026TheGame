public enum Effect{
  POISON("poisoned"){
    @Override 
    public void apply(Character c) {
        super.apply(c);
        c.setHealth(c.getHealth()-20);
        c.setStatus(Status.POISONED);
    }
  },
  HEALING("feels healthier"){
    @Override
    public void apply(Character c) {
        super.apply(c);
        c.setHealth(c.getHealth()+20);
    }
  },
  POLIMORPHING("became a frog"),
  ACCELERATING("feels fast"),
  INVISIBILITY("became invisible for a minute"),
  LEVITATING("started flying"),
  SHRINKING("became as small as a mouse"),
  GROWING("grew taller than a tower"),
  STONE_SKIN("turned into a statue for a minute"),
  FIRE_BREATH("started breathing fire"),
  FROST_AURA("became surrounded by frost"),
  BLINKING("teleported a few steps away"),
  GHOST_FORM("became a ghost for a minute"),
  MIND_READING("started hearing nearby thoughts"),
  TIME_SLOWING("slowed time around itself"),
  IMMORTALITY("BECAME IMMORTAL"){
    @Override
    public void apply(Character c) {
        super.apply(c);
        c.setHealth(100);
    }
  }
  ;

  public String description;

  private Effect(String description){
    this.description = description;
  }
  public void apply(Character c){
    c.setEffect(this);
  }

}
