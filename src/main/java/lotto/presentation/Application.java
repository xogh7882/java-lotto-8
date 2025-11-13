package lotto.presentation;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import lotto.application.LottoService;
import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.WinningNumber;

public class Application {
    public static void main(String[] args) {
        // 가격 입력
        int buyNum = InputView.inputCash();

        // 로또 생성
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < buyNum; i++) {
            Lotto lotto = new Lotto(Randoms.pickUniqueNumbersInRange(1,45,6));
            lottos.add(lotto);
        }

        // 당첨 번호 입력
        List<Integer> winningNumbers = InputView.inputWinningNumbers();

        // 보너스 번호 입력
        int bonusNumber = InputView.inputBounsNumber(winningNumbers);

        // WinningNumber 객체 생성
        WinningNumber winningNumber = new WinningNumber(winningNumbers, bonusNumber);

        // 당첨 개수 계산
        LottoService lottoService = new LottoService();
        Map<Rank, Integer> ranks = lottoService.NumberOfRanks(lottos, winningNumber);

        // 당첨 개수 출력
        OutputView.printTotalRank(ranks);

        // 수익률 계산
        double rate = lottoService.calcMoney(buyNum, ranks);

        // 수익률 출력
        OutputView.printRate(rate);


    }
}
