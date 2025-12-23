public class Navigate {
    private final INavigate strategy;
    public Navigate(INavigate way){
        this.strategy = way;
    }

    public void NavigateTo(String startPoint, String endPoint){
        strategy.CalculateRoute(startPoint, endPoint);
    }

}
