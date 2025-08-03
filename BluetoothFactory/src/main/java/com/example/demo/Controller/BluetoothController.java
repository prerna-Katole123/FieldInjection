package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Bluetooth;
import com.example.demo.Service.BluetoothService;

@RestController
public class BluetoothController {
	
	
	
	@Autowired
	BluetoothService bs;
	
	@PostMapping("bluetooth")
	public void addBluetooth(@RequestBody Bluetooth b)
	{
		bs.btInfo(b);
	}
	@DeleteMapping("bluetooth/{id}")
	public void deleteInfo(@PathVariable int id)
	{
		bs.deleteBtInfo(id);
	}
	@DeleteMapping("bluetooths")
	public void deleteAll()
	{
		bs.deleteAll();
	}
	@GetMapping("bluetooth/{id}")
	public Bluetooth getInfo(@PathVariable int id)
	{
		
		return bs.getInfo(id);
		
	}

}
