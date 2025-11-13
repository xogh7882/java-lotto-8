package lotto.presentation;

import java.util.Map;
import lotto.domain.Rank;

public class OutputView {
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
