public class Car implements INavigate {
    @Override
    public void CalculateRoute(String startPoint, String endPoint) {
        System.out.println("Calculating route by car from " + startPoint + " to " + endPoint);
    }
}
