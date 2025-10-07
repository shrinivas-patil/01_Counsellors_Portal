package in.shrii.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import in.shrii.entities.Enquiry;

public interface EnquiryRepo extends JpaRepository<Enquiry, Integer>{
	
	@Query(value = "SELECT * FROM enquiry_tbl WHERE counsellor_id = :cid", nativeQuery = true)
	List<Enquiry> getEnquriesbyCounsellorId(@Param("cid") Integer counsellorId);


}
