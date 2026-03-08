package com.abstractfactory.pattern;

public class AbstractFactoryPatternDemo {
	public static void main(String[] args) {
		AbstractFactory shapeFactory  = FactoryProducer.getFactory(false);
		Shape shape1  = shapeFactory.getShape("RECTANGLE");
		shape1.draw();
	}

}
