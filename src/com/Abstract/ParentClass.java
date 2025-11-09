package com.Abstract;

public abstract class ParentClass {
	void add(int a,int b) {
		System.out.println("add:"+(a+b));
	}
	abstract  void add(int a,float b);

	abstract  void add(int a,float b,int c);

}