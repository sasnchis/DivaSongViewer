package LogicAndObjects.APIWorkers.DMA.Posts;

import LogicAndObjects.APIWorkers.Exceptions.APIException;
import LogicAndObjects.JsonAndConfigs.DivaModManagerJSON.DMMConfig;
import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import com.google.gson.*;
import com.google.gson.annotations.SerializedName;
import com.google.gson.stream.JsonReader;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class PostList {
    private ArrayList<Posts> posts;

    public ArrayList<Posts> getPosts() {
        return posts;
    }

    public static PostList parse(String json) throws APIException {
        try {
            PostList postList = new PostList();
            postList.posts = new ArrayList<>();
            Gson gson = new Gson();
            JsonArray jsonArray = JsonParser.parseString(json).getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                Posts post = gson.fromJson(jsonArray.get(i), Posts.class);
                postList.posts.add(post);
            }
            return postList;
        } catch (Exception e) {
            LogWorker.out(LogLevel.CRITICAL, LogType.API_DMA, PostList.class, "Something happening with loading Posts from DMA.", e);
            throw new APIException(e);
        }
    }
}
