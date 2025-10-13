public class Quadrat{
    int quadratInPut;
    public void quadrat(int quadratInPut){
        for (int quadratOutPut = 0 ; quadratInPut > quadratOutPut ; quadratOutPut++){
            System.out.println("");
            for (int quadratOutPut2 = 0 ; quadratInPut > quadratOutPut2 ; quadratOutPut2++){
                System.out.print("#");
            }
        }
    }
    public void quadratMitStrich(int quadratInPut){
        for (int quadratOutPut = 0 ; quadratInPut > quadratOutPut ; quadratOutPut++){
            System.out.println("");
            for (int quadratOutPut2 = 0 ; quadratInPut > quadratOutPut2 ; quadratOutPut2++){
                if (quadratOutPut ==  0 || quadratOutPut == quadratInPut - 1){
                    System.out.print("#");
                }
                else if (quadratOutPut == quadratOutPut2 || quadratOutPut2 == quadratInPut -1 || quadratOutPut2 == 0){
                    System.out.print("#");
                }
                else{
                    System.out.print(" ");
                }
            }
        }
    }
}