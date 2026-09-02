package JavaPckg;

//Interface
interface Person {
 void work();
}

//Father follows the Person interface
class Father implements Person {

 @Override
 public void work() {
     System.out.println("Father works as a teacher.");
 }
}

//Son also follows the Person interface
class Son implements Person {

 @Override
 public void work() {
     System.out.println("Son works as a software developer.");
 }
}

//Main class
public class father {
 public static void main(String[] args) {

     Father father = new Father();
     Son son = new Son();

     father.work();
     son.work();
 }
}

