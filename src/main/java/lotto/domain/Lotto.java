package lotto.domain;

import java.util.List;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    // 로또 검증
    private void validate(List<Integer> numbers) {
        NumberValidator.validate(numbers);   // 숫자 검증 도메인한테 검증 요청
    }

    // 당첨 번호와 같은 개수 확인
    public int countMatch(List<Integer> winningNumbers) {
        int count = 0;
        for(int number : numbers) {
            if(winningNumbers.contains(number)) {
                count++;
            }
        }
        return count;
    }

    // 보너스 번호 여부 확인
    public boolean isBonus(int bonusNumber){
        return numbers.contains(bonusNumber);
    }

    // Getter
    public List<Integer> getNumbers() {
        return numbers;
    }
}
