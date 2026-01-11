import models.APIConsume;
import models.Addres;
import models.CreateFile;

import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {

        var scanner = new Scanner(System.in);
        var apiConsume = new APIConsume();
        var createFile = new CreateFile();

        System.out.println("Digite o número do CEP:");

        try{
            Addres addres = apiConsume.consume(scanner.next());
            System.out.println(addres);
            createFile.generateFile(addres);
        }
        catch (RuntimeException e)
        {
            System.out.println(e.getMessage());
        }
    }
}