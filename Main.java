package sandbox;

import java.lang.reflect.Method;

public class Main {

	//メソッド名と引数の型を指定してメソッドを取り出し、インスタンスと引数の値を指定して実行する
	public static void main(String[] args) throws Exception {

		//後に使う引数
		Integer num = 5;

		//メソッド名
		String methodName = "method1";

		//引数の型
		//クラス型の場合に限り、num.getClass()でも取得できる
		//Class.forName("java.lang.Integer")でも取得できる
		//インタフェースなどはclassに当たるものが無いため、直接の取得ができない
		Class<Integer> c = Integer.class;

		//呼び出すためのインスタンス
		MethodHolder holder = new MethodHolder();

		//メソッド名と引数の型からメソッドを取得する
		//MethodHolder.classは、holder.getClass()でも代替できる
		Method method = MethodHolder.class.getMethod(methodName, c);

		//インスタンスと引数を渡し、メソッドを実行する
		//また、staticメソッドに限りインスタンスにnullを指定できる
		method.invoke(holder, num);

	}
}
