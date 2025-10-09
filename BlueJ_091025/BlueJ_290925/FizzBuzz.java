public class FizzBuzz{
    public boolean fizz = false;
    public boolean buzz = false;
    public boolean whizz = false;
    public boolean bang = false;
    public String outPut = "";
    void FizzBuzz(){
        for(int i = 1; i <= 100; i++){
            fizz = false;
            buzz = false;
            whizz = false;
            bang = false;
            outPut = "Julius stöhnt: ";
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
            if (outPut == "Julius stöhnt: "){
                System.out.println(outPut + i);
            }
            else {
                System.out.println(outPut);
            }
        }
    }
}