package Be.repository;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

import Be.enity.Room;
import Enums.ERoomSchedule;
import Enums.LRoom;
import Enums.SRoom;
import Interfaces.IRoom;

public class RoomRepository implements IRoom {
	private List<Room> rooms;
	public RoomRepository(){
		rooms=mockDataInFile();
	}

	public List<Room> getRooms() {
		return rooms;
	}

	public List<Room> mockDataInFile() {
		List<Room> list = new ArrayList<Room>();
		File f = null;
		BufferedReader br = null;
		try {
			f = new File(fileAddressRoom);
			br = new BufferedReader(new FileReader(f));
			String line;
			br.readLine();
			while ((line = br.readLine()) != null) {
				String[] parts = line.split(";");
				String id = parts[0];
				LRoom lroom = LRoom.valueOf(parts[1].toUpperCase());
				int price = Integer.parseInt(parts[2]);
				SRoom sroom = SRoom.valueOf(parts[3].toUpperCase());
               list.add(new Room(id, lroom, price, sroom));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;

	}
}
