package Siddh;
import java.util.*;


class Patient {
    int id;
    String name;
    int age;
    String disease;

    Patient(int id, String name, int age, String disease) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.disease = disease;
    }

    void display() {
        System.out.println("ID: " + id + " Name: " + name + " Age: " + age + " Disease: " + disease);
    }
}

public class HospitalManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Patient> list = new ArrayList<>();
        int choice;

        do {
            System.out.println("1 Add Patient");
            System.out.println("2 Display All Patients");
            System.out.println("3 Search Patient");
            System.out.println("4 Delete Patient");
            System.out.println("5 Exit");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Disease: ");
                    String disease = sc.nextLine();
                    list.add(new Patient(id, name, age, disease));
                    break;

                case 2:
                    for (Patient p : list) {
                        p.display();
                    }
                    break;

                case 3:
                    System.out.print("Enter ID to search: ");
                    int sid = sc.nextInt();
                    boolean found = false;
                    for (Patient p : list) {
                        if (p.id == sid) {
                            p.display();
                            found = true;
                        }
                    }
                    if (!found) {
                        System.out.println("Patient not found");
                    }
                    break;

                case 4:
                    System.out.print("Enter ID to delete: ");
                    int did = sc.nextInt();
                    Iterator<Patient> it = list.iterator();
                    while (it.hasNext()) {
                        Patient p = it.next();
                        if (p.id == did) {
                            it.remove();
                            System.out.println("Patient deleted");
                        }
                    }
                    break;
            }
        } while (choice != 5);
    }
}