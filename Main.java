import java.util.ArrayList;
import java.util.Scanner;

public  class Main {
    public  static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //实例化对象
        Character Hero = new Character("勇者",150,50,40,20,10,20,1,1,true);
        Character slime = new Character("魔物",200,50,50,20,5,30,1,0,true);

        Character hero1 = new Warrior("亚瑟");
        Character hero2 = new Magicer("梅林");

        //多态的集合
        ArrayList<Character> team = new ArrayList<>();
        team.add(hero1);
        team.add(hero2);

        //选择你的职业


        System.out.println("战斗开始了");

        int round = 1;

        while(!Hero.IsDead()&& !slime.IsDead()){
            System.out.println("第" + round + "回合");
            //展示血量
            System.out.println("勇者");
            Hero.showStatus();
            System.out.println("魔物");
            slime.showStatus();

            //战斗菜单
            System.out.println("请选择你的行动");
            System.out.println("1.攻击");
            System.out.println("2.魔法攻击");
            System.out.println("3.使用药水");
            System.out.println("4.防御");
            System.out.println("5.逃跑");

            int choice = sc.nextInt();
            //分支控制
            switch (choice){
                case 1:
                    Hero.attack(slime);
                    break;
                case 2:
                    Hero.MagicAttack(slime);
                    break;
                case 3:
                    Hero.usePotion();
                    break;
                case 4:
                    Hero.Denfend();
                    break;
                case 5:
                    System.out.println("你选择了逃跑，战斗结束");
                    System.out.println("勇者仍需努力");
                    sc.close();
                    return;
                default:
                    System.out.println("无效的选择，勇者愣在原地了");
                    break;
            }

            if(slime.IsDead()){
                break;
            }

            //魔物反击
            slime.attack(Hero);

            round++;

        }
        System.out.println("\n战斗结束");
        if(!Hero.IsDead()){
            System.out.println("恭喜你击败了魔物");
        }
        else{
            System.out.println("勇者仍需努力");
        }

        sc.close();
    }
}