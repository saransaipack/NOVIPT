package com.Abstract;

public class GrandChild extends AbstarctChildClass {
void add(int a,int b) {
	System.out.println("add:"+(a+b));
	}
public static void main(String[]args) {
	GrandChild c2=new GrandChild();
	c2.add(10,10.20f);
	c2.add(10,50);
	c2.add(10, 90);
c2.add(1, 2.10f, 10);
}
@Override
void add(int a, float b, int c) {
	// TODO Auto-generated method stub
	
}

}
