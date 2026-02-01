package Inheritance;

public class C_02_ChildClass extends C_01_BaseClass
{

	public void mul(){
		System.out.println("Multiplication is 250");
		// TODO Auto-generated method stub
	}

	public void div(){
		System.out.println("Division is 100");
		// TODO Auto-generated method stub
	}
	public static void main (String[] args) {
		C_02_ChildClass obj1 = new C_02_ChildClass();
		obj1.add();
		obj1.subs();
		obj1.mul();
		obj1.div();
		System.out.println("======================");
		C_01_BaseClass obj2 = new C_01_BaseClass();
		obj2.add();
		obj2.subs();
		obj2.mod();
		System.out.println("======================");
	}
}