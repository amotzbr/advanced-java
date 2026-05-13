import java.util.HashMap;

public class MeetingManger {
    HashMap<String, String> meetings = new HashMap<>();

    public String getMeetings(String dateKey) {
        return meetings.getOrDefault(dateKey, "");
    }

    public void setMeetings(String dateKey, String text) {
        meetings.put(dateKey, text);
    }

}
