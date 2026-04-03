import java.util.Random;

public class Character {
    //面向OOP，定义一个角色类，包含属性和方法
    //类、对象、属性、方法、封装、继承、多态
    //属性：名字、生命值、攻击力、防御力、暴击、格挡、闪避等
    protected String name;
    protected int maxhp;//max hp
    protected int hp;//current hp
    protected int atk;
    protected int def;//defense
    protected int crit;//Critical hit chance
    protected int block;//Block chance
    protected int healChance;//Heal chance
    protected int potionCount;//Potion count
    protected boolean defendBonus;//Defend bonus for next turn
    protected int maxMp;
    protected int mp;

    protected Random rand = new Random();//随机数生成器，用于攻击、暴击、格挡等随机事件

    //构造方法:赋予初始值
    public Character(String name, int maxhp,int maxMp, int atk, int def, int crit, int block, int healChance, int potionCount,boolean defendBonus) {
        this.name = name;
        this.maxhp = maxhp;
        this.hp = maxhp; //当前生命值初始为最大生命值
        this.atk = atk;
        this.def = def;
        this.crit = crit;
        this.block = block;
        this.healChance = healChance;
        this.potionCount = potionCount;
        this.defendBonus = defendBonus;
        this.maxMp = maxMp;
        this.mp = maxMp;
    }

    public boolean IsDead() {
        return this.hp <= 0;
    }

    public void Injure(int damage) {
        //伤害计算
        //block\dodgr
        //初始伤害=攻击力-防御力
        int firstDamage = damage - this.def;
        if (firstDamage < 0) {
            firstDamage = 0;//伤害不能为负数
        }
        //格挡
        int blockRoll = rand.nextInt(100);
        if (blockRoll < this.block) {
            System.out.println(this.name + "格挡了攻击！");
            firstDamage = firstDamage / 2;
        }
        //暴击
        int critRoll = rand.nextInt(100);
        if (critRoll < this.crit) {
            System.out.println("暴击伤害翻倍");
            firstDamage = firstDamage * 2;
        }

        this.hp = this.hp - firstDamage;
        System.out.println(this.name + "受到了 " + firstDamage + " 点伤害");

        if (this.hp > 0 && this.hp < this.maxhp * 0.3 && this.healChance > 0) {
            System.out.println(this.name + "濒临死亡了！");
            this.heal();
        }
        if(this.defendBonus == true){
            this.def = this.def - 10;//防御加成只持续一次
            this.defendBonus = false;
        }
    }


    public void attack(Character target) {
        System.out.println(this.name + "发动了攻击");
        int finalDamage = this.atk;
        target.Injure(finalDamage);
    }

    public void heal() {
        //濒死重生

        if (this.healChance <= 0) {
            return;
        }
        this.hp = this.hp + 50;
        System.out.println("濒临死亡," + name + "回复了血量");

        this.healChance--;

        if (this.hp > this.maxhp) {
            this.hp = this.maxhp;
        }
    }

    public void showStatus() {
        System.out.println("目前血量:" + this.hp + "/" + this.maxhp+
                "目前蓝量" + this.mp + "/" + this.maxMp);
    }

    public void MagicAttack(Character target) {
        if (this.mp < 20) {
            System.out.println("蓝量不足，无法使用魔法攻击！");
            return;
        }
        System.out.println(this.name + "发动了魔法攻击");
        int magicDamage = this.atk + 20; // 魔法攻击比普通攻击更强
        this.mp = this.mp - 20; // 使用魔法攻击消耗蓝量
        target.Injure(magicDamage);
    }

    public void usePotion() {
        if (this.potionCount <= 0) {
            System.out.println("没有药水了！");
            return;
        }
        this.hp = this.hp + 30;
        System.out.println(name + "使用了一瓶药水，回复了30点血量");
        this.potionCount--;
        if (this.hp > this.maxhp) {
            this.hp = this.maxhp;
        }
    }

    public void Denfend() {
            System.out.println(name + "选择了防御，下一次受到的伤害将减少10点");
            this.def = this.def + 10;
            this.defendBonus = true;
    }
}

