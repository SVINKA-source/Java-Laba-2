public class Route {
    private City destination;
    private int cost;

    public Route() {
        this(null, 0);
    }

    public Route(City destination, int cost) {
        this.destination = destination;
        this.cost = cost;
    }

    public City getDestination() {
        return destination;
    }

    public void setDestination(City destination) {
        this.destination = destination;
    }

    public int getCost() {
        return cost;
    }

    public void setCost(int cost) {
        this.cost = cost;
    }

    @Override
    public String toString() {
        String cityName = (destination != null) ? destination.getName() : "неизвестно";
        return cityName + ": " + cost;
    }
}