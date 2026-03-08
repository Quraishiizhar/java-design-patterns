package com.builder.pattern;

public class MealBuilder {

	public Meal prepareVegMeal() {
		Meal meal = new Meal();
		meal.addIteam(new VegBurger());
		meal.addIteam(new Coke());

		return meal;
	}
	
	public Meal prepareNonVegMeal (){
		Meal meal=new Meal();
		meal.addIteam(new ChickenBurger());
		meal.addIteam(new Pepsi());
		return meal;
	}

}
