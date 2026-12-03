import java.util.Arrays;

public class City {
    private String name;
    private Route[] routes;

    public City() {
        this("Город", new Route[0]);
    }

    public City(String name) {
        this(name, new Route[0]);
    }

    public City(String name, Route[] routes) {
        this.name = (name == null || name.isBlank()) ? "Город" : name.trim();
        if (routes == null) {
            this.routes = new Route[0];
        } else {
            this.routes = Arrays.copyOf(routes, routes.length);
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.isBlank()) {
            this.name = name.trim();
        }
    }

    public Route[] getRoutes() {
        return Arrays.copyOf(routes, routes.length);
    }

    public void addRoute(City destination, int cost) {
        if (destination == null) {
            return;
        }
        routes = Arrays.copyOf(routes, routes.length + 1);
        routes[routes.length - 1] = new Route(destination, cost);
    }

    public void addRoute(Route route) {
        if (route == null) {
            return;
        }
        routes = Arrays.copyOf(routes, routes.length + 1);
        routes[routes.length - 1] = route;
    }

    @Override
    public String toString() {
        if (routes.length == 0) {
            return name + " (путей нет)";
        }
        StringBuilder sb = new StringBuilder(name + " -> [");
        for (int i = 0; i < routes.length; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(routes[i].toString());
        }
        sb.append("]");
        return sb.toString();
    }
}