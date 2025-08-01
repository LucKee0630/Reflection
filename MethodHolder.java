package sandbox;

//とりあえずメソッドを持つだけのクラス
public class MethodHolder {

	//メソッドその1
	//与えられた整数をそのまま出力する
	//プリミティブ型ではgetMethodで取れないためクラス型としている
	public void method1(Integer num) {
		System.out.println(num);
	}

	//メソッドその2
	//与えられた整数を2倍にして出力する
	public void method2(Integer num) {
		System.out.println(num * 2);
	}

}
