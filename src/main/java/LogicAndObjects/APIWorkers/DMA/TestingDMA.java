package LogicAndObjects.APIWorkers.DMA;

import LogicAndObjects.APIWorkers.API_Getter;
import LogicAndObjects.APIWorkers.DMA.AllPV.AllPv;
import LogicAndObjects.APIWorkers.Exceptions.GetException;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;

public class TestingDMA {
    public static void main(String[] args) throws GetException {
        try {
//            String jsonFile = "G:\\test.json";
//            ArrayList<String> testing = new ArrayList<>(Files.readAllLines(Paths.get(jsonFile)));
//            StringBuilder json = new StringBuilder();
//            testing.forEach(str -> json.append(str).append("\n"));
//            String body = json.toString();
            DMA_Requests divaModArchiveAPI = new DMA_Requests();
            API_Getter api_getter = divaModArchiveAPI.getAllPVs();
            if (api_getter.getStatusCode() != 200)
                throw new GetException("Bad status code: " + api_getter.getStatusMessage());


            String body = api_getter.getBody();
            AllPv allPv = AllPv.parse(body);

            File testOutput = new File("G:\\output_test.json");
            if (!testOutput.exists()) testOutput.createNewFile();
            AllPv.serialize(allPv, testOutput.getAbsolutePath());
//            System.out.println(allPv);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
