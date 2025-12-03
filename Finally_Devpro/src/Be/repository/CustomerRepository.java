package Be.repository;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

import Be.enity.Customer;
import Interfaces.ICustomer;

public class CustomerRepository implements ICustomer {
	private List<Customer> customers;

	public CustomerRepository() {
		customers = mockDataInFile();
	}

	public List<Customer> getCustomers() {
		return customers;

	}

	public List<Customer> mockDataInFile() {
		List<Customer> list = new ArrayList<Customer>();
		File f = null;
		BufferedReader reader = null;
		try {
			f = new File(fileAddressCustomer);
			reader = new BufferedReader(new FileReader(f));
			String line;
			reader.read();
			while ((line = reader.readLine()) != null) {
				String[] parts = line.split(";");
				String id = parts[0];
				String name = parts[1];
				String phone = parts[2];
				String cccd = parts[3];
				list.add(new Customer(id, name, phone, cccd));

			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				reader.close();
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}
		return list;

	}

}
