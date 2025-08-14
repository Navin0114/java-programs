package DAY7;

public class staticmethod{ 

	static {
		System.out.println("MOUNT ZION");
	}
	int a=10;
	static String s="Sundar";
		public void method(String s) {
		System.out.println(s);
	}
		public static void smethod(int a) {
		System.out.println(a);
	}
	public static void main(String[] args) {
		staticmethod aa=new staticmethod();
		aa.method(s);
		staticmethod.s="Navin";
		aa.method(s);
		smethod(69);
	}

}
