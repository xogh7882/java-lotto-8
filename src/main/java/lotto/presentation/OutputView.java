package lotto.presentation;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import lotto.domain.Lotto;
import lotto.domain.Rank;

public class OutputView {

    // 구매한 로또 출력
    public static void printLottos(List<Lotto> lottos) {
        System.out.println();
        System.out.println(lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            printLotto(lotto);
        }
    }

    private static void printLotto(Lotto lotto) {
        List<Integer> numbers = lotto.getNumbers();
        Collections.sort(numbers);  // 오름차순 정렬
        System.out.println(numbers);
    }


    public static void printTotalRank(Map<Rank, Integer> ranks) {
        System.out.println("\n당첨 통계");
        System.out.println("---");
        printRank(Rank.FIFTH, ranks);
        printRank(Rank.FOURTH, ranks);
        printRank(Rank.THIRD, ranks);
        printRank(Rank.SECOND, ranks);
        printRank(Rank.FIRST, ranks);
    }
    
    private static void printRank(Rank rank, Map<Rank, Integer> ranks) {
        System.out.println(rank.getDescription() + " - " + ranks.get(rank) + "개");
    }

    public static void printRate(double rate){
        System.out.printf("총 수익률은 %.1f%%입니다.\n", rate);
    }



}
