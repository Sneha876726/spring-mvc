package com.mvc;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import com.mvc.model.Account;

@Controller
public class HomeController 
{
	//@RequestMapping(value="/",method=RequestMethod.GET)
	@GetMapping("/") //
	public String myHomePage() //Controller Method
	{
		return "index"; //Logical View
	}
	
	
	//to map newacct url
	@GetMapping("newacct")
	public String getNewAcctPage()
	{
		return "register";
	}
	
	//Map request to capture values from the form
	//@RequestMapping(Value="submitform",method=RequestMethod.POST)
	@PostMapping("submitform")
	public String getNewAccountDetails(Account account,Model m)
	{
		//Get the values from the client
		/*String acctId = req.getParameter("acctId");
		String acctName = req.getParameter("acctName");
		//Object acctId;
		//Inject the captured data into the spring model object
		m.addAttribute("acctId",acctId);
		m.addAttribute("acctName",acctName);*/
		m.addAttribute("account",account);
		return "showdata";
		
	}
}