import java.util.Scanner;
public class Main{
  public static Scanner userInput = new Scanner(System.in);
  public static void main(String[] args){
    System.out.println("Как тебя зовут?\n :");
    String name = userInput.next();
    Player p = new Player(name,100,100);
    Character[] guineaPigs = {new Character("Даня",50),
      new Character("Тимур",67),
      new Character("Тимофей",31),
      new Character("Данияр",50)};

    String inputWord;
    boolean running = true;
    int potion;
    while(running){
      inputWord = userInput.next();
      switch(inputWord){
        case "quit":
          running = false;
          break;
        case "list":
          for (int i=0;i<guineaPigs.length;i++){
            System.out.println(i + ". " + guineaPigs[i].toString());
          } break;
        case "inv":
          for(int i = 0;i<8;i++){
            System.out.println(i + ". " + p.getItem(i).getName());
          }
          System.out.println(p.toString());
          System.out.println("$"+p.getMoney());
          break;

        case "shop":
          System.out.println("$"+p.getMoney());
          for (int i = 0;i<Material.MATERIALS.length;i++){
            System.out.println(i + ". " + Material.MATERIALS[i].toString());
          }
          break;
        case "buy":
          int item = userInput.nextInt();
          if (item>0&&item<=Material.MATERIALS.length){
            p.buy(Material.MATERIALS[item]);
            System.out.println("куплен "+Material.MATERIALS[item].getName());
          } else{
            System.out.println("укажите реальный id покупки");
          } break;
        case "use":
          potion = userInput.nextInt();
          int person = userInput.nextInt();
          if (person>=0&&person<guineaPigs.length){
            p.use(potion,guineaPigs[person]);
          }
          break;
        case "mix":
          int a = userInput.nextInt();
          int b = userInput.nextInt();
          p.mix(a,b);
          break;
        case "sell":
          p.sell(userInput.nextInt());
        case "drink":
         potion = userInput.nextInt();
         p.use(potion);
        case "help":
         System.out.println("list - список персонажей\ninv - инвентарь\nshop - показывает доступные материалы покупки\nbuy <id материала> - покупка ингредиента для зелья\nsell <id предмета в инвентаре> - продать предмет\nmix <id 1 предмета в инвентаре> <id 2 предмета в инвентаре> - сварить зелье из 2 любых ингредиентов(зелья тоже ингредиенты)\nuse <id зелья в инвентаре> <id персонажа> - применить зелье на персонаже\ndrink <id зелья в инвентаре> - выпить зелье самому\nhelp - вызвать это сообщение");
      }

    }

  }
}
