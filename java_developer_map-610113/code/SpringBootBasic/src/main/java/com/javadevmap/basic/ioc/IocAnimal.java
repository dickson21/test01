package com.javadevmap.basic.ioc;

public abstract class IocAnimal {
	private int weight;
	private String desc;
	
	public int getWeight() {
		return weight;
	}
	public void setWeight(int weight) {
		this.weight = weight;
	}
	public String getDesc() {
		return desc;
	}
	public void setDesc(String desc) {
		this.desc = desc;
	}
}
