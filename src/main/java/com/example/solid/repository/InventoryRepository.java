
package com.example.solid.repository;

import com.example.solid.domain.Product;

public interface InventoryRepository {
	
	Product findBySku(String sku);

	boolean reserve(String sku, int qty);
	
}
