package lotto.domain;

import java.util.List;

public class WinningNumber {
    private final List<Integer> numbers;
    private final int bonusNumber;

    public WinningNumber(List<Integer> numbers, int bonusNumber) {
        NumberValidator.validate(numbers);
        NumberValidator.validateBouns(numbers, bonusNumber);
        this.numbers = numbers;
        this.bonusNumber = bonusNumber;
    }

    public Rank calcRank(Lotto lotto){
        int matchCount = lotto.countMatch(numbers);
        boolean matchBonus = lotto.isBonus(bonusNumber);
        return Rank.whatRank(matchCount, matchBonus);
    }

}
