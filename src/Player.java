
public class Player
{

    String name;
    short age;
    short rank;

    Player(String name, short age, short rank)
    {
       this. name = name;
       this. age = age;
        this.rank = rank;
    }

    void pass()
    {
        System.out.println(name + " passing !");
    }

    void shoot()
    {
        System.out.println(age + " shooting !");
    }

    void jump()
    {
        System.out.println(rank + " jumping !");
    }

}
