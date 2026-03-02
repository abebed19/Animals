
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Main {

    public static void main(String[] args) {
        // you can test how your classes work here
//        Dog dog = new Dog();
//        dog.bark();
//        dog.eat();
//
//        Dog fido = new Dog("Fido");
//        fido.bark();
        
        ///
//        System.out.println("-------------------------------");
//        Cat cat = new Cat();
//        cat.purr();
//        cat.eat();
//
//        Cat garfield = new Cat("Garfield");
//        garfield.purr(); 
        
//        System.out.println("-------------------------------");
//        NoiseCapable dog = new Dog();
//        dog.makeNoise();
//
//        NoiseCapable cat = new Cat("Garfield");
//        cat.makeNoise();
//        Cat c = (Cat) cat;
//        c.purr();


          Scanner scanner = new Scanner(System.in);
          List<String> inputs = new ArrayList<>();
          
          while(true){
              System.out.println("What will be your next input:");
              String in = scanner.nextLine();
              if(in.equals("end"))
                  break;
              inputs.add(in);
          }
          long numbersDivisibleByThree = inputs.stream()
                  .mapToInt(s->Integer.valueOf(s))
                  .filter(v-> v%3 ==0)
                  .count();
          double average = inputs.stream()
                  .mapToInt(s->Integer.valueOf(s))
                  .average()
                  .getAsDouble();
          System.out.println("Divisible by three "+ numbersDivisibleByThree);
          System.out.println("Average of all numbers  "+ average);
          
          
                   
          
          
        

    }

}
