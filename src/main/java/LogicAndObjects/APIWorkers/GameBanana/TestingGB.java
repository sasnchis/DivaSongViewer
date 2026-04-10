package LogicAndObjects.APIWorkers.GameBanana;

import LogicAndObjects.APIWorkers.DMA.AllPV.AllPv;
import LogicAndObjects.APIWorkers.Exceptions.GetException;
import LogicAndObjects.APIWorkers.GameBanana.Base.GB_GameInfo;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;

public class TestingGB {
    public static void main(String[] args) throws GetException {
        try {
            String jsonFile = "G:\\GB_test2.json";
            ArrayList<String> testing = new ArrayList<>(Files.readAllLines(Paths.get(jsonFile)));
            StringBuilder json = new StringBuilder();
            testing.forEach(str -> json.append(str).append("\n"));
//        DMA_Requests divaModArchiveAPI = new DMA_Requests();
//        API_Getter api_getter = divaModArchiveAPI.getAllPVs();
//        if (api_getter.getStatusCode() != 200)
//            throw new GetException("Bad status code: " + api_getter.getStatusMessage());

            String body = json.toString();
            GB_GameInfo obj = GB_GameInfo.parse(body);

            File testOutput = new File("G:\\output_GB_test2.json");
            if (!testOutput.exists()) testOutput.createNewFile();
            GB_GameInfo.serialize(obj, testOutput.getAbsolutePath());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
