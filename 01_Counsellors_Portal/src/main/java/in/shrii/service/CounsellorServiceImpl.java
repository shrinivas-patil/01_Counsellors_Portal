package in.shrii.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.shrii.dto.DashboardResponse;
import in.shrii.entities.Counsellor;
import in.shrii.entities.Enquiry;
import in.shrii.repository.CounsellorRepo;
import in.shrii.repository.EnquiryRepo;

@Service
public class CounsellorServiceImpl implements CounsellorService {

//	@Autowired
//	private CounsellorRepo counsellorRepo;
//	
//	@Autowired
//	private EnquiryRepo enqRepo;
	
	private CounsellorRepo counsellorRepo;
	
	private EnquiryRepo enqRepo;
	
	public CounsellorServiceImpl(CounsellorRepo counsellorRepo, EnquiryRepo enqRepo) {
		this.counsellorRepo = counsellorRepo;
		this.enqRepo = enqRepo;
	}
	
	@Override
	public Counsellor findByEmail(String email) {
		return counsellorRepo.findByEmail(email);
	}

	@Override
	public boolean register(Counsellor consellor) {
		Counsellor savedcounsellor = counsellorRepo.save(consellor);
		
		if(null != savedcounsellor.getCounsellorId()) {
			return true;
		}
		return false;
	}

	@Override
	public Counsellor login(String email, String pwd) {
		Counsellor counsellor = counsellorRepo.findByEmailAndPwd(email, pwd);
		return counsellor;
	}

	@Override
	public DashboardResponse getDashboardInfo(Integer counsellorId) {
		
		DashboardResponse response = new DashboardResponse();
		
		List<Enquiry> enqList = enqRepo.getEnquriesbyCounsellorId(counsellorId);
		
		int totalEnq = enqList.size();
		
		int enrolledEnqs = enqList.stream()
								  .filter(e -> e.getEnqStatus().equals("Enrolled"))
								  .collect(Collectors.toList())
								  .size();
		
		int lostEnqs = enqList.stream()
							  .filter(e -> e.getEnqStatus().equals("Lost"))
				      		  .collect(Collectors.toList())
				      		  .size();
		
		int openEnqs = enqList.stream()
				  .filter(e -> e.getEnqStatus().equals("Open"))
	      		  .collect(Collectors.toList())
	      		  .size();
		
		response.setTotalEnqs(totalEnq);
		response.setEnrolledEnqs(enrolledEnqs);
		response.setLostEnqs(lostEnqs);
		response.setOpenEnqs(openEnqs);
		
		return response;
	}

}
