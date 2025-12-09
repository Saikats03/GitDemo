package Pratice;
class Rectangle{
    int length;
    int breadth;
    public int getlength(){
        return length;
    }
    public void setlength(int length){
        this.length=length;
    }
    public int getbreadth(){
        return breadth;
    }
    public void setbreadth(int breadth){
        this.breadth=breadth;
    }

    Rectangle(){
        System.out.println("This is Rectangle class parametrized constructor");
    }

    public int area(){
        return length*breadth;
    }
}
class Cuboid extends Rectangle{
    int height;
    public int getheight(){
        return height;
    }
    public void setheight(int height){
        this.height=height;
    }
    
    Cuboid(){
        super();
        System.out.println("This is Cuboid class parametrized constructor");
    }
    public int volume(){
        return length*breadth*height;
    }

}

public class AreaVol {
    public static void main(String[] args) {
        Cuboid obj=new Cuboid();
        obj.setlength(5);
        obj.getlength();
        obj.setbreadth(4);
        obj.getbreadth();
        obj.setheight(8);
        obj.getlength();
        System.out.println(obj.area());
        System.out.println(obj.volume());

    }
}
