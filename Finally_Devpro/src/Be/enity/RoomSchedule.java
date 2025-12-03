package Be.enity;

import java.time.LocalDate;

import Enums.ERoomSchedule;

public class RoomSchedule {
private Room room;
private LocalDate historyTime;
private ERoomSchedule eRoomSchedule;
public RoomSchedule(Room room, LocalDate historyTime, ERoomSchedule eRoomSchedule) {
	super();
	this.room = room;
	this.historyTime = historyTime;
	this.eRoomSchedule = eRoomSchedule;
}

public Room getRoom() {
	return room;
}

public void setRoom(Room room) {
	this.room = room;
}

public LocalDate getHistoryTime() {
	return historyTime;
}

public void setHistoryTime(LocalDate historyTime) {
	this.historyTime = historyTime;
}

public ERoomSchedule geteRoomSchedule() {
	return eRoomSchedule;
}

public void seteRoomSchedule(ERoomSchedule eRoomSchedule) {
	this.eRoomSchedule = eRoomSchedule;
}

public RoomSchedule FindbyID(String code) {
	if(code.equals(room.getId())) {
		return this;
	}
	return null;
}

@Override
public String toString() {
	return "RoomSchedule [room=" + room + ", historyTime=" + historyTime + ", eRoomSchedule=" + eRoomSchedule + "]";
}


}
