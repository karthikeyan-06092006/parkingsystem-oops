package com.wipro.plms.service;
import java.util.ArrayList;
import com.wipro.plms.util.*;
import com.wipro.plms.*;
import com.wipro.plms.entity.*;
public class ParkingService {
	private ArrayList<ParkingSlot> slots;
	private ArrayList<ParkingTicket> tickets;
	public ParkingService(ArrayList<ParkingSlot> slots, ArrayList<ParkingTicket> tickets) {
		super();
		this.slots = slots;
		this.tickets = tickets;
	}
	public ParkingTicket assignslot(Vehicle vehicle) throws ParkingFullException, InvalidVehicleException{
		if(vehicle==null) {
			throw new InvalidVehicleException();
		}
		ParkingTicket t=new ParkingTicket();
		for(ParkingSlot slot:slots) {
			if(!slot.isOccupied()) {
				slot.setOccupied(true);
				slot.setVehicleNumber(vehicle.getVehicleNumber());
				t.setEntryTime(System.currentTimeMillis());
				t.setSlotId(slot.getSlotId());
				t.setVehicleNumber(vehicle.getVehicleNumber());
				t.setTicketId("T101");
				tickets.add(t);
				break;
			}
			else {
				throw new ParkingFullException();
			}
		}			
		return t;
	}
	public double exitVehicle(String ticketId)
            throws TicketNotFoundException, SlotOperationException {
        ParkingTicket ticket = null;
        for (ParkingTicket t : tickets) {
            if (t.getTicketId().equals(ticketId)) {
                ticket = t;
                break;
            }
        }
        if (ticket == null) {
            throw new TicketNotFoundException();
        }
        long exitTime = System.currentTimeMillis();
        ticket.setExitTime(exitTime);
        long durationMillis = exitTime - ticket.getEntryTime();
        double hours = durationMillis / (1000.0 * 60 * 60);
        if (hours < 1) {
            hours = 1;
        }
        double fee = hours * 50.0;
        ticket.setTotalFee(fee);
        for (ParkingSlot slot : slots) {
            if (slot.getSlotId().equals(ticket.getSlotId())) {
                slot.setOccupied(false);
                slot.setVehicleNumber(null);
                break;
            }
        }
        return fee;
    }	
	public void printOccupiedSlots() {
		int c=0;
		for(ParkingSlot s:slots) {
			if(s.isOccupied()) {
			System.out.println(s.getSlotId());
			c++;
			}
		}
		if(c==0) {
			System.out.println("No slots are occupied");
		}
	}
	public void printAvailableSlots() {
		for(ParkingSlot sl:slots) {
			if(sl==null) {
				System.out.println("Available");
			}
			else {
				System.out.println("Slot Occupied");
			}
		}
	}
	public void printTicketHistory() {
		for(ParkingTicket t:tickets) {
			System.out.println(t.toString());
		}		
	}
	
}
