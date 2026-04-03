import java.util.Scanner;
import java.util.Random;
//while循环、变量更新、条件判断、控制台输入输出
public class TextBattle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. 定义角色属性
        //随机数——攻击力、暴击率、格挡等因素
        int playerHp = 100;
        Random rand = new Random();
        int playerRandomAtk = rand.nextInt(20) + 10; // 玩家攻击力在15-25之间随机
        //int playerAtk = 20;

        int slimeHp = 60;
        Random rand2 = new Random();
        int slimeRandomAtk = rand2.nextInt(15) + 5;
        //int slimeAtk = 15;

        System.out.println("====== 战斗开始 ======");
        System.out.println("你遭遇了野生史莱姆！");

        // 2. 核心战斗循环：只要双方都活着，就继续打
        int round = 1;
        while (playerHp > 0 && slimeHp > 0) {
            System.out.println("\n--- 第 " + round + " 回合 ---");
            System.out.println("【玩家 HP】: " + playerHp + "  |  【史莱姆 HP】: " + slimeHp);
            System.out.println("输入任意内容并按回车发起攻击...");
            scanner.next(); // 等待玩家输入，模拟游戏节奏

            // 玩家攻击怪物
            slimeHp = slimeHp - playerRandomAtk;
            System.out.println("-> 你劈砍了史莱姆，造成了 " + playerRandomAtk + " 点伤害！");

            // 判断怪物是否死亡，如果死了就跳出循环
            if (slimeHp <= 0) {
                break;
            }

            // 怪物反击玩家
            playerHp = playerHp - slimeRandomAtk;
            System.out.println("-> 史莱姆撞击了你，造成了 " + slimeRandomAtk + " 点伤害！");

            round++;
        }

        // 3. 结算胜负
        System.out.println("\n====== 战斗结束 ======");
        if (playerHp > 0) {
            System.out.println("恭喜！你击败了史莱姆！");
        } else {
            System.out.println("胜败乃兵家常事，你倒下了...");
        }

        scanner.close();
    }
}