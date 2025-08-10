package Project2;
import java.util.*;

public class Station {
    private String stationId;
    private String stationName;
    private List<Platform> platformlist;

    public Station(String stationId, List<Platform> platformlist, String stationName) {
        this.stationId = stationId;
        this.platformlist = new ArrayList<>();
        this.stationName = stationName;
    }

    public String getStationId() {
        return stationId;
    }

    public void setStationId(String stationId) {
        this.stationId = stationId;
    }

    public String getStationName() {
        return stationName;
    }

    public void setStationName(String stationName) {
        this.stationName = stationName;
    }

    public List<Platform> getPlatformlist() {
        return platformlist;
    }

    public void setPlatformlist(List<Platform> platformlist) {
        this.platformlist = platformlist;
    }

    @Override
    public String toString() {
        return "Station{" +
                "stationId='" + stationId + '\'' +
                ", stationName='" + stationName + '\'' +
                ", platformlist=" + platformlist +
                '}';
    }
}
