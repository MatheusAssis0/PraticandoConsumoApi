package models;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileWriter;
import java.io.IOException;

public class CreateFile {



    public void generateFile(Addres addres) throws IOException {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();

        FileWriter fileWriter = new FileWriter(addres.cep() + ".json");
        fileWriter.write(gson.toJson(addres));
        fileWriter.close();
    }
}
