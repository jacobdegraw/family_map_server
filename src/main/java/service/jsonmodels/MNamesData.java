package service.jsonmodels;

import java.util.Arrays;

public class MNamesData {
    private String[] data;

    public String[] getData() {
        return data;
    }

    @Override
    public String toString() {
        return "MNamesData{" +
                "data=" + Arrays.toString(data) +
                '}';
    }
}
