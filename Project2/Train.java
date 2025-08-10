package Project2;

public class Train {
    private  String trainid;
    private  String trainName;
    private  String trainType;

    public Train(String trainid, String trainName, String trainType) {
        this.trainid = trainid;
        this.trainName = trainName;
        this.trainType = trainType;
    }

    public String getTrainid() {
        return trainid;
    }

    public void setTrainid(String trainid) {
        this.trainid = trainid;
    }

    public String getTrainName() {
        return trainName;
    }

    public void setTrainName(String trainName) {
        this.trainName = trainName;
    }

    public String getTrainType() {
        return trainType;
    }

    public void setTrainType(String trainType) {
        this.trainType = trainType;
    }

    @Override
    public String toString() {
        return "Train{" +
                "trainid='" + trainid + '\'' +
                ", trainName='" + trainName + '\'' +
                ", trainType='" + trainType + '\'' +
                '}';
    }
}
