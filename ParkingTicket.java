package com.wipro.plms.entity;
public class ParkingTicket {
	private String ticketId;
	private String vehicleNumber;
	private String slotId;
	private long entryTime;
	private long exitTime;
	private double totalFee;	
	public String getTicketId() {
		return ticketId;
	}
	public void setTicketId(String ticketId) {
		this.ticketId = ticketId;
	}
	public String getVehicleNumber() {
		return vehicleNumber;
	}
	public void setVehicleNumber(String vehicleNumber) {
		this.vehicleNumber = vehicleNumber;
	}
	public String getSlotId() {
		return slotId;
	}
	public void setSlotId(String slotId) {
		this.slotId = slotId;
	}
	@Override
	public String toString() {
		return "ParkingTicket [ticketId=" + ticketId + ", vehicleNumber=" + vehicleNumber + ", slotId=" + slotId
				+ ", entryTime=" + entryTime + ", exitTime=" + exitTime + ", totalFee=" + totalFee + "]";
	}
	public long getEntryTime() {
		return entryTime;
	}
	public void setEntryTime(long entryTime) {
		this.entryTime = entryTime;
	}
	public long getExitTime() {
		return exitTime;
	}
	public void setExitTime(long exitTime) {
		this.exitTime = exitTime;
	}
	public double getTotalFee() {
		return totalFee;
	}
	public void setTotalFee(double totalFee) {
		this.totalFee = totalFee;
	}	
}