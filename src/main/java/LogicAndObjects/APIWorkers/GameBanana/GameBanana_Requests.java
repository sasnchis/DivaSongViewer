package LogicAndObjects.APIWorkers.GameBanana;

import LogicAndObjects.APIWorkers.API_Getter;

public class GameBanana_Requests {
    private static final String site = "https://gamebanana.com/apiv11/";

    public API_Getter getAllMods(int page) {
        String targetAPI = "Game/16522/Subfeed?_nPage="+page+"&_sSort=default";
        return API_Getter.requestGET(site, targetAPI);
    }

    public API_Getter getModDetail(long modId) {
        String targetAPI = "Mod/" + modId + "/ProfilePage";
        return API_Getter.requestGET(site, targetAPI);
    }

    public API_Getter getGameDetail() {
        String targetAPI = "Game/16522/ProfilePage";
        return API_Getter.requestGET(site, targetAPI);
    }

    public API_Getter getModsWithSearch(String search) {
        String targetAPI = "Util/Search/Results?_sSearchString="+search+"&_sModelName=Mod&idGameRow=16522";
        return API_Getter.requestGET(site, targetAPI);
    }

}
