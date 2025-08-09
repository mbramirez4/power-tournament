package dragonball.Model;

public class Character {
    public int id;
    public String name;
    public String ki;
    public String maxKi;
    public String race;
    public String gender;

    @Override
    public String toString() {
        return "Character{" +
                "name='" + name + '\'' +
                ", ki=" + ki +
                ", maxKi=" + maxKi +
                ", race='" + race + '\'' +
                ", gender='" + gender + '\'' +
                '}';
    }
}
