package com.bhn.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.bhn.service.IDoctorMgmtService;
import com.bhn.vo.DoctorVo;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/hospital")
public class HospitalOperationController {
	
	@Autowired
	private IDoctorMgmtService doctorService;
	
	@GetMapping("/")
	public String showHomePage() {
		System.out.println("HospitalOperationController.showHomePage()");
//		return LVN
		return "home";
	}
	
	
	@GetMapping("/report")  //G-GET
	public String showReport(Map<String, Object> map) {
		System.out.println("HospitalOperationController.showReport()");
//			use service
		List<DoctorVo> listVo=doctorService.showAllDoctors();
//		keep result in model attribute
		map.put("listVo", listVo);
		return "show";	
	}
	
	
	@GetMapping("/add") //for form lunching
	public String showAddDoctorFromPage(@ModelAttribute("dvo") DoctorVo vo)  {
		System.out.println("HospitalOperationController.showAddDoctorFromPage()");
		return "register";
	}
	
	
	/*@PostMapping("/add")//P-POST
	public  String registerDoctor(Map<String, Object> map, @ModelAttribute("dvo") DoctorVo vo) {
		System.out.println("HospitalOperationController.registerDoctor()");
	//		use service
		String msg=doctorService.registerDoctor(vo);
	//		keep result in model attribute
		map.put("resultMsg", msg);
	//		return LVN
		return "redirect:report";  // R-redirect
	}*/
	
	/*	
		@PostMapping("/add")//P-POST
		public  String registerDoctor(RedirectAttributes attrs, @ModelAttribute("dvo") DoctorVo vo) {
			System.out.println("HospitalOperationController.registerDoctor()");
	//		use service
			String msg=doctorService.registerDoctor(vo);
	//		keep result in model attribute
			attrs.addFlashAttribute("resultMsg", msg);
	//		return LVN
			return "redirect:report";  // R-redirect
		}*/
	@PostMapping("/add")//P-POST
	public  String registerDoctor(HttpSession session, @ModelAttribute("dvo") DoctorVo vo) {
		System.out.println("HospitalOperationController.registerDoctor()");
//		use service
		String msg=doctorService.registerDoctor(vo);
//		keep result in model attribute
		session.setAttribute("resultMsg", msg);
//		return LVN
		return "redirect:report";  // R-redirect
	}
	
	@GetMapping("/edit") //for form lunching
	public String showEditDoctorFormPage(@ModelAttribute("dvo") DoctorVo vo,@RequestParam Integer id)  {
//		use service
		 DoctorVo vo1=doctorService.showDoctorById(id);
//		 copy data from vo1 to vo
		 BeanUtils.copyProperties(vo1, vo);
		return "edit";
	}
	
	@PostMapping("/edit")//P-POST
	public String updateDoctorDetails(@ModelAttribute("dvo") DoctorVo vo,RedirectAttributes attrs) {
		
//		use service
		String msg=doctorService.upadateDoctor(vo);
//		add result to model attribute
		attrs.addFlashAttribute("resultMsg", msg);
//		return LVN
		return "redirect:report";	
	}
	
	@GetMapping("/delete") //for form lunching
	public String deleteDoctorById(@RequestParam Integer id,RedirectAttributes attrs)  {
//		use service
		String msg=doctorService.deleteDoctorById(id);
//		keep result in shared memory
		attrs.addFlashAttribute("resultMsg", msg);
//		return LVN
		return "redirect:report";
		}
	
}
