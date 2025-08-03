package com.example.demo.Service;

import com.example.demo.Entity.Bluetooth;

public interface BluetoothService {
	public void deleteBtInfo(int id);
	public void deleteAll();
	
	public void btInfo(Bluetooth b);
	public Bluetooth getInfo(int id);

}
