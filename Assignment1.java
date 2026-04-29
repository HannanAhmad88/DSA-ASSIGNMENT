import java.util.*;

class Timber {

	private char zone;
	private int timberID;
	private String kind;
	private double weight;
	private String status;
	private double height;
	private int quantity;
	private int price;
	private String cutDate;

	public char getZone() {
		return zone;
	}

	public void setZone(char zone) {
		this.zone = zone;
	}

	public int getTimberID() {
		return timberID;
	}

	public void setTimberID(int timberID) {
		this.timberID = timberID;
	}

	public String getKind() {
		return kind;
	}

	public void setKind(String kind) {
		this.kind = kind;
	}

	public double getWeight() {
		return weight;
	}

	public void setWeight(double weight) {
		this.weight = weight;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public double getHeight() {
		return height;
	}

	public void setHeight(double height) {
		this.height = height;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public String getCutDate() {
		return cutDate;
	}

	public void setCutDate(String cutDate) {
		this.cutDate = cutDate;
	}

	public Timber() {

	}

	public Timber(char zone, int timberID, String kind, double weight, String status, double height, int quantity,
			int price, String cutDate) {

		this.zone = zone;
		this.timberID = timberID;
		this.kind = kind;
		this.weight = weight;
		this.status = status;
		this.height = height;
		this.quantity = quantity;
		this.price = price;
		this.cutDate = cutDate;

	}

	public void display() {

		System.out.printf(
				"Timber ID: %d\nZone: %c\nKind: %s\nWeight: %.2f\nStatus: %s\nHeight: %.2f\nQuantity: %d\nPrice: %d\nCut Date: %s\n\n",
				timberID, zone, kind, weight, status, height, quantity, price, cutDate);
	}

}

class Node {

	public Timber data;
	public Node next;

	public Node(Timber data) {

		this.data = data;
		next = null;

	}

}

class TimberList {

	Node head;

	Scanner sc = new Scanner(System.in);

	public TimberList() {

		head = null;
	}

	public void insert(Timber t) {

		Node newNode = new Node(t);

		Node currentNode = head;

		while (currentNode != null) {

			if (currentNode.data.getTimberID() == t.getTimberID()) {
				System.out.println("Timber ID already exists! Cannot insert duplicate.");
				return;
			}

			currentNode = currentNode.next;
		}

		if (head == null) {
			head = newNode;
		} else {

			currentNode = head;

			while (currentNode.next != null) {
				currentNode = currentNode.next;
			}

			currentNode.next = newNode;
		}

		System.out.println("Record inserted successfully!");
	}

	public void displayAll() {

		Node currentNode;
		currentNode = head;

		if (head == null) {
			System.out.println("Empty List");
			return;
		}

		while (currentNode != null) {

			currentNode.data.display();
			currentNode = currentNode.next;
		}
	}

	public void searchByZone(char zone) {

		Node currentNode;
		currentNode = head;
		boolean found = false;

		if (head == null) {
			System.out.println("Empty List");
			return;
		}

		while (currentNode != null) {
			if (currentNode.data.getZone() == zone) {
				currentNode.data.display();

				found = true;

			}

			currentNode = currentNode.next;

		}

		if (!found) {

			System.out.println("No Record Found!");

		}
	}

	public void searchByKind(String kind) {

		Node currentNode;
		currentNode = head;
		boolean found = false;

		if (head == null) {
			System.out.println("Empty List");
			return;
		}

		while (currentNode != null) {
			if (currentNode.data.getKind().equalsIgnoreCase(kind)) {
				currentNode.data.display();

				found = true;

			}

			currentNode = currentNode.next;

		}

		if (!found) {

			System.out.println("No Record Found!");

		}
	}

	public void recordLevel() {

		Node currentNode;
		currentNode = head;
		boolean found = false;

		if (head == null) {
			System.out.println("Empty List");
			return;
		}

		while (currentNode != null) {
			if (currentNode.data.getQuantity() < 100) {
				currentNode.data.display();

				found = true;

			}

			currentNode = currentNode.next;

		}

		if (!found) {

			System.out.println("High Stock Available");

		}
	}

	public void salesUpdate() {

		System.out.print("Enter Timber ID: ");
		int id = sc.nextInt();

		boolean found = false;

		Node currentNode;
		currentNode = head;

		if (head == null) {
			System.out.println("Empty List!");
			return;
		}

		while (currentNode != null) {

			if (currentNode.data.getTimberID() == id) {

				found = true;

				if (currentNode.data.getQuantity() == 0) {

					System.out.println("Out of Stock!");
					currentNode.data.setStatus("Sold");
					return;
				}

				System.out.print("Enter Quantity to Sell: ");
				int quantity = sc.nextInt();

				if (quantity > currentNode.data.getQuantity()) {

					System.out.println("Insufficient Stock Available");
					return;
				}

				if (quantity <= currentNode.data.getQuantity()) {

					System.out.println(quantity + " Sold Successfully");
					currentNode.data.setQuantity(currentNode.data.getQuantity() - quantity);

					if (currentNode.data.getQuantity() == 0) {

						currentNode.data.setStatus("Out of Stock");

					}

					else {
						currentNode.data.setStatus("In Stock");
					}
					return;
				}

			}

			currentNode = currentNode.next;
		}

		if (!found) {
			System.out.println("Record Not Found!");
		}

	}

	public void delete() {

		Node currentNode, previousNode;
		currentNode = head;
		previousNode = null;

		boolean found = false;

		System.out.println("Enter ID to Delete: ");
		int id = sc.nextInt();

		if (head == null) {
			System.out.println("Empty List!");
			return;

		}

		while (currentNode != null) {

			if (currentNode.data.getTimberID() == id) {

				found = true;
				if (previousNode == null) {

					head = currentNode.next;
				}

				else {
					previousNode.next = currentNode.next;
				}

				System.out.println("Record Deleted Successfully");
				return;
			}

			previousNode = currentNode;
			currentNode = currentNode.next;

		}

		if (!found) {
			System.out.println("Record Not Found!");
		}

	}

	public void updateRecord() {

		Node currentNode;
		currentNode = head;

		boolean found = false;

		System.out.println("Enter ID to Update: ");
		int id = sc.nextInt();

		if (head == null) {
			System.out.println("Empty List!");
			return;

		}

		while (currentNode != null) {

			if (currentNode.data.getTimberID() == id) {

				found = true;
				System.out.println("Record Found!");

				System.out.println(
						"1.Change Price\n2.Update Zone\n3.Update Kind\n4.Update Weight\n5.Update Quantity\n6.Update Status\n7.Update Height\n8.Update CutDate\n9.Exit\n\nEnter Choice: ");
				int choice = sc.nextInt();
				sc.nextLine();

				switch (choice) {

					case 1:
						System.out.println("Current Price: " + currentNode.data.getPrice());
						System.out.print("Enter New Price: ");
						int newPrice = sc.nextInt();
						sc.nextLine();

						currentNode.data.setPrice(newPrice);
						break;

					case 2:
						System.out.println("Current Zone: " + currentNode.data.getZone());
						System.out.print("Enter New Zone: ");
						char newZone = sc.nextLine().charAt(0);
						currentNode.data.setZone(newZone);
						break;

					case 3:
						System.out.println("Current Kind: " + currentNode.data.getKind());
						System.out.print("Enter New Kind: ");
						String newKind = sc.nextLine();
						currentNode.data.setKind(newKind);
						break;

					case 4:
						System.out.println("Current Weight: " + currentNode.data.getWeight());
						System.out.print("Enter New Weight: ");
						double newWeight = sc.nextDouble();
						sc.nextLine();
						currentNode.data.setWeight(newWeight);
						break;

					case 5:
						System.out.println("Current Quantity: " + currentNode.data.getQuantity());
						System.out.print("Enter New Quantity: ");
						int newQuantity = sc.nextInt();
						sc.nextLine();
						currentNode.data.setQuantity(newQuantity);
						break;

					case 6:
						System.out.println("Current Status: " + currentNode.data.getStatus());
						System.out.print("Enter New Status: ");
						String newStatus = sc.nextLine();
						currentNode.data.setStatus(newStatus);
						break;

					case 7:
						System.out.println("Current Height: " + currentNode.data.getHeight());
						System.out.print("Enter New Height: ");
						double newHeight = sc.nextDouble();
						sc.nextLine();
						currentNode.data.setHeight(newHeight);
						break;

					case 8:
						System.out.println("Current CutDate: " + currentNode.data.getCutDate());
						System.out.print("Enter New CutDate: ");
						String newCutDate = sc.nextLine();
						currentNode.data.setCutDate(newCutDate);
						break;

					case 9:
						System.out.println("Exiting...");
						return;

					default:
						System.out.println("Invalid Choice!\nEnter a Valid Choice\n\n");

				}

			}

			currentNode = currentNode.next;

		}

		if (!found) {
			System.out.println("Record Not Found!");
		}

	}

	public void generateReport() {

		Node currentNode;
		currentNode = head;

		int count = 0;
		int totalQuantity = 0;
		int totalValue = 0;
		int totalPrice = 0;

		if (head == null) {

			System.out.println("Empty List!");
			return;

		}

		while (currentNode != null) {

			++count;
			totalQuantity += currentNode.data.getQuantity();
			totalValue += currentNode.data.getQuantity() * currentNode.data.getPrice();
			totalPrice += currentNode.data.getPrice();

			currentNode = currentNode.next;

		}

		double averagePrice = (double) totalPrice / count;

		System.out.println("Total Timber: " + count + "\nTotal Quantity: " + totalQuantity + "\nTotal Value: "
				+ totalValue + "\nTotal Price: " + totalPrice + "\nAverage Price: " + averagePrice + "\n");

	}

}

public class Assignment1 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		TimberList list = new TimberList();

		int choice = -1;

		while (choice != 0) {

			System.out.println("1. Add new Timber record");
			System.out.println("2. Display all records");
			System.out.println("3. Display records by Zone");
			System.out.println("4. Search record by Kind");
			System.out.println("5. Analysis (Low Stock < 100)");
			System.out.println("6. Sales Update");
			System.out.println("7. Delete record");
			System.out.println("8. Update record");
			System.out.println("9. Generate Inventory Report");
			System.out.println("0. Exit");

			System.out.print("\nEnter your choice: ");
			choice = sc.nextInt();

			switch (choice) {

				case 1:
					System.out.print("Enter Zone: ");
					char zone = sc.next().charAt(0);

					System.out.print("Enter Timber ID: ");
					int id;

					while (!sc.hasNextInt()) {

						System.out.println("Invalid input!");

						sc.next();

						System.out.print("Enter ID: ");
					}

					id = sc.nextInt();

					sc.nextLine();
					System.out.print("Enter Kind: ");
					String kind = sc.nextLine();

					System.out.print("Enter Weight: ");

					float weight = 0.0f;

					while (!sc.hasNextFloat()) {

						System.out.println("Invalid input!");

						sc.next();

						System.out.print("Enter Weight: ");
					}

					weight = sc.nextFloat();
					sc.nextLine();

					System.out.print("Enter Status (In Stock/Sold/Reserved): ");
					String status = sc.nextLine();

					System.out.print("Enter Height: ");
					float height = 0.0f;

					while (!sc.hasNextFloat()) {

						System.out.println("Invalid input!");

						sc.next();

						System.out.print("Enter Height: ");
					}

					height = sc.nextFloat();
					sc.nextLine();


					System.out.print("Enter Quantity: ");
					int quantity=0;

					while (!sc.hasNextInt()) {

						System.out.println("Invalid input!");
						sc.next();
						System.out.print("Enter Quantity: ");
					}

					id = sc.nextInt();
                    
					sc.nextLine();

					System.out.print("Enter Price: ");
					int price = sc.nextInt();

					sc.nextLine();
					System.out.print("Enter Cut Date: ");
					String cutDate = sc.nextLine();

					Timber t = new Timber(zone, id, kind, weight, status, height, quantity, price, cutDate);
					list.insert(t);

					System.out.println("Record Added Successfully!");
					break;

				case 2:
					list.displayAll();
					break;

				case 3:
					System.out.print("Enter Zone: ");
					char z = sc.next().charAt(0);
					list.searchByZone(z);
					break;

				case 4:
					sc.nextLine();
					System.out.print("Enter Kind: ");
					String k = sc.nextLine();
					list.searchByKind(k);
					break;

				case 5:
					list.recordLevel();
					break;

				case 6:
					list.salesUpdate();
					break;

				case 7:
					list.delete();
					break;

				case 8:
					list.updateRecord();
					break;

				case 9:
					list.generateReport();
					break;

				case 0:
					System.out.println("Exiting...");
					break;

				default:
					System.out.println("Invalid Choice! Try again.");
			}

		}

		sc.close();

	}
}