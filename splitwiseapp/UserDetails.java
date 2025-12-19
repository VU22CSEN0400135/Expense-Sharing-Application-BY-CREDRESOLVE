import java.util.HashMap;
import java.util.Map;

public class UserDetails {

    private Map<String, UserInfo> userMap = new HashMap<>();

    public void addUser(UserInfo userInfo) {
        userMap.put(userInfo.getId(), userInfo);
    }

    public Map<String, UserInfo> getUserMap() {
        return userMap;
    }
}
