package jsp.springmvc;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;

@Controller       // Inside it already have @Copmonent so this make Cotnroller class as QFBN
public class MyController {
	@GetMapping("/home")
	public String homePage()
	{
		return "home.jsp";
	}
	
	@GetMapping("/student")
	public String setStudentDetails(Model model)
	{
		model.addAttribute("sid",15);
		model.addAttribute("sname","Prajwal");
		return "student.jsp";
	}
	
	@GetMapping("/employee")
	public String setEmployeeDetails(ModelMap map)
	{
		map.put("role","Developer");
		map.put("salary", 1000000);
		return "emp.jsp";
	}
	
	@GetMapping("/product")
	public ModelAndView setProductDetails(ModelAndView view)
	{
		view.addObject("pid",101);
		view.addObject("pname","Laptop");
		view.setViewName("product.jsp");
		return view;
	}
	
	@GetMapping("/form")
	public String setDetails()
	{
		return "form.jsp";
	}
	
	@PostMapping("/save")
	public ModelAndView saveStudent(HttpServletRequest req, ModelAndView view)
	{
		String sname = req.getParameter("name");
		String sage = req.getParameter("age");
		String semail = req.getParameter("email");
		String sgender = req.getParameter("gender");
		
		view.addObject("name",sname);
		view.addObject("age",sage);
		view.addObject("email", semail);
		view.addObject("gender",sgender);
		view.setViewName("display.jsp");
		return view;
	}
	
	@GetMapping("/form2")
	public String setStDetails()
	{
		return "form2.jsp";
	}
	
	@PostMapping("/save2")
	public ModelAndView setStudent(@ModelAttribute Student s, ModelAndView view)
	{
		view.addObject("student",s);
		view.setViewName("display2.jsp");
		return view;
		}
	
	@GetMapping("/loginform")
	public String setEmpDetails()
	{
		return "loginForm.jsp";
	}
	
	
	// Employee Details
	@PostMapping("/login")
	public ModelAndView setEmloyeeData(@ModelAttribute Employee e, ModelAndView view)
	{
		view.addObject("emp",e);
		if(e.getId()==e.getEid() && e.getPass() == e.getEpassword()) {
		view.setViewName("EmpLeaveApp.jsp");
		}else {
			view.addObject("error","Invalid Id or Password");
			view.setViewName("loginForm.jsp");
		}
		return view;
		}
	
	
	
	@PostMapping("/LeaveForm")
	public ModelAndView leaveApplication(@ModelAttribute LeaveForm f ,@ModelAttribute Employee e, ModelAndView view)
	{
		view.addObject("emp",e);
		view.addObject("lf",f);
		view.setViewName("LeaveConfig.jsp");
		return view;
		}
	
//	@PostMapping("/reject")
//	public String  rejectform()
//	{
//		return "loginForm.jsp";
//	}
	
}
