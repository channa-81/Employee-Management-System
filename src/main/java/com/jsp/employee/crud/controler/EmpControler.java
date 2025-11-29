package com.jsp.employee.crud.controler;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.jsp.employee.crud.entity.Employee;
import com.jsp.employee.crud.repositary.EmployeeRepository;




@Controller
public class EmpControler {
	
	@Autowired
	EmployeeRepository employeeRepository;
	
	@GetMapping("/")
	public String loadMain() {
		return "main.html";
	}
	
	@GetMapping("/add")
	public String add() {
		return "add.html";
	}
	
	@PostMapping("/add")
	public String add(@ModelAttribute Employee employee, RedirectAttributes attributes) {
		employeeRepository.save(employee);
		attributes.addFlashAttribute("msg", "Data Saved Success");
		return "redirect:/";
	}
	
	@GetMapping("/view")
	public String viewEmployees(ModelMap map, RedirectAttributes attributes) {
		List<Employee> employee = employeeRepository.findAll();
		if(employee.isEmpty()) {
			attributes.addFlashAttribute("msg", "No Records Found!...");
			return "redirect:/";
		}
		map.put("employee", employee);
		return "view.html";
	}
	
	@GetMapping("/delete")
	public String delete(@RequestParam("id") int id, RedirectAttributes attributes) {
		employeeRepository.deleteById(id);
		attributes.addFlashAttribute("msg", "Record deleted Success");
		return "redirect:/view";
	}
	
	@GetMapping("/edit")
	public String edit(@RequestParam("id") int id, ModelMap map) {
		Employee employee = employeeRepository.findById(id).get();
		map.put("employee", employee);
		return "edit.html";
	}
	
//	@GetMapping("/edit")
//	public String edit(@RequestParam("id") int id, ModelMap map) {
//		Optional<Employee> employee = employeeRepository.findById(id);
//		map.put("employee", employee);
//		return "edit.html";
//	}
//	
	@PostMapping("/update")
		public String update(@ModelAttribute Employee employee, RedirectAttributes attribute) {
			employeeRepository.saveAndFlush(employee);
			attribute.addFlashAttribute("msg", "Record Updated succes");
			return "redirect:/view";
		
	}
	
	
}
