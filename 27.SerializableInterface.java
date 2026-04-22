// Write a Java program to implements Serializable Interface to read and write Objects to/from the file.
import java.io.*;
class Employee implements Serializable {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public String toString() {
        return id + " " + name + " " + salary;
    }

    public static void main(String[] args) throws Exception {
        Employee e1 = new Employee(1, "John", 50000);
        Employee e2 = new Employee(2, "Jane", 45000);

        // Serialize
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("emp.ser"))) {
            oos.writeObject(e1);
            oos.writeObject(e2);
        }

        // Deserialize
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("emp.ser"))) {
            System.out.println(ois.readObject());
            System.out.println(ois.readObject());
        }
    }
}
