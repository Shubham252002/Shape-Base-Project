package shapeBasedProject;

public interface Shape {
	//java8 feature: default method
	public default void rotate() {
		System.out.println("rotate shape");
		run();
	}
	public default void test() {
		System.out.println("test shape");
		run();
	}
	//java8 feature: static method
	public static void demo() {
		System.out.println("demo method");
		check();
	}
	
	public static void start() {
		System.out.println("start method");
		check();
	}
	//java9 feature: private method
	private void run() {
		System.out.println("run method");
	}
	
	private static void check() {
		System.out.println("check method");
	}

}
