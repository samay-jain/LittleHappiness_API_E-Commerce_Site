package com.endava.littlehappiness.service;

import com.endava.littlehappiness.dtos.RetailerDTO;
import com.endava.littlehappiness.entities.Retailer;

public interface RetailerService {
	public RetailerDTO addRetailer(Retailer retailer);
	public RetailerDTO editRetailer(Retailer retailer);
	public void deleteRetailer(int id);
}
