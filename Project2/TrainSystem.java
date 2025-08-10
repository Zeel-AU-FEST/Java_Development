package Project2;
import java.util.*;

public class TrainSystem {
    private Map<String,Train> trainMap=new HashMap<>();
    private Map<String,Station> stationMap=new HashMap<>();
    private List<Schedule> scheduleList=new ArrayList<>();

    public void addStation(Train train)
    {
        trainMap.put(train.getTrainid(),train);
    }
    public void addStation(Station station)
    {
        stationMap.put(station.getStationId(), station);
    }

    public void addSchedule(Schedule schedule)
    {
        scheduleList.add(schedule);
    }

}
