public class Kushtet {
    int age=20;
    int number = 20;
    int piket = 100;

       public void ifelse(){
        //1
        if(age<18){
            System.out.println("NUk mund te blesh alkool");
           // return 0;
        } else{
            System.out.println("Mund te blesh alkool");
            //return 0;
        }



        if(age<13){
            System.out.println("NUk mund te blesh alkool");
        }else if(age>=13 ){
            if(age<15){
                System.out.println("mund te blesh alkool 10%");
            }
        }else if(age>=15){
            if(age<18){
                System.out.println("mund te blesh alkool 20%");
            }
        }else{
            System.out.println("Te befte mire ");
        }

    }
    public boolean eshteAfer(){
        int diferenca = 100 - number;
        if(diferenca < 10){
            return true;
        }else{
            return false;
        }
    }
    boolean eshteVitIBrishte(int viti) {
        if (viti % 4 == 0) {               // Hapi a
            if (viti % 100 == 0) {        // Hapi b
                if (viti % 400 == 0) {    // Hapi c
                    return true;          // Hapi d
                } else {
                    return false;         // Hapi e
                }
            } else {
                return true;              // Hapi d
            }
        } else {
            return false;                 // Hapi e
        }
    }

    void shfaqNoten(int piket) {

        if (piket >= 90) {
            System.out.println("Nota: A");
        }
        else if (piket >= 80) {
            System.out.println("Nota: B");
        }
        else if (piket >= 70) {
            System.out.println("Nota: C");
        }
        else if (piket >= 60) {
            System.out.println("Nota: D");
        }
        else {
            System.out.println("Nota: F");
        }
    }
}
