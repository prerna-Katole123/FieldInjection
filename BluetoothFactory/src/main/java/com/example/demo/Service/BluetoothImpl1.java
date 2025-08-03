package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;


import com.example.demo.Entity.Bluetooth;
import com.example.demo.Repository.BluetoothRepo;


public class BluetoothImpl1 implements BluetoothService{

	@Autowired
	BluetoothRepo br;
	@Override
	public void deleteBtInfo(int id) {
		
		br.deleteById(id);
	}

	@Override
	public void deleteAll() {
		br.deleteAll();
		
	}

	@Override
	public void btInfo(Bluetooth b) {
		br.save(b);
		
	}

	@Override
	public Bluetooth getInfo(int id) {
		return br.findById(id).get();
		
	}

}
