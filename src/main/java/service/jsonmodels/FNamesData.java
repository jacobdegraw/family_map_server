package service.jsonmodels;

import java.util.Arrays;

public class FNamesData {
    private String[] data;

    private FNamesData(String[] data) {
        this.data = data;
    }

    public String[] getData() {
        return data;
    }

    @Override
    public String toString() {
        return "FNamesData{" +
                "data=" + Arrays.toString(data) +
                '}';
    }
}
