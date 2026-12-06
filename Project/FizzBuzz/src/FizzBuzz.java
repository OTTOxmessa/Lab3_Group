public class FizzBuzz {

    public String convert(int number) {
        if (isDivisibleBy3(number)) {
            return "Fizz";
        }
        return String.valueOf(number);
    }

    private boolean isDivisibleBy3(int number) {
        return number % 3 == 0;
    }
}