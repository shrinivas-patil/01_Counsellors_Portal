package in.shrii.service;

import java.util.List;

import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;


import in.shrii.dto.ViewEnqsFilterRequest;
import in.shrii.entities.Counsellor;
import in.shrii.entities.Enquiry;
import in.shrii.repository.CounsellorRepo;
import in.shrii.repository.EnquiryRepo;

import io.micrometer.common.util.StringUtils;

@Service
public class EnquiryServiceImpl implements EnquiryService {
	
	private EnquiryRepo enqRepo;
	
	private CounsellorRepo counsellorRepo;
	
	public EnquiryServiceImpl(EnquiryRepo enqRepo, CounsellorRepo counsellorRepo) {
		this.enqRepo = enqRepo;
		this.counsellorRepo = counsellorRepo;
	}

	@Override
	public boolean addEnquiry(Enquiry enq, Integer counsellerId) throws Exception {
		
		Counsellor counsellor = counsellorRepo.findById(counsellerId).orElse(null);
		
		if(counsellor == null) {
			throw new Exception("No counsellor found");
		}
		
		// associating counsellor to enquiry
		enq.setCounsellor(counsellor);
		
		Enquiry save = enqRepo.save(enq); // UPSERT (update + insert)
		
		if(save.getEnqId() != null) {
			return true;
		}
		
		return false;
	}

	@Override
	public List<Enquiry> getAllEnquiries(Integer counsellerId) {
		
		return enqRepo.getEnquriesbyCounsellorId(counsellerId);
	}

	@Override
	public Enquiry getEnquiyId(Integer enqId) {
		return enqRepo.findById(enqId).orElse(null);
	
	}
	
	@Override
	public List<Enquiry> getEnquiresWithFilter(ViewEnqsFilterRequest filterReq, Integer counsellerId) {
		
		//QBE implementation Dynamic Query Preparation
		
		Enquiry enq = new Enquiry(); // Entity
		
		if (StringUtils.isNotEmpty(filterReq.getClassMode())) {
			enq.setClassMode(filterReq.getClassMode());
		}
		
		if (StringUtils.isNotEmpty(filterReq.getCourseName())) {
			enq.setCourseName(filterReq.getCourseName());
		}
		
		if (StringUtils.isNotEmpty(filterReq.getEnqStatus())) {
			enq.setEnqStatus(filterReq.getEnqStatus());
		}
		
		Counsellor c = counsellorRepo.findById(counsellerId).orElse(null);
		enq.setCounsellor(c);
		 
		Example<Enquiry> of = Example.of(enq);
		 
		List<Enquiry> enqList = enqRepo.findAll(of);
		
		return enqList;
	}


}
