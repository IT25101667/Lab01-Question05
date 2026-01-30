public class It25101667Q05{
 public static void main(String[] args) {

        Calculator cal = new Calculator();

       
        int part1 = cal.multiply(3, 4);
        int part2 = cal.multiply(5, 7);
        int sum1 = cal.add(part1, part2);
        int result1 = cal.square(sum1);

        
        int sum2 = cal.add(4, 7);
        int squareA = cal.square(sum2);

        int sum3 = cal.add(8, 3);
        int squareB = cal.square(sum3);

        int result2 = cal.add(squareA, squareB);

        System.out.println("Result of (3*4 + 5*7)^2 = " + result1);
        System.out.println("Result of (4 + 7)^2 + (8 + 3)^2 = " + result2);
	}
}

 class Calculator {

   
    public int add(int numa, int numb) {
        return numa + numb;
    }

   
    public int multiply(int numa, int numb) {
        return numa * numb;
    }

    
    public int square(int numa) {
        return numa * numa;
    }
}