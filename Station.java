import java.util.HashSet;

class Station{
    String name;
    String lineColor;
    boolean inService;
    
    Station previous;
    Station next;

    public Station(String color, String stationName){
        this.lineColor = color;
        this.name = stationName;
        this.inService = true;
        this.previous = null;
        this.next = null;
    }

    public void addNext(Station s){
        this.next = s;
        s.previous = this;
    }

    public void addPrev(Station s){
        this.previous = s;
        s.next = this;
    }

    public void connect(Station s) {
        this.next = s;
        s.previous = this;
    }

    public boolean isAvailable() {
        return this.inService;
    }

    public void switchAvailable(){
        if (inService == true){
            inService = false;
        } else {
            inService = true;
        }
    }

    @Override
    public boolean equals(Object obj){
        if (this == obj) {
            return true;
        }
        
        if (!(obj instanceof Station)) {
            return false;
        }
        
        Station other = (Station) obj;
        
        return this.lineColor.equals(other.lineColor) 
            && this.name.equals(other.name);
    }

    public String toString(){
        String PrevName = "none";
        String NextName = "none";

        if (this.previous != null){
            PrevName = this.previous.name;
        }

        if (this.next != null){
            NextName = this.next.name;
        }

        return "STATION " + name + ": " + lineColor + 
            " line, in service: " + inService + ", previous station: " 
            + PrevName + ", next station: " + NextName; 
    }

    public int tripLength(Station dest) {
        HashSet<Station> visited = new HashSet<Station>();
        return tripLengthHelper(dest, visited);
    }

    private int tripLengthHelper(Station dest, HashSet<Station> visited) {

        System.out.println("Visiting: " + this.name);
        
        if (this.equals(dest)) {
            return 0;
        }
        
        if (visited.contains(this)) {
            return Integer.MAX_VALUE;
        }
        
        visited.add(this);
        
        int minStops = Integer.MAX_VALUE;
        
        if (this.next != null && this.next.isAvailable()) {
            int stopsViaNext = this.next.tripLengthHelper(dest, visited);
            if (stopsViaNext != Integer.MAX_VALUE) {
                minStops = Math.min(minStops, 1 + stopsViaNext);
            }
        }
        
        if (this instanceof TransferStation) {
            TransferStation ts = (TransferStation) this;
            for (Station transfer : ts.otherStations) {
                if (transfer != null && transfer.isAvailable()) {
                    int stopsViaTransfer = transfer.tripLengthHelper(dest, visited);
                    if (stopsViaTransfer != Integer.MAX_VALUE) {
                        minStops = Math.min(minStops, 1 + stopsViaTransfer);
                    }
                }
            }
        }
        
        return minStops;
    }
}