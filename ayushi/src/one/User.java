package one;

public class User {
    public static void main(String[] args) {
		System.out.println("Main Block");
		User obj=new User();
		obj.add(12,12);
		obj.sub(12,12);
		obj.mul(12,12);
		obj.div(12,12);
	}
    public void add(int a,int b) {
    	System.out.println(a+b);
    }
    public void sub(int a,int b) {
    	System.out.println(a-b);
    }
    public void mul(int a,int b) {
    	System.out.println(a*b);
    }
    public void div(int a,int b) {
    	System.out.println(a/b);
    }
}
