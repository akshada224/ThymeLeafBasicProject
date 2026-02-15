package com.thymebasic.controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.thymebasic.model.car;
import com.thymebasic.model.song;

@Controller
public class songscontroller {

	 @GetMapping("/Welcome")	
	  public String welcomePage(Model model)
	  {
		  String msg="welcome malik";
		  model.addAttribute("message",msg);
		  return "Welcome";
	  }
		
	  @GetMapping("/songs")
	  public String songPage(Model model) {
		  song s1=new song(1,"Tume he ho","Arjit sinhg","Aasgiqui 2");
		  song s2=new song(2,"kesariya","Arjit singh","Bramhastra");
		  song s3=new song(3,"Chaleya","Anirudh Ravichandra","Jawan");
		 
		  
		  
		  
		  List<song> listsong=Arrays.asList(s1,s2,s3);
		  model.addAttribute("allSongs",listsong);
		  return "Song";
	  }
	}

	

