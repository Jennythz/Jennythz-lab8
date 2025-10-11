class EndStation extends Station{

    public EndStation(String color, String stationName){
        super(color, stationName);
    }

    public void makeEnd(){
        if (this.next != null && this.previous == null) {
            this.previous = this.next;
        }
        
        if (this.previous != null && this.next == null) {
            this.next = this.previous;
        }
    }

    @Override
    public String toString(){

        String PrevName = "none";
        String NextName = "none";

        if (this.previous != null){
            PrevName = this.previous.name;
        }

        if (this.next != null){
            NextName = this.next.name;
        }

        return "ENDSTATION " + name + ": " + lineColor + 
            " line, in service: " + inService + ", previous station: " 
            + PrevName + ", next station: " + NextName; 
    }
}