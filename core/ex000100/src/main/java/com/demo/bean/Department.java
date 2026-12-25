package com.demo.bean;
import java.util.List;

public class Department {
  private int id;
  private String name;
  private List<User> users;
  
  public int getId() {
	  return id;
  }
  public void setId(int id) {
	  this.id = id;
  }
  public String getName() {
	  return name;
  }
  public void setName(String name) {
	  this.name = name;
  }

  public List<User> getUers() {return this.users;}
  public void setUsers(List<User> plst) {this.users=plst;}
  
  public String toString() {
	  return "" + id + "-" + name + "-" + users;
  }
}
