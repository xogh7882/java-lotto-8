package lotto.domain;

import java.util.List;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        NumberValidator.validate(numbers);
    }

    public int countMatch(List<Integer> winningNumbers) {
        int count = 0;
        for(int number : numbers) {
            if(winningNumbers.contains(number)) {
                count++;
            }
        }
        return count;
    }

    public boolean isBonus(int bonusNumber){
        return numbers.contains(bonusNumber);
    }

    public List<Integer> getNumbers() {
        return numbers;
    }
}
