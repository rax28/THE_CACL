public class Opperations {
    
    int [] num;

    public Opperations(int[] a){
        this.num = a;
    }

    public int add(){
        int sum = 0;
        for (int n : num){
            sum += n;
        }
        return sum;
    }

    public int multiply(){
        int product = 1;
        for (int n: num){
            product *= n;
        }
        return product; 
    }

    public int subtract()
    {
        int result = num[0];
        for (int i =1; i<num.length; i ++){
            result -= num[i];

        }
        return result;
    }         

    public int divide(){
        int result = num[0];
        for (int i= 1;i<num.length;i++ ){
            result /= num[i];
        }
        return result;
    }



}
