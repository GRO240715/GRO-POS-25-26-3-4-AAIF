public class FizzBuzz{
    public String outPut = "";
    void FizzBuzz(){
        for(int i = 1; true ; i++){
            outPut = "";
            if (i%3 == 0){
                outPut = outPut + "Fizz";
            }
            if (i%5 == 0){
                outPut = outPut + "Buzz";
            }
            if (i%7 == 0){
                outPut = outPut + "Whizz";
            }
            if (i%11 == 0){
                outPut = outPut + "Bang";
            }
            if (outPut.equals("FizzBuzzWhizzBang")){
                System.out.println(outPut);
                break;
            }
            else if (outPut == ""){
                System.out.println(outPut + i);
            }
            else {
                System.out.println(outPut);
            }
        }
    }
}