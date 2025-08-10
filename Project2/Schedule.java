package Project2;
import java.util.*;

public class Schedule {
    private String  ArrivalTime;
    private String  DepartureTime;
    private Train train;
    private Platform platform;
    private Station station;

    public Schedule(String arrivalTime, Station station, Platform platform, String departureTime, Train train) {
        ArrivalTime = arrivalTime;
        this.station = station;
        this.platform = platform;
        DepartureTime = departureTime;
        this.train = train;
    }

    public String getArrivalTime() {
        return ArrivalTime;
    }

    public void setArrivalTime(String arrivalTime) {
        ArrivalTime = arrivalTime;
    }

    public String getDepartureTime() {
        return DepartureTime;
    }

    public void setDepartureTime(String departureTime) {
        DepartureTime = departureTime;
    }

    public Train getTrain() {
        return train;
    }

    public void setTrain(Train train) {
        this.train = train;
    }

    public Platform getPlatform() {
        return platform;
    }

    public void setPlatform(Platform platform) {
        this.platform = platform;
    }

    public Station getStation() {
        return station;
    }

    public void setStation(Station station) {
        this.station = station;
    }

    @Override
    public String toString() {
        return "Schedule{" +
                "ArrivalTime='" + ArrivalTime + '\'' +
                ", DepartureTime='" + DepartureTime + '\'' +
                ", train=" + train +
                ", platform=" + platform +
                ", station=" + station +
                '}';
    }
}
