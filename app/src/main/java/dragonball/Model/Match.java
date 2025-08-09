package dragonball.Model;

import org.checkerframework.checker.units.qual.C;

public class Match {
    private Character fighter1;
    private Character fighter2;

    public Match() {
        this(null, null);
    }

    public Match(Character fighter1) {
        this(fighter1, null);
    }

    public Match(Character fighter1, Character fighter2) {
        this.fighter1 = fighter1;
        this.fighter2 = fighter2;
    }

    public void setFighter1(Character fighter1) {
        this.fighter1 = fighter1;
    }

    public void setFighter2(Character fighter2) {
        this.fighter2 = fighter2;
    }

    @Override
    public String toString() {
        return "Match{" + fighter1.name + " vs " + fighter2.name + " }";
    }
}
