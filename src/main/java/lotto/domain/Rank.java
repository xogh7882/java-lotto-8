package lotto.domain;

import java.util.Arrays;

public enum Rank {
    FIRST(6, false, 2_000_000_000, "6개 일치 (2,000,000,000원)"),
    SECOND(5, true, 30_000_000, "5개 일치, 보너스 볼 일치 (30,000,000원)"),
    THIRD(5, false, 1_500_000, "5개 일치 (1,500,000원)"),
    FOURTH(4, false, 50_000, "4개 일치 (50,000원)"),
    FIFTH(3, false, 5_000, "3개 일치 (5,000원)"),
    NONE(0, false, 0, "");

    private final int matchCouunt;
    private final boolean matchBonus;
    private final int money;
    private final String description;

    Rank(int matchCouunt, boolean matchBonus, int money, String description) {
        this.matchCouunt = matchCouunt;
        this.matchBonus = matchBonus;
        this.money = money;
        this.description = description;
    }

    public int getMoney(){
        return money;
    }

    public String getDescription(){
        return description;
    }

    public static Rank whatRank(int matchCount, boolean matchBonus){
       if(matchCount == 6) return FIRST;
       if(matchCount == 5 && matchBonus) return SECOND;
       if(matchCount == 5) return THIRD;
       if(matchCount == 4) return FOURTH;
       if(matchCount == 3) return FIFTH;
       return NONE;
    }
}
