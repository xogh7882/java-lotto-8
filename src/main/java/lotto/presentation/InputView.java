package lotto.presentation;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    public static int inputCash() {
        System.out.println("구입금액을 입력해 주세요.");
        while(true){
            String input = Console.readLine();
            try{
                int cash = Integer.parseInt(input);
                if(cash < 0){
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
}
