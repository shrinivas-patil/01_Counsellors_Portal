package in.shrii.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import in.shrii.dto.ViewEnqsFilterRequest;
import in.shrii.entities.Enquiry;
import in.shrii.repository.EnquiryRepo;
import in.shrii.service.EnquiryService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class EnquiryController {

    private final EnquiryRepo enquiryRepo;
	
	private EnquiryService enquiryService;

	public EnquiryController(EnquiryService enquiryService, EnquiryRepo enquiryRepo) {
		this.enquiryService = enquiryService;
		this.enquiryRepo = enquiryRepo;
	}
	
	
	
	@PostMapping("/filter-enqs")
	public String filterEnquries(ViewEnqsFilterRequest viewEnqsFilterRequest, HttpServletRequest req, Model model) {
		
		// get existing session obj
		HttpSession session = req.getSession(false);
		Integer counsellorId = (Integer) session.getAttribute("counsellorId");
		
		List<Enquiry> enqsList = enquiryService.getEnquiresWithFilter(viewEnqsFilterRequest, counsellorId);
		
		model.addAttribute("enquiries", enqsList);
		
		return "viewEnqsPage";
	}
	
	@GetMapping("/view-enquiries")
	public String getEnquires(HttpServletRequest request, Model model) {
		
		// get existing session obj
		HttpSession session = request.getSession(false);
		Integer counsellorId = (Integer) session.getAttribute("counsellorId");
		
		List<Enquiry> enqList = enquiryService.getAllEnquiries(counsellorId);
		
		model.addAttribute("enquiries", enqList);
		
		// search form binding object
		ViewEnqsFilterRequest filterReq = new ViewEnqsFilterRequest();
		model.addAttribute("viewEnqsFilterRequest" ,filterReq);
		
		return "viewEnqsPage";
		
	}
	
	
	@GetMapping("/enquiry")
	public String addEnquirypage(Model model) {
		Enquiry enqObj = new Enquiry();
		model.addAttribute("enq", enqObj);
		return "enquiryForm";
	}
	
	@GetMapping("/editEnq")
	public String editEnquiry(@RequestParam("enqId") Integer enqId, Model model) {
		
		Enquiry enquiry = enquiryService.getEnquiyId(enqId);
		model.addAttribute("enq", enquiry);
		
		return "enquiryForm";
	}
	
	
	@PostMapping("/addEnq")
	public String handleAddEnquriy(@ModelAttribute("enq") Enquiry enq, HttpServletRequest req, Model model) throws Exception {
		
		//get existing session obj
		HttpSession session = req.getSession(false);
		Integer counsellorId = (Integer) session.getAttribute("counsellorId");
		
		boolean isSaved = enquiryService.addEnquiry(enq, counsellorId);
		
		if(isSaved) {
			model.addAttribute("smsg", "Enquiry Added");
		} else {
			model.addAttribute("emsg", "Failed To Add Enquiry");
		}
		
		Enquiry enqObj = new Enquiry();
		model.addAttribute("enq", enqObj);
		
		return "enquiryForm";
	}

}
