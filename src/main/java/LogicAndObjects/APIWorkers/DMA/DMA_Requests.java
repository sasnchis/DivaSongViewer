package LogicAndObjects.APIWorkers.DMA;

import LogicAndObjects.APIWorkers.API_Getter;

public class DMA_Requests {
    private static final String site = "https://divamodarchive.com/api/v1/";

    public API_Getter getAllPVs() {
        String targetAPI = "ids/all_pvs";
        return API_Getter.requestGET(site, targetAPI);
    }

    public API_Getter getNewClassicSongs() {
        String targetAPI = "ids/nc_songs";
        return API_Getter.requestGET(site, targetAPI);
    }

    public API_Getter getPosts() {
        String targetAPI = "posts";
        return API_Getter.requestGET(site, targetAPI);
    }

    public API_Getter getPostsById(int postId) {
        String targetAPI = "posts/"+postId;
        return API_Getter.requestGET(site, targetAPI);
    }

    public API_Getter getPostsByIdDetail(int postId) {
        String targetAPI = "posts/"+postId+"/detail";
        return API_Getter.requestGET(site, targetAPI);
    }
}
