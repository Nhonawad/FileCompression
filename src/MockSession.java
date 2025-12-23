public class MockSession implements Istudy{
    @Override
    public void studyTopic(String topic, int hours) {
        System.out.println("Mock studying the topic: " + topic + " for " + hours + " hours.");
    }

}
