

public class Main {
    public static void main(String[] args) {
        Libri libri=new Libri();
//klasen qe e referencon kemi dhe emrin e objekti
        System.out.println(libri.titulli);
        Metoda metoda=new Metoda();
        System.out.println(metoda.addNumbers(8,7));


        Person person1=new Person();
        Person person2=new Person();
        person1.name="Klerina";
        person1.age=24;
        person2.name="Klerina 2";
        person2.age=25;
        System.out.println("Te dhenat e personit 1:"+person1.name+","+person1.age);
        person1.greet();

        Kushtet kushtet=new Kushtet();
        kushtet.ifelse();
    }

}