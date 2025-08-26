package textcode;

public class MathOps {
	public static void main(String[] args) {
		//classname obj=new classname();
		MathOps Ops=new MathOps();
		Ops.add();
		Ops.multiply();
	    Ops.subtract();
		Ops.divide();
		
	}
	public void add() {
		int a,b,c;
		a=10;b=20;c=a+b;
		System.out.println("Addition:"+c);
	}
	public void multiply() {
		int a,b,c;
		a=2;b=4;
		c=a*b;
		System.out.println("Multiplication:"+c);
	}
	public void subtract() {
		int a,b,c;
		a=60;b=30;
		System.out.println("Subtraction:"+ (a-b));
	}
	public void divide() {
		int a,b,c;
		a=60;b=30;
		System.out.println("Division:"+a/b);
	
	}    

}
	
	
	
	
	
