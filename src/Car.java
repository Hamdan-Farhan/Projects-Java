
public class Car
{

    short speed;
    short color;
    boolean nitroSpeed;
    short model;

    void turn()
    {
        System.out.println(speed + " turning !");
    }

    void accelerate()
    {
        System.out.println(color + " accelerating !");
    }

    void brake()
    {
        System.out.println(nitroSpeed + " braking !");
    }

    void boost()
    {
        System.out.println(model + " boosting !");
    }


}
