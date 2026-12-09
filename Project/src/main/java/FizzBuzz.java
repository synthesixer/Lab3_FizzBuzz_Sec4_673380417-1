public class FizzBuzz {
    public String convert(int number) {
        if (number % 3 == 0) return "Fizz";
        return String.valueOf(number);
    }

    public static void main(String[] args) {
        FizzBuzz fb = new FizzBuzz();
        for (int i = 1; i <= 100; i++) {
            System.out.println(fb.convert(i));
        }
    }
}
