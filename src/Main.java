
public class Main {
    public static void main(String[] args) {
        Navigate navStrategy;
        navStrategy = new Navigate(new Car());
        navStrategy.NavigateTo("Office", "School");

        navStrategy = new Navigate( new Walk());
        navStrategy.NavigateTo("Home", "Park");

    }
}