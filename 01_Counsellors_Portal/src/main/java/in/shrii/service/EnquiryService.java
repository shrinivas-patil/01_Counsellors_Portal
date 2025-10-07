package in.shrii.service;

import java.util.List;

import in.shrii.dto.ViewEnqsFilterRequest;
import in.shrii.entities.Enquiry;

public interface EnquiryService {
	
	public boolean addEnquiry(Enquiry enq, Integer counsellerId) throws Exception;
	
	public List<Enquiry> getAllEnquiries(Integer counsellerId);
	
	public List<Enquiry> getEnquiresWithFilter(ViewEnqsFilterRequest filterEeq, 
			Integer counsellerId);
	
	public Enquiry getEnquiyId(Integer enqId);

}
