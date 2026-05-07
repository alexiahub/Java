package org.example;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;


class Student {
    private String name;
    private int age;
    private double grade;

    public Student()
    {
        this.name = "Unknown";
        this.age = 0;
        this.grade = 0;
    }

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public Student(String name, int age, double grade) {
        this.name = name;
        this.age = age;
        this.grade=grade;
    }

    public String getName() { return name;}
    public void setName(String name) { this.name = name;}

    public int getAge() { return age;}
    public void setAge(int age) { this.age = age;}

    public double getGrade(){ return grade;}
    public void setGrade(double grade) {this.grade=grade;}

    public void sayHello()
    {
        System.out.println("Hello, my name is, " + name + "!");
    }

    public void getPoints(double point)
    {
        this.grade+=point;
        System.out.println("Yey, " +name+ " got "+point+" points! :>");
    }

    private void cheating()
    {
        System.out.println(name+" copied the homework!");
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}


public class ReflectionStudDemo {
    public static void main(String[] args) {
        try{
            //1.Print class information
            //Given a class Student, print its class name, package name, superclass, and implemented interfaces.
            Class<?> studentClass = Student.class;
            System.out.println("Class name: ");
            System.out.println(studentClass.getName());
            System.out.println();
            System.out.println("Package name: ");
            System.out.println(studentClass.getPackage());
            System.out.println();
            System.out.println("Superclass: ");
            System.out.println(studentClass.getAnnotatedSuperclass());
            System.out.println();
            System.out.println("Implemented interfaces: ");
            System.out.println(studentClass.getInterfaces());
            System.out.println();

            //2.List all fields
            //Print all declared fields of a class, including their names, types, and modifiers.
            System.out.println("FIELDS: ");
            Field[] fields = studentClass.getDeclaredFields();
            for(Field field:fields)
            {
                System.out.println(field.getName()+": "+field.getType().getSimpleName()+" "+ Modifier.toString(field.getModifiers()));
            }
            System.out.println();

            //3.List all methods
            //Print all declared methods of a class, including return type, parameters, and modifiers.
            System.out.println("METHODS: ");
            Method[] methods = studentClass.getDeclaredMethods();
            for(Method method : methods)
            {
                System.out.println(method.getName()+": "+method.getReturnType()+" "+Modifier.toString(method.getModifiers()));
                Class<?>[] paramTypes = method.getParameterTypes();
                for(Class<?> param:paramTypes)
                {
                    System.out.println(param.getSimpleName()+" ");
                }
                System.out.println();
            }
            System.out.println();

            //4.Create an object dynamically
            //Use reflection to create an instance of a class with a no-argument constructor.
            Constructor<?> constructor = studentClass.getConstructor(String.class, int.class, double.class);
            Object studentObj = constructor.newInstance("Alexia",21,9.9);
            System.out.println("Object created dinamically!");
            System.out.println(studentObj);

            //5.Call a public method
            //Invoke a public method like sayHello() using reflection.
            Method sayHelloMethod = studentClass.getMethod("sayHello");
            sayHelloMethod.invoke(studentObj);
            System.out.println();

            Method getPointsMethod = studentClass.getMethod("getPoints", double.class);
            getPointsMethod.invoke(studentObj,0.1);
            System.out.println();

            //6.Access a private field
            //Read and modify a private field such as private String name.
            Field gradeField = studentClass.getDeclaredField("grade");
            gradeField.setAccessible(true);
            System.out.println("Original private field: "+gradeField.get(studentObj));
            gradeField.set(studentObj,4);
            System.out.println("Modified object: "+gradeField.get(studentObj));
            System.out.println();

            //7.Invoke a private method
            Method cheatingMethod = studentClass.getDeclaredMethod("cheating");
            cheatingMethod.setAccessible(true);
            System.out.println("Invoking private method: ");
            cheatingMethod.invoke(studentObj);
            System.out.println();

            //8.Constructor selection
            System.out.println("Creating objects using different constructors: ");
            Constructor constructor1 = studentClass.getDeclaredConstructor();
            Object s1 = constructor1.newInstance();
            System.out.println(s1);

            Constructor constructor2 = studentClass.getDeclaredConstructor(String.class,int.class);
            Object s2 = constructor2.newInstance("Delia",21);
            System.out.println(s2);

            Constructor constructor3 = studentClass.getDeclaredConstructor(String.class,int.class,double.class);
            Object s3 = constructor3.newInstance("Iulia",20,10);
            System.out.println(s3);
            System.out.println();

            //9.Build a simple object inspector
            inspect(studentObj);

            //10.JSON serializer
            System.out.println(toJSON(studentObj));

            //11.CSV mapper
            Student csvStudent = fromCSV(
                    Student.class,
                    "name,age,grade",
                    "Luca,20,9.5"
            );

            System.out.println("CSV object:");
            System.out.println(csvStudent);
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }

    }
    public static void inspect(Object obj) throws Exception
    {
        Class<?> c = obj.getClass();

        System.out.println("OBJECT INSPECTION:");
        Field[] fields = c.getDeclaredFields();

        for(Field field : fields)
        {
            field.setAccessible(true);
            System.out.println(field.getName() + " = " + field.get(obj));
        }
        System.out.println();
    }

    public static String toJSON(Object obj) throws Exception
    {
        Class<?> c = obj.getClass();

        System.out.println("Converting object into JSON");
        Field[] fields= c.getDeclaredFields();
        StringBuilder json =new StringBuilder("{");

        for(int i=0;i< fields.length;i++)
        {
            Field field =fields[i];
            field.setAccessible(true);
            json.append("\"").append(field.getName()).append("\":");

            Object value = field.get(obj);
            if(value instanceof String)
            {
                json.append("\"").append(value).append("\"");
            }
            else {
                json.append(value);
            }

            if(i<fields.length-1)
            {
                json.append(",");
            }
        }
        json.append("}");

        return json.toString();
    }

    public static <T> T fromCSV(Class<T> c, String header, String values)
            throws Exception
    {
        T obj = c.getDeclaredConstructor().newInstance();
        String[] columns = header.split(",");
        String[] data = values.split(",");

        for(int i=0; i<columns.length; i++)
        {
            String fieldName = columns[i].trim();
            Field field = c.getDeclaredField(fieldName);
            field.setAccessible(true);
            String value = data[i].trim();

            if(field.getType() == String.class)
            {
                field.set(obj, value);
            }
            else if(field.getType() == int.class)
            {
                field.set(obj, Integer.parseInt(value));
            }
            else if(field.getType() == double.class)
            {
                field.set(obj, Double.parseDouble(value));
            }
        }
        return obj;
    }
}

