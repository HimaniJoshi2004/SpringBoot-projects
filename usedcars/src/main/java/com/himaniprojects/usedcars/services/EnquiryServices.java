package com.himaniprojects.usedcars.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.himaniprojects.usedcars.entities.Enquiry;
import com.himaniprojects.usedcars.repositories.EnquiryRepo;

@Service
public class EnquiryServices {
	
	@Autowired
	private EnquiryRepo enqRepo;
	public String addNewEnquiry(Enquiry e)
	{
		enqRepo.save(e);
		return "success";
	}


}
