import java.util.ArrayList;

public class TransferStation extends Station {

    public ArrayList<Station> otherStations;

    public TransferStation(String color, String stationName) {
        super(color, stationName);
        this.otherStations = new ArrayList<Station>();
    }

    public void addTransferStationPrev(Station s) {
        this.otherStations.add(s);
        s.next = this;
    }

    public void addTransferStationNext(Station s) {
        this.otherStations.add(s);
        s.previous = this;
    }

    @Override
    public String toString() {
        String PrevName = "none";
        String NextName = "none";

        if (this.previous != null) {
            PrevName = this.previous.name;
        }

        if (this.next != null) {
            NextName = this.next.name;
        }

        String result = "TRANSFERSTATION " + name + ": " + lineColor + 
            " line, in service: " + inService + ", previous station: " 
            + PrevName + ", next station: " + NextName + "\n\tTransfers: \n";
        
        for (Station s : otherStations) {
            result += "\t" + s.toString() + "\n";
        }
        
        return result;
    }
}