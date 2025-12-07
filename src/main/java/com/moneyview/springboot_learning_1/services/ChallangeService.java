package com.moneyview.springboot_learning_1.services;


import com.moneyview.springboot_learning_1.DTO.Challange;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;

@Service
public class ChallangeService {
    List<Challange> challanges = new ArrayList<Challange>();
    public ChallangeService() {
    }
    public List<Challange> getChallanges() {
        return challanges;
    }
    public boolean addChallange(Challange challange) {
        if(challange == null) return false;
        challanges.add(challange);
        return true;
    }

    public Challange getChallangeByMonth(String month) {
        for(Challange c: challanges) {
            if(c.getMonth().equals(month)) return c;
        }
        return null;
    }

    public boolean updateChallange(Long id, Challange modifiedChallange) {
        for(Challange c: challanges) {
            if(c.getId().equals(id)){
                c.setMonth(modifiedChallange.getMonth());
                c.setDescription(modifiedChallange.getDescription());
                return true;
            }
        }
        return false;
    }


    public boolean deleteChallange(Long id) {
        return challanges.removeIf(challange -> challange.getId().equals(id));
    }
}
