package com.inher;

public class Person {
	int age; // default
	public String name; // public
	protected int height; // protected
	private int weight; // private

	// Setter
	public void setWeight(int weight) {
		this.weight = weight;
	}

	// Getter
	public int getWeight() {
		return weight;
	}
}
