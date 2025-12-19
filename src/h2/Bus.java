package h2;

import java.util.ArrayList;

public class Bus {
    private ArrayList<Passenger> passengers;

    public Bus(){
        this.passengers = new ArrayList<>();
    }

    public void enterBus(Passenger p){
        passengers.add(p);
    }
    
    private void exitBus(){
        for (int i = passengers.size() - 1; i >= 0; i--) {
            Passenger p = passengers.get(i);
            if (p.getVisited() == p.getPlanned()) {
                passengers.remove(i);
            }
        }
    }

    public void nextStop(Passenger[] boarding){
        for(Passenger p : passengers) {
            p.visitNextStop();
        }
        exitBus();

        for(Passenger p : boarding){
            passengers.add(p);
        }
    }

    public void nextStop(){
        nextStop(new Passenger[0]);
    }

    public ArrayList<Passenger> findPassengersWithoutTickets(){
        ArrayList<Passenger> removedPassengers = new ArrayList<>();

        for(int i = passengers.size() - 1; i >= 0; i--){
            Passenger p = passengers.get(i);

            if(!p.hasTicket()){
                removedPassengers.add(0, p);
                passengers.remove(i);
            }
        }
        return removedPassengers;
    }

    public void transferPassengers(Bus otherBus, String[] passengerNames) {
        for (int j = 0; j < passengers.size(); j++) {
            Passenger p = passengers.get(j);

            for (int i = 0; i < passengerNames.length; i++) {
                if (p.getName().equals(passengerNames[i])) {
                    otherBus.enterBus(p);
                    passengers.remove(j);
                    j--;
                    break;
                }
            }
        }
    }
}
