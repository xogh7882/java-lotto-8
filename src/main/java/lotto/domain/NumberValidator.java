package lotto.domain;

import java.util.List;

// 숫자 검증 도메인 ( 1-45인지, 중복은 아닌지 )
public class NumberValidator {

    private static final int LOTTO_NUMBER_COUNT = 6;  // 숫자 개수
    private static final int MIN_LOTTO_NUMBER = 1;    // 최소 숫자
    private static final int MAX_LOTTO_NUMBER = 45;   // 최대 숫자

    public static void validate(List<Integer> numbers){
        validateSize(numbers);        // 개수가 맞는가?
        validateRange(numbers);       // 범위가 맞는가?
        validateDuplicate(numbers);   // 중복은 없는가?
    }

    // 개수가 맞는지
    private static void validateSize(List<Integer> numbers){
        if(numbers.size() != LOTTO_NUMBER_COUNT){
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    // 범위가 맞는지
    private static void validateRange(List<Integer> numbers){
        if (numbers.stream().anyMatch(n -> n < MIN_LOTTO_NUMBER || n > MAX_LOTTO_NUMBER)){
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }

    // 중복은 없는지
    private static void validateDuplicate(List<Integer> numbers){
        // List 에서 중복 제거해서 개수 파악하기
        if(numbers.size() != numbers.stream().distinct().count()){
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
        }
    }

    // 보너스 번호는 올바른지
    public static void validateBonus(List<Integer> numbers, int bonus){
        if(bonus < MIN_LOTTO_NUMBER || bonus > MAX_LOTTO_NUMBER){
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
        if(numbers.contains(bonus)){
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

}
