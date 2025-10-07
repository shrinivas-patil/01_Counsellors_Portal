package in.shrii.service;

import in.shrii.dto.DashboardResponse;
import in.shrii.entities.Counsellor;

public interface CounsellorService {

	public Counsellor findByEmail(String email);
	
	public boolean register(Counsellor consellor);
	
	public Counsellor login(String email, String pwd);
	
	public DashboardResponse getDashboardInfo(Integer counsellorId);
	
}
