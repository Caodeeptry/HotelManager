package frontend;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

import Be.manager.BookingManager;
import Be.manager.CustomerManager;
import Be.manager.RoomManager;
import Be.manager.SearchBookingRoom;
import Be.manager.ViewBooking;

public class Main {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
    Menu(sc);
}
public static void Menu(Scanner sc) {
    while (true) {
        System.out.println("========== MENU ==========");
        System.out.println("1. Quản lý khách hàng");
        System.out.println("2. Quản lý phòng");
        System.out.println("3. Đặt phòng");
        System.out.println("4. Xem danh sách đặt phòng");
        System.out.println("5. Tra cứu phòng trống");
        System.out.println("0. Thoát chương trình");
        System.out.println(" ==========================");
        System.out.print("Mời nhập: ");
        try {
            int lc = Integer.parseInt(sc.nextLine());
            switch (lc) {
                case 1:
                    new CustomerManager().menu();
                    break;
                case 2:
                    new RoomManager().menu();
                    break;
                case 3:
                    new BookingManager().bookingRoom();
                    break;
                case 4:
                    new ViewBooking().displayBooking();
                    break;
                case 5:
                   SearchBookingRoom search = new SearchBookingRoom();
                    LocalDate checkInDate = null;
                    LocalDate checkOutDate = null;
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

                    while (true) {
                        try {
                            System.out.print("Nhập ngày checkin (dd-MM-yyyy): ");
                            String checkIn = formatDay(sc.nextLine());
                            checkInDate = LocalDate.parse(checkIn, formatter);

                            System.out.print("Nhập ngày checkout (dd-MM-yyyy): ");
                            String checkOut = formatDay(sc.nextLine());
                            checkOutDate = LocalDate.parse(checkOut, formatter);

                            if (!checkInDate.isBefore(checkOutDate)) {
                                System.out.println("Lỗi ngày.");
                                continue;
                            }
                            break;
                        } catch (Exception e) {
                            System.out.println("Vui lòng nhập lại!");
                        }
                    }
                    search.displaySearchBookingRooms(checkInDate, checkOutDate);
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Nhập lại!");
            }
        } catch (NumberFormatException e) {
            System.out.println("Nhập lại!");
        }
    }
}

public static String formatDay(String date){
    String [] parts = date.split("[-/]");
    String day = parts[0];
    String month = parts[1];
    String year = parts[2];
    if(day.length()==1)day="0"+day;
    if(month.length()==1)month="0"+month;
    return day+"-"+month+"-"+year;
}
}

