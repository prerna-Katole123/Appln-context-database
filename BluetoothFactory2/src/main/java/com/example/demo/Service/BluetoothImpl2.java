package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Bluetooth2;
import com.example.demo.Repository.BtRepo;
@Service
public class BluetoothImpl2 implements BtService{
	@Autowired
	BtRepo br;
		@Override
		public String saveInfo(Bluetooth2 b) {
			b.setPrice(400);
			
			 br.save(b);
			return "bluetooth";
		}

	}

