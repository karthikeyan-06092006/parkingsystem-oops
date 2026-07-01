package com.wipro.plms.entity;

public class ParkingSlot {
	private String slotId;
	private boolean occupied;
	private String vehicleNumber;
	
	public ParkingSlot(String id,boolean occupied,String vechicleNumber) {
		this.slotId=id;
		this.occupied=occupied;
		this.vehicleNumber=vechicleNumber;
	}
	
	public String getSlotId() {
		return slotId;
	}
	public void setSlotId(String slotId) {
		this.slotId = slotId;
	}
	public boolean isOccupied() {
		return occupied;
	}
	public void setOccupied(boolean occupied) {
		this.occupied = occupied;
	}
	public String getVehicleNumber() {
		return vehicleNumber;
	}
	public void setVehicleNumber(String vehicleNumber) {
		this.vehicleNumber = vehicleNumber;
	}
	
	
}
