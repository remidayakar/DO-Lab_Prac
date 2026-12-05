package com.example.demo.Controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.Verifier;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController 
public class IdController {
    @GetMapping("/verify")
    public String verify(@RequestParam int id, Model model) {
       Verifier v = new Verifier();
        v.setId(id);
        model.addAttribute("id",id);
        
        if (id==6050){
            return "Valid ID";
        }
        else{
            return "Not a valid ID";
        }
        

    }
    
    

}
