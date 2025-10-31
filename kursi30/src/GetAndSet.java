public class GetAndSet {
   private String name ;
    private int age;

    public GetAndSet() {
    }

    public GetAndSet(String name, int age) {
        this.name = name;
        this.age = age;
    }

    //get name
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    //set
    public void setName(String name){
        this.name =name;
    }
    public void setAge(int age){
        this.age=age;
    }
}
