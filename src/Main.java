
/*
 * クラス：
 * 	メンバー
 * 　　フィールド
 * 　　メソッド
*/

class Main {
	
	// メンバー（フィールド）
	

	// メンバー（メソッド）
	public static void main(String[] args) {
		
		// 成績管理システム
		Student stu1 = new Student(1,"山田太郎",80,"東京都");	
		
		Student stu2 = new Student(2,"山田花子",90,"神奈川県");
		
		Student stu3 = new Student(3,"山田次郎","大阪府");
		
		Student stu4 = new Student();
		
		// 出力
		stu1.displayInfo();
		stu2.displayInfo();
		stu3.displayInfo();
		
		stu1.study();
		stu2.study(1000);
		stu3.study(10000,"お願いだから勉強してください");

		Teacher t1 = new Teacher();
		
		t1.saifu =  stu1.otsukai(1000);

		

	}

}
