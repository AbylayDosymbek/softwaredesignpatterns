public class Main {
    public static void main(String[] args) {
        FootballPlayer dejong = new FootballPlayerBuilder("Frenkie de Jong", "Center Midfielder")
                .age(28)
                .club("Barcelona")
                .country("Netherland")
                .shirtNumber(21)
                .goalsScored(55)
                .build();
        FootballPlayer caicedo = FootballPlayer.defaultPlayer;

        System.out.println(dejong);
        System.out.println(caicedo);
    }
}
