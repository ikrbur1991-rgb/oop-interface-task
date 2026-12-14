public class Main {
    public static void main(String[] args) {
        System.out.println("=== 1-TOPSHIRIQ: Sportchilar ierarxiyasi ===");
        Information footballPlayer = new FootballPlayer("Jasur", "Futbol", 9, "Paxtakor", 0, 2, 14);
        Information goalKeeper = new GoalKeeper("Sanjar", "Futbol", 1, "Paxtakor", 0, 1, 0, 48);
        Information volleyballPlayer = new VolleyballPlayer("Timur", "Voleybol", 5, "Samarqand", 85);
        Information setter = new Setter("Bobur", "Voleybol", 7, "Samarqand", 42, 30);
        Information basketballPlayer = new BasketballPlayer("Akmal", "Basketbol", 23, "Toshkent", 64);
        Information pointGuard = new PointGuard("Doston", "Basketbol", 3, "Toshkent", 38, 52);

        Information[] players = {footballPlayer, goalKeeper, volleyballPlayer, setter, basketballPlayer, pointGuard};
        for (Information player : players) {
            System.out.println(player.getInfo() + " | Jamoa: " + player.getTeamName());
        }

        System.out.println("\n=== 2-TOPSHIRIQ: Harorat konvertatsiyasi (Selsiy -> Kelvin, Farengeyt) ===");
        double celsius = 25.0;
        BaseConverter kelvinConverter = new KelvinConverter();
        BaseConverter fahrenheitConverter = new FahrenheitConverter();

        System.out.println(celsius + " °C -> " + kelvinConverter.convert(celsius) + " K");
        System.out.println(celsius + " °C -> " + fahrenheitConverter.convert(celsius) + " °F");
    }
}
