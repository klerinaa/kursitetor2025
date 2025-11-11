//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//switch
        //nqs shuma eshte 10 ather prito e premte
//        String shuma = "dy";
//        switch (shuma) {
//            //shuma==1
//            case "nje":
//                System.out.println("test");
//                break;
//            case "dy":
//                System.out.println("test 2");
//                break;
//            default:
//            System.out.println("nuk eshte asnje dite ");
//
//        }
//        findNumberType(0);

        //for loop
        //for (kushtin){llogjiken }//pike start, kushtin,hapin
        //i++ ==>i+1
        //i-- =>i-1
//        for(int i =0;i<5;i++){
//            System.out.println("i = " + i);
//
//        }

        //While = derisa
        //piken e start duhet ta deklaroj jashte loop
        //while(kushtin){llogjiken + hapin }
//        int i=0;
//        while(i<5){
//            System.out.println(i);
//          i++;
//        }


        // do While = bej derisa
        //piken e start duhet ta deklaroj jashte loop
        //do{llogika +hapi}while(kushtin)
        int i =0;
        do{
            System.out.println(i);
            i++;
        }while(i<5);
    }
    public static int findNumberType(int numer){
        int vlera=0;
        if(numer == 0){
            vlera=0;
        }else if(numer>0){
            vlera=1;
        }else if(numer<0){
            vlera =-1;
        }
        switch (vlera){
            case 0 :
                System.out.println("zero");
                return 0;

            case 1:
                System.out.println("positiv");
                return 1;

            case -1:
                System.out.println("negtiv");
                return -1;

            default:
                System.out.println("nuk permush kerkesen ");
                return 0;
        }
    }


}