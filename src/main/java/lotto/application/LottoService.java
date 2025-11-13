package lotto.application;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.WinningNumber;

public class LottoService {

    // 로또 생성
    public List<Lotto> createLottos(int buyNum) {
        List<Lotto> lottos = new ArrayList<Lotto>();
        for (int i = 0; i < buyNum; i++) {
            Lotto lotto = new Lotto(Randoms.pickUniqueNumbersInRange(1,45,6));
            lottos.add(lotto);
        }
        return lottos;
    }

    // 몇등이 몇개 당첨되었는지?
    public Map<Rank, Integer> NumberOfRanks(List<Lotto> lottos, WinningNumber winningNumber) {
        Map<Rank, Integer> ranks = init();
        for(Lotto lotto : lottos) {
            Rank rank = winningNumber.calcRank(lotto);
            if(rank != Rank.NONE){
                ranks.put(rank, ranks.get(rank) + 1);
            }
        }
        return ranks;
    }

    // HashMap 초기화 ( 미리 0개 넣어주기 )
    private Map<Rank, Integer> init() {
        Map<Rank, Integer>  map = new HashMap<>();
        map.put(Rank.FIRST, 0);
        map.put(Rank.SECOND, 0);
        map.put(Rank.THIRD, 0);
        map.put(Rank.FOURTH, 0);
        map.put(Rank.FIFTH, 0);
        return map;
    }


    // 전체 수익률 계산
    public double calcMoney(int buyNum, Map<Rank, Integer> ranks) {
        int total = 0;
        total += Rank.FIRST.getMoney() * ranks.get(Rank.FIRST);
        total += Rank.SECOND.getMoney() * ranks.get(Rank.SECOND);
        total += Rank.THIRD.getMoney() * ranks.get(Rank.THIRD);
        total += Rank.FOURTH.getMoney() * ranks.get(Rank.FOURTH);
        total += Rank.FIFTH.getMoney() * ranks.get(Rank.FIFTH);
        
        return (double) total / (buyNum*1000) * 100;
    }

}
