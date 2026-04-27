package collenctionExercises;

import java.util.*;

public class Main {
    public static void main(String[] args)
    {
        //1.Create an ArrayList<String> of student names
        ArrayList<String> names = new ArrayList<>();
        names.add("Sonia");
        names.add("Alexia");
        names.add("David");
        names.add("Cristina");
        names.add("Luca");

        System.out.println("Array before:");
        names.forEach(System.out::println);
        names.remove(2);
        System.out.println("\nArray after removing:");
        names.forEach(System.out::println);

        //2.Sum of Integers
        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9,10);

        int sum = 0;
        for(int i : list)
            sum += i;
        System.out.println("\nSum: "+ sum);

        double avg = sum / (double) list.size();
        System.out.println("Average: "+ avg);

        //3. Reverse a list
        for(int i=0;i<list.size()/2;i++)
        {
            int temp = list.get(i);
            list.set(i,list.get(list.size()-1-i));
            list.set(list.size()-1-i, temp);
        }
        System.out.println("\nReversed list:");
        list.forEach(System.out::println);

        //4. Unique Words Counter
        String sentence = "Hello world world";
        Set<String> set = new HashSet<>(Arrays.asList(sentence.split(" ")));
        System.out.println("\n" + set);
        System.out.println(set.size());

        //5. Word Frequency Counter
        String input = "apple banana apple orange banana apple";
        Map<String,Integer> map = new HashMap<>();

        for(String word : input.split(" "))
        {
            map.put(word, map.getOrDefault(word,0)+1);
        }
        System.out.println("\nWords and their frequency: ");
        map.forEach((k,v)->System.out.println(k+" "+v));

        //6. Phone Book
        Map<String, String> phone = new HashMap<>();
        phone.put("Anna", "07284");
        phone.put("Ion","07344");

        System.out.println("\nAnna's phone number: ");
        System.out.println(phone.get("Anna"));
        System.out.println("Name and phone number: ");
        phone.forEach((k,v)->System.out.println(k+" "+v));

        //7. Students management system
        List<Student> stud = new ArrayList<>();
        stud.add(new Student("Ana", 9));
        stud.add(new Student("Maria", 7));
        stud.add(new Student("Ana",9));

        Student best = stud.get(0);
        for(Student s : stud)
        {
            if(s.grade > best.grade)
                best = s;
        }

        //8.Sort students by: name
        stud.sort((a,b) -> a.name.compareTo(b.name));
        //8.Sort students by: grade
        stud.sort((a,b) -> b.grade-a.grade);

        System.out.println("\nList of students after ordering it: ");
        stud.forEach(System.out::println);

        //9. Removing duplicates
        Set<String> seen = new HashSet<>();
        stud.removeIf(s-> !seen.add(s.name + s.grade));

        System.out.println("\nList of students after removing duplicates: ");
        stud.forEach(System.out::println);

        //10. LRU Cache (Simplified)
        LRUCache<Integer, String> cache = new LRUCache<>(3);
        cache.put(1,"A");
        cache.put(2,"B");
        cache.put(3,"C");
        System.out.println("\n" + cache);

        //1 devine recent folosit
        cache.get(1);
        //4 elimina cheia 2
        cache.put(4,"D");
        System.out.println("\n" + cache);

        //11. Merge Two Maps
        Map<String,Integer> map1 = new HashMap<>();
        map1.put("apple",2);
        map1.put("orange",3);

        Map<String,Integer> map2 = new HashMap<>();
        map2.put("banana",4);
        map2.put("orange",5);

        Map<String, Integer> result = new HashMap<>(map1);
        for(String key : map2.keySet())
        {
            result.put(key, result.getOrDefault(key,0)+map2.get(key));
        }
        System.out.println(result);
    }
}

class Student
{
    String name;
    int grade;

    public Student(String n, int g)
    {
        name=n;
        grade=g;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", grade=" + grade +
                '}';
    }
}

class LRUCache<K,V> extends LinkedHashMap<K,V>
{
    private int capacity;

    public LRUCache(int capacity)
    {
        super(capacity, 0.75f, true);
        this.capacity = capacity;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        return size() > capacity;
    }
}
