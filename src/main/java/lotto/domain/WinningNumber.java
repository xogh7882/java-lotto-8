package lotto.domain;

import java.util.List;

// 당첨 번호 도메인
public class WinningNumber {
    private final List<Integer> numbers;
    private final int bonusNumber;

    public WinningNumber(List<Integer> numbers, int bonusNumber) {
        NumberValidator.validate(numbers);
        NumberValidator.validateBonus(numbers, bonusNumber);
        this.numbers = numbers;
        this.bonusNumber = bonusNumber;
    }

    // 등수 계산하기
    public Rank calcRank(Lotto lotto){
        int matchCount = lotto.countMatch(numbers);      // 몇개 맞았는지 개수
        boolean matchBonus = lotto.isBonus(bonusNumber); // 보너스는 맞았는지 확인
        return Rank.whatRank(matchCount, matchBonus);    // 위 정보를 가지고 Rank 도메인한테 등수 확인 요구
    }

}
