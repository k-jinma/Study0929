
public class Student {
	int no; // 学籍番号
	String name; // 氏名
	int score; // 点数
	String address; // 住所
	
	int saifu; // 財布の中身
	
	// コンストラクタという特殊なメソッド（日本語では「構築者」）
	Student(int no, String name, int score, String address) {
		this.no = no;
		this.name = name;
		this.score = score;
		this.address = address;

	}
	
	Student(int no, String name,String address) {
		this.no = no;
		this.name = name;
		this.address = address;

	}

	Student(){
		
	}
	
	// メソッド
	// 戻り値のデータ型 メソッド名(引数) { 
	//     処理;
	// }

	void displayInfo() {
		System.out.println("--------------");
		System.out.println("学籍番号：" + no);
		System.out.println("氏名：" + name);
		System.out.println("点数：" + score);
		System.out.println("--------------");
	}
	
	void study() {
		System.out.println(name + "は、勉強します");
	}
	
	void study(int money) {
		if( money >= 10000 ) {
			System.out.println(name + "は、勉強します");
		} else {
			System.out.println(name + "は、遊びます");
		}
	}
	
	void study(int money, String message ) {
		
	}
	
	int otsukai(int money) {
		System.out.println(name + "は、お使いに行きます");
		int price = 120; // 商品の値段
		money = money - price;
		
		this.saifu = money / 2; // お釣りの半分はお駄賃としてかえす
		int okaeshi = money / 2;
		
		return okaeshi;
	}
	
	int otsuri(int money, int price) {
		
		int otsuri = money - price;
		return otsuri;
	}
	
	int otsuri(int money, String message) {

		return 0;
	}
	
	int otsuri(String message, int money) {

		return 0;
	}
	

}




