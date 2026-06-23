interface HumanBehavior{
	static int hp;
	public abstract void consumHp();
}
interface HumanBrain{
	static int mp;
	public abstract void comsumMp();
}

class InterfacePrcatics implements HumanBehavior, HumanBrain{
	int full_hp; int full_mp;
	InterfacePrcatics(){
		this.full_hp= 100;
		this.full_mp= 100;
	} 

	@Override
	public int consumHp(){
		super.hp= 10;
		int remained= full_hp - super.hp;
		System.out.println(remained);
	}

	@Override
	public int comsumMp(){
		super.mp= 40;
		int remained= full_mp - super.mp;

		System.out.println(remained);
	}
}
