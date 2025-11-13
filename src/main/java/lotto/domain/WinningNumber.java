package lotto.domain;

import java.util.List;

public class WinningNumber {
    private final List<Integer> numbers;
    private final int bounsNumber;

    public WinningNumber(List<Integer> numbers, int bounsNumber) {
        NumberValidator.validate(numbers);
        NumberValidator.validateBouns(numbers, bounsNumber);
        this.numbers = numbers;
        this.bounsNumber = bounsNumber;
    }

}
