public class FootballPlayer {
    private String name;
    private String position;
    private int age;
    private String club;
    private String country;
    private int shirtNumber;
    private int goalsScored;

    public static final FootballPlayer defaultPlayer =
            new FootballPlayerBuilder("Moises Caicedo", "Central Defending Midfielder")
                    .age(23)
                    .club("Chelsea")
                    .country("Equador")
                    .shirtNumber(25)
                    .goalsScored(15)
                    .build();

    FootballPlayer(FootballPlayerBuilder builder) {
        this.name = builder.getName();
        this.position = builder.getPosition();
        this.age = builder.getAge();
        this.club = builder.getClub();
        this.country = builder.getCountry();
        this.shirtNumber = builder.getShirtNumber();
        this.goalsScored = builder.getGoalsScored();
    }

    @Override
    public String toString() {
        return name + " (" + position + ") - Age: " + age + ", Club: " + club + ", Country: " + country + ", Number: " + shirtNumber + ", Goals: " + goalsScored;
    }
}
