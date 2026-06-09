package service.jsonmodels;

import java.util.Arrays;

public class SNamesData {
    private String[] data;

    public String[] getData() {
        return data;
    }

    @Override
    public String toString() {
        return "SNamesData{" +
                "data=" + Arrays.toString(data) +
                '}';
    }
}
