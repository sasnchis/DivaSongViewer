package LogicAndObjects.APIWorkers.DMA.NcSong;

import LogicAndObjects.APIWorkers.DMA.PVs.UploadedPVs;
import LogicAndObjects.APIWorkers.DMA.Posts.Posts;
import Utility.ReadersAndWriters.TxtWriter;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;

public class NewClassicSongs {
    @SerializedName("nc_songs")
    private ArrayList<NcSong> ncSongs;

    private HashMap<String, ArrayList<UploadedPVs>> pvs;

    private HashMap<String, Posts> posts;

    public ArrayList<NcSong> getNcSongs() {
        return ncSongs;
    }

    public HashMap<String, ArrayList<UploadedPVs>> getPvs() {
        return pvs;
    }

    public HashMap<String, Posts> getPosts() {
        return posts;
    }

    public static NewClassicSongs parse(String json) {
        try {
            Gson gson = new GsonBuilder().create();
            NewClassicSongs newClassicSongs = gson.fromJson(json, NewClassicSongs.class);
            return newClassicSongs;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static void serialize(NewClassicSongs allPvJson, String pathTo) {
        try {
            TxtWriter writer = new TxtWriter(new File(pathTo));
            Gson gson = new GsonBuilder()
                    .setPrettyPrinting()
                    .serializeNulls()
                    .create();
            writer.writingToFile(gson.toJson(allPvJson));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
