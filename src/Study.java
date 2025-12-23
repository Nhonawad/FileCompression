public class Study {
    private final Istudy studyStrategy;
    public Study(Istudy studyStrategy) {
        this.studyStrategy = studyStrategy;
    }
    public void studyPlan(String topic,int hours) {
        studyStrategy.studyTopic(topic, hours);
    }

}
