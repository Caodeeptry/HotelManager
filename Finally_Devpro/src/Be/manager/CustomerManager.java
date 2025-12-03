package Be.manager;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.StringWriter;
import java.util.List;
import java.util.Scanner;

import Be.enity.Customer;
import Be.repository.CustomerRepository;
import Interfaces.ICustomer;

public class CustomerManager implements ICustomer {
	private Scanner sc;
	private CustomerRepository customerRepository;

	public CustomerManager() {
		sc = new Scanner(System.in);
		customerRepository = new CustomerRepository();
	}

	public void menu() {
		menu: do {
			System.out.println("======MENU========");
			System.out.println("1.Thêm khách hàng");
			System.out.println("2.Hiển thị thông tin khách hàng");
			System.out.println("3.Tìm kiếm theo tên");
			System.out.println("0.Thoát chương trình");
			System.out.println("Mời nhập lựa chọn");
			int choice = Integer.parseInt(sc.nextLine());
			switch (choice) {
			case 1:
				addCustomer();
				break;
			case 2:
				displayCustomer();
				break;
			case 3:
				findByID();
				break;
			case 0:
				break menu;
			default:
				System.out.println("Không hợp lệ");
				break;
			}
		} while (true);

	}

	private void addCustomer() {
		String id = String.format("CUST%03d", customerRepository.getCustomers().size() + 1);
		System.out.println("Nhập tên KH:");
		String name = sc.nextLine();
		System.out.println("Nhập sdt:");
		String phone = sc.nextLine();
		System.out.println("Nhập cccd:");
		String cccd = sc.nextLine();
		String line = id + ";" + name + ";" + ";" + phone + ";" + cccd;
		File f = new File(fileAddressCustomer);
		BufferedWriter bw = null;
		try {
			bw = new BufferedWriter(new FileWriter(f, true));
			boolean check = f.exists() && f.length() > 0;
			if (check) {
				bw.newLine();
			}
			bw.write(line);
			System.out.println("Thêm thành công");
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (bw != null) {
			try {
				bw.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}

	private void displayCustomer() {
		customerRepository = new CustomerRepository();
		List<Customer> customers = customerRepository.getCustomers();
		for (Customer customer : customers) {
			System.out.println(customer.toString());
		}
	}

	private void findByID() {
		customerRepository = new CustomerRepository();
		List<Customer> customers = customerRepository.getCustomers();
		boolean check = false;
		System.out.println("Mời nhập id:");
		String code = sc.nextLine();
		for (Customer customer : customers) {
			if (customer.FindbyId(code) != null) {
				System.out.println(customer.toString());
				check = true;
				break;
			} else {
				System.out.println("Không có khách hàng!");
			}
		}

	}

}
