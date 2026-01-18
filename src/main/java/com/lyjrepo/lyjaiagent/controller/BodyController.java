package com.lyjrepo.lyjaiagent.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/health")
public class BodyController {

   @GetMapping
   public String healthCheck(){
       return "ok";
   }
}
