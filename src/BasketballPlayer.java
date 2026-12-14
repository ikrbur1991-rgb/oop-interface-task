public class BasketballPlayer extends Player {
    private int numberOfGoals;

    public BasketballPlayer() {
    }

    public BasketballPlayer(String nameOfPlayer, String sportType, int numberPosition, String teamName,
                            int numberOfGoals) {
        super(nameOfPlayer, sportType, numberPosition, teamName);
        this.numberOfGoals = numberOfGoals;
    }

    public int getNumberOfGoals() {
        return numberOfGoals;
    }

    public void setNumberOfGoals(int numberOfGoals) {
        this.numberOfGoals = numberOfGoals;
    }

    @Override
    public String getInfo() {
        return super.getInfo() + ", Gollar/Savatchalar: " + numberOfGoals;
    }
}
