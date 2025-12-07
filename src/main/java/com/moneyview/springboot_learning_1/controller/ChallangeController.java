package com.moneyview.springboot_learning_1.controller;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.moneyview.springboot_learning_1.DTO.Challange;
import com.moneyview.springboot_learning_1.services.ChallangeService;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.naming.spi.ResolveResult;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;



@RestController
public class ChallangeController {

    Long id = 1L;
    ChallangeService challangeService;
    public  ChallangeController(ChallangeService challangeService) {
        this.challangeService = challangeService;
    }
    @GetMapping("/challanges")
    public List<Challange> getAllChallanges(){
        return challangeService.getChallanges();
    }

    @PostMapping("/challanges/add-challange")
    public String addChallange(@RequestBody Challange challange) {
        challange.setId(id++);
        boolean isChallangeAdded = challangeService.addChallange(challange);
        if(isChallangeAdded) return "Challange Added Successfully";
        return "Challange Not Added";
    }

    @GetMapping("/challanges/{month}")
    public ResponseEntity<Challange> getChallangeByMonth(@PathVariable String month) {
        Challange challange = challangeService.getChallangeByMonth(month);
        if(challange == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(challange, HttpStatus.OK);
    }

    @PutMapping("/challanges/update/{id}")
    public ResponseEntity<String> updateChallange(@PathVariable Long id, @RequestBody Challange challange) {
        boolean isUpdatedChallange = challangeService.updateChallange(id, challange);
        if(isUpdatedChallange) return new ResponseEntity<>("Challange Updated Successfully", HttpStatus.OK);
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/challanges/{id}")
    public ResponseEntity<String> deleteChallange(@PathVariable Long id) {
        boolean isDeletedChallange = challangeService.deleteChallange(id);
        if(isDeletedChallange) return new ResponseEntity<>("Challange Deleted Successfully", HttpStatus.OK);
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
