//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Study studyStrategy;
        System.out.println("Study Plan for today:");
        studyStrategy = new Study(new Revise());
        studyStrategy.studyPlan("Design Patterns",1);
        studyStrategy = new Study(new MockSession());
        studyStrategy.studyPlan("Java Programming",2);
        studyStrategy = new Study(new DeepStudy());
        studyStrategy.studyPlan("System Design",3);

    }
}