package com.secA.app.controllers;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;

import com.secA.app.models.Items;
import com.secA.app.models.Seller;
import com.secA.app.repositories.SellerRepository;

public class AdminRepository {
	
	@Autowired
	SellerRepository repo;
	public String updateItem(long sellerId, int itemIndex) {
		try {
			ArrayList<Items> itemList = repo.items.get(sellerId);
			
			Items updateItem = itemList.get(0);
			
			updateItem.setName("HP | Laptop i5 12Gen");
			
			return "Item updated Successfully.";
		} catch (Exception e) {
			return "Item update failed.";
		}
		
	}
	
	
	
	public void manageAccess(long sellerId) {
		Seller seller = repo.seller.get(sellerId);
		
		if(seller.isBanned() == false) {
			seller.setBanned(true);
			return;
		}
		seller.setBanned(false);
	}
}