public class Walk implements INavigate {
    @Override
    public void CalculateRoute(String startPoint, String endPoint) {
        System.out.println("Calculating route by walking from " + startPoint + " to " + endPoint);
    }
}
