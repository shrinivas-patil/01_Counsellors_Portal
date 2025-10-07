package in.shrii.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.shrii.entities.Counsellor;

public interface CounsellorRepo extends JpaRepository<Counsellor, Integer>{

	//select * from counsellor_tbl where email=:email
	public Counsellor findByEmail(String email);
	
	//select * from counsellor_tbl where email=:email and pwd=:pwd
	public Counsellor findByEmailAndPwd(String email, String pwd);
	
}
