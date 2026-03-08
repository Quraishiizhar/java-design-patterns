package com.singleton.pattern;

public class SingletonPatternDemo {

	public static void main(String[] args) {
		SingleObject object = SingleObject.getInstance();

		System.out.println(object.hashCode());

		object.showMessage();

		SingleObject object1 = SingleObject.getInstance();
		System.out.println(object1.hashCode());
		object1.showMessage();
		
		
	}

}
