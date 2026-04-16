package com.secA.app.repositories;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.secA.app.models.Items;
import com.secA.app.models.Seller;

@Repository
public class SellerRepository {

    public Map<Long, ArrayList<Items>> items = new HashMap<Long, ArrayList<Items>>();

    public Map<Long,Seller> seller = new HashMap<Long, Seller>();
    
    public String createItem(long sellerId, String itemName, double price,
                           String desc, String ratings, String sellerName) {

    	Items firstItem = new Items(itemName, price, desc, ratings, sellerName, sellerId);
    	
        if (items.containsKey(sellerId)) {

            Items newItem = new Items(itemName, price, desc, ratings, sellerName, sellerId);
            items.get(sellerId).add(newItem);
            return "Item Added";

        } else {

            ArrayList<Items> itemList = new ArrayList<Items>();

            itemList.add(firstItem);
            items.put(sellerId, itemList);
            return "First Item Added.";
        }
    }
	public ArrayList<Items> showItems(long sellerID) {
		return items.get(sellerID);
	}
}