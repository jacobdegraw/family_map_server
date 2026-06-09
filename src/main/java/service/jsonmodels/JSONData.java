package service.jsonmodels;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.Reader;

public class JSONData {
    private static LocationData locationData;
    private static FNamesData fNamesData;
    private static MNamesData mNamesData;
    private static SNamesData sNamesData;


    public JSONData() {
        try {
            // Make gson object to deserialize
            Gson gson = new GsonBuilder().setPrettyPrinting().create();

            Reader locationsReader = new FileReader("json/locations.json");
            locationData = (LocationData)gson.fromJson(locationsReader, LocationData.class);

            Reader fNamesReader = new FileReader("json/fnames.json");
            fNamesData = (FNamesData)gson.fromJson(fNamesReader, FNamesData.class);

            Reader mNamesReader = new FileReader("json/mnames.json");
            mNamesData = (MNamesData)gson.fromJson(mNamesReader, MNamesData.class);

            Reader sNamesReader = new FileReader("json/snames.json");
            sNamesData = (SNamesData)gson.fromJson(sNamesReader, SNamesData.class);


        } catch (FileNotFoundException e){
            System.out.print("Premade json files not found\n");
            e.printStackTrace();
        }
    }

    public static String getFName() {
        double min = Math.ceil(0);
        double max = Math.floor(fNamesData.getData().length - 1);
        double value = Math.floor(Math.random() * (max - min + 1)) + min;
        int index = (int) value;
        return fNamesData.getData()[index];
    }

    public static String getMName() {
        double min = Math.ceil(0);
        double max = Math.floor(mNamesData.getData().length - 1);
        double value = Math.floor(Math.random() * (max - min + 1)) + min;
        int index = (int) value;
        return mNamesData.getData()[index];
    }

    public static String getSName() {
        double min = Math.ceil(0);
        double max = Math.floor(sNamesData.getData().length - 1);
        double value = Math.floor(Math.random() * (max - min + 1)) + min;
        int index = (int) value;
        return sNamesData.getData()[index];
    }

    public static Location getLocation(){
        double min = Math.ceil(0);
        double max = Math.floor(sNamesData.getData().length - 1);
        double value = Math.floor(Math.random() * (max - min + 1)) + min;
        int index = (int) value;
        return locationData.getData()[index];
    }

    @Override
    public  String toString() {
        return "JSONData{\n" +
                "locationData = " + locationData.toString() + "\n" +
                "fNamesData = " + fNamesData.toString() + "\n" +
                "mNamesData = " + mNamesData.toString() + "\n" +
                "sNamesData = " + sNamesData.toString() + "\n" +
                "}";
    }

    public static String jsonDataString() {
        return "JSONData{\n" +
                "locationData = " + locationData.toString() + "\n" +
                "fNamesData = " + fNamesData.toString() + "\n" +
                "mNamesData = " + mNamesData.toString() + "\n" +
                "sNamesData = " + sNamesData.toString() + "\n}\n";
    }

}
