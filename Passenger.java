public class Passenger{
   static int ids = 1;
   int id = 0;
   String name = "";
   int age = 0;
   char pref = ' ';
   int allocated = 0;
   char allocatedc = ' ';

   public Passenger(String name , int age, char pref){
    this.id = ids++;
    this.name = name;
    this.age = age;
    this.pref = pref;
    this.allocated = 0;
    this.allocatedc = ' ';
   }
}