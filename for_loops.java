
class for_loops {
  public static void main(String[] args) {
    for (int number = 1; number <= 10; number++) {

      for(int multiplier = 1; multiplier <= 10; multiplier++) {
        System.out.println(number + " x " + multiplier + " = " + (number * multiplier));
      }

      for(int number2 = 1; number2 <=25; number2++ ){
        if(number2 % 2 == 1){
          System.out.println(number2 + " is odd");
        } else {
          System.out.println(number2 + " is even");
        }
      }
      System.out.println("Hello World " + number);
    }
  }
  
}
