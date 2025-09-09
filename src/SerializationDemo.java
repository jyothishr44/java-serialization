import java.io.*;

class Student implements Serializable
{
    private static final long serialVersionUID = 1L;
    String name;
    int age;
    transient String password;

    public Student(String name, int age, String password) {
        this.name = name;
        this.age = age;
        this.password = password;
    }
}

public class SerializationDemo {
    public static void main(String[] args)
    {
        String filename = "M:/Serialization/student.txt";

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename)))
        {
            Student s1 = new Student("Jyothish", 21, "mySecret");
            oos.writeObject(s1);
            System.out.println("Object serialized successfully.");
        }
        catch (IOException e) {
            e.printStackTrace();
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename)))
        {
            Student s2 = (Student) ois.readObject();
            System.out.println("Object deserialized successfully.");
            System.out.println("Name: " + s2.name);
            System.out.println("Age: " + s2.age);
            System.out.println("Password: " + s2.password);
        }
        catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
