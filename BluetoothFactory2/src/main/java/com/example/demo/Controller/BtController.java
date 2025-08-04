package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Bluetooth2;
import com.example.demo.Service.BluetoothImpl1;
import com.example.demo.Service.BluetoothImpl2;
import com.example.demo.Service.BtService;

@RestController
public class BtController {
	
	@Autowired
	ApplicationContext ac;
	
	BtService bs;
	@PostMapping("bluetooth")
	public String addBt(@RequestBody Bluetooth2 b)
	{
		if(b.getType().equals("earbuds"))
		
			bs=(BluetoothImpl2) ac.getBean("bluetoothImpl2");
		if(b.getType().equals("earphone"))	
			bs=(BluetoothImpl1) ac.getBean("bluetoothImpl1");

		
		bs.saveInfo(b);
		return "bluetooth is ready";
	}

}
