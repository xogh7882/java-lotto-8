package lotto.presentation;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;
import lotto.domain.NumberValidator;

public class InputView {
    // 구입 금액 입력
    public static int inputCash() {
        System.out.println("구입금액을 입력해 주세요.");
        while(true){
            String input = Console.readLine();
            try{
                int cash = Integer.parseInt(input);
                if(cash <= 0){
                    throw new IllegalArgumentException("[ERROR] 최소 금액은 1,000원 입니다");
                }
                if(cash % 1000 != 0){
                    throw new IllegalArgumentException("[ERROR] 1,000원 단위로만 구매가 가능합니다.");
                }
                return cash / 1000;
            }catch (NumberFormatException e){
                System.out.println("[ERROR] 숫자만 입력이 가능합니다");
            }catch (IllegalArgumentException e){
                System.out.println(e.getMessage());
            }
        }
    }

    // 당첨 번호 입력
    public static List<Integer> inputWinningNumbers(){
        System.out.println("\n당첨 번호를 입력해 주세요.");
        while(true){
            String input = Console.readLine();
            try{
                String[] arr = input.split(",");

                List<Integer> numbers = Arrays.stream(arr)
                        .map(String::trim)
                        .map(Integer::parseInt)
                        .toList();

                NumberValidator.validate(numbers);  // 당첨 번호 검증

                return numbers;
            }catch (IllegalArgumentException e){
                System.out.println(e.getMessage());
            }
        }
    }

    // 보너스 번호 입력
    public static int inputBonusNumber(List<Integer> numbers){
        System.out.println("\n보너스 번호를 입력해 주세요.");
        while(true){
            String input = Console.readLine();
            try{
                int bonusNumber = Integer.parseInt(input);

                NumberValidator.validateBonus(numbers, bonusNumber);  // 보너스 번호 검증

                return bonusNumber;
            }catch (NumberFormatException e){
                System.out.println("[ERROR] 숫자만 입력이 가능합니다.");
            }catch (IllegalArgumentException e){
                System.out.println(e.getMessage());
            }
        }
    }
}
