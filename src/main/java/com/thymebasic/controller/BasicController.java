package com.thymebasic.controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.thymebasic.model.car;


@Controller
public class BasicController 
{
	
  @GetMapping("/welcome")	
  public String welcomePage(Model model)
  {
	  String msg="welcome malik";
	  model.addAttribute("message",msg);
	  return "welcome";
  }
	
  @GetMapping("/gaadi")
  public String carPage(Model model) {
	  car c1=new car(1,"Defender","Land Rover","White",40000000);
	  car c2=new car(2,"Nano","Tata","yellow",1000000);
	  car c3=new car(3,"Omni","Maruti suzuki","red",5000000);
	  car c4=new car(4,"Punch","Tata","white",100000);
	  
	  
	  
	  List<car> listcar=Arrays.asList(c1,c2,c3,c4);
	  model.addAttribute("allCars",listcar);
	  return "Showroom";
  }
}
