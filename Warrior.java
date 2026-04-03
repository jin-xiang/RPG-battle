public class Warrior extends Character {
    public  Warrior(String name) {
        super(name,200,0,30,20,10,1,0,1,true);
    }
    @Override
    public void attack(Character target){
        System.out.println("战士冲了上去");

        if(rand.nextInt(100)<30){
            System.out.println("触发双倍物理攻击");
            target.Injure(this.atk*2);
        }else{
            target.Injure(this.def);
        }

    }
}
