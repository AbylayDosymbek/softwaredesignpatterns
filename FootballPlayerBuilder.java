public class FootballPlayerBuilder {
    private String name;
    private String position;
    private int age;
    private String club;
    private String country;
    private int shirtNumber;
    private int goalsScored;
    public FootballPlayerBuilder(String name, String position) {
        this.name = name;
        this.position = position;
    }

    public FootballPlayerBuilder age(int age) {
        this.age = age;
        return this;
    }

    public FootballPlayerBuilder club(String club) {
        this.club = club;
        return this;
    }

    public FootballPlayerBuilder country(String country) {
        this.country = country;
        return this;
    }

    public FootballPlayerBuilder shirtNumber(int shirtNumber) {
        this.shirtNumber = shirtNumber;
        return this;
    }

    public FootballPlayerBuilder goalsScored(int goalsScored) {
        this.goalsScored = goalsScored;
        return this;
    }

    public FootballPlayer build() {
        return new FootballPlayer(this);
    }

    public String getName() {
        return name;
    }

    public String getPosition() {
        return position;
    }

    public int getAge() {
        return age;
    }

    public String getClub() {
        return club;
    }

    public String getCountry() {
        return country;
    }

    public int getShirtNumber() {
        return shirtNumber;
    }

    public int getGoalsScored() {
        return goalsScored;
    }
}
