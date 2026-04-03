public class Magicer extends  Character{
    public  Magicer(String name){
        super(name,100,100,10,10,30,10,0,1,true);
    }
    @Override
    public void attack(Character target){
        System.out.println("法师拿起来魔杖");
        if(this.mp >= 20){
            this.mp -= 20;
            System.out.println("法师魔力充盈 火球术！");
            target.Injure(this.atk * 5);
        }else{
            System.out.println("法师魔力耗尽");
            target.Injure(this.atk);
        }
    }
}
