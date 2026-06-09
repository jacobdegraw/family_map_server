package service.jsonmodels;

import java.util.Arrays;

public class LocationData {
    private Location[] data;

    public LocationData(Location[] data) {
        this.data = data;
    }

    public Location[] getData() {
        return data;
    }

    @Override
    public String toString() {
        return "LocationData{" +
                "data=" + Arrays.toString(data) +
                '}';
    }
}
