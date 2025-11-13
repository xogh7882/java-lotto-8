package lotto.presentation;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;
import lotto.domain.Lotto;

public class Application {
    public static void main(String[] args) {
        // 가격 입력
        int buyNum = InputView.inputCash();

        // 로또 생성
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < buyNum; i++) {
            Lotto lotto = new Lotto(Randoms.pickUniqueNumbersInRange(1,45,6));
        }


    }
}
