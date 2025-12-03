package Be.repository;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.nio.Buffer;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import Be.enity.Room;
import Be.enity.RoomSchedule;
import Enums.ERoomSchedule;
import Interfaces.ISchedule;

public class RoomScheduleRepository implements ISchedule {
private List<RoomSchedule> schedule;
public RoomScheduleRepository() {
	schedule=mockDataInFile();
}
public List<RoomSchedule> getRoomSchedule(){
	return schedule;
}
private List<RoomSchedule> mockDataInFile() {
	List<RoomSchedule> list= new ArrayList<RoomSchedule>();
	DateTimeFormatter formatter= DateTimeFormatter.ofPattern("dd-MM-yyyy");
	File f= null;
	BufferedReader br=null;
	try {
		f= new File(fileAddressRoomSchedule);
		br= new BufferedReader(new FileReader(f));
		String line;
		br.readLine();
		while((line=br.readLine())!=null) {
			String[] parts= line.split(";");
			Room room = new Room(parts[0]);
            LocalDate history = LocalDate.parse(parts[1], formatter);
            ERoomSchedule eRoomSchedule = ERoomSchedule.valueOf(parts[2].toUpperCase());
            list.add(new RoomSchedule(room, history, eRoomSchedule));
		}
		
	} catch (Exception e) {
		e.printStackTrace();
	}
	return list;
}
}
