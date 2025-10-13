public class FizzBuzz{
    public String fizzBuzzOutPut = "";
    public void fizzBuzz(){
        for(int i = 1; true ; i++){
            fizzBuzzOutPut = "";
            if (i%3 == 0){
                fizzBuzzOutPut += "Fizz";
            }
            if (i%5 == 0){
                fizzBuzzOutPut += "Buzz";
            }
            if (i%7 == 0){
                fizzBuzzOutPut += "Whizz";
            }
            if (i%11 == 0){
                fizzBuzzOutPut += "Bang";
            }
            if (fizzBuzzOutPut.equals("FizzBuzzWhizzBang")){
                System.out.println(fizzBuzzOutPut);
                break;
            }
            else if (fizzBuzzOutPut.equals("")){
                System.out.println(fizzBuzzOutPut + i);
            }
            else {
                System.out.println(fizzBuzzOutPut);
            }
        }
    }
}