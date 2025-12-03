package Be.enity;

import Enums.LRoom;
import Enums.SRoom;

public class Room {
private String id;
private LRoom type;
private double price;
private SRoom action;

public Room(String id) {
	this.id = id;
}
public Room(String id, LRoom type, int price, SRoom action) {
	super();
	this.id = id;
	this.type = type;
	this.price = price;
	this.action = action;
}
public String getId() {
	return id;
}
public void setId(String id) {
	this.id = id;
}
public LRoom getType() {
	return type;
}
public void setType(LRoom type) {
	this.type = type;
}
public double getPrice() {
	return price;
}
public void setPrice(double price) {
	this.price = price;
}
public SRoom getAction() {
	return action;
}
public void setAction(SRoom action) {
	this.action = action;
}
public Room FindbyRoom(String roomType) {
	if(roomType.equalsIgnoreCase(type.toString())) {
		return this;
	} 
	 return null;
	
}
@Override
public String toString() {
	return "Room [id=" + id + ", type=" + type + ", price=" + price + ", action=" + action + "]";
}

}
