public class Student {
    private int id;
    private String name;
    
    public Student(int id,String Name){
        this.id=id;
        this.name=Name;
    }
    public int getId(){
            return this.id;
        }

    public String getName(){
            return this.name;
        }
    @Override 
    public String toString(){
        return id +" - "+ name ;
    }
}
