package com.trialProject.MetroPassengers.MetroController;

import com.trialProject.MetroPassengers.MetroEntity.PassengerEntity;
import com.trialProject.MetroPassengers.MetroRepository.MetroRepos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.trialProject.MetroPassengers.Services.PassengerServices;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("/api/passengers")
public class PassengerController {
    @Autowired
    public MetroRepos repos;
    @Autowired
    public PassengerServices services;

    @GetMapping
    public List<PassengerEntity> getPassengers(){
//        return Arrays.asList(new PassengerEntity(1l,"kishore","2213","abc@gmail.com"));
        return repos.findAll();
    }

    @PostMapping
    public PassengerEntity createPassengers(@RequestBody PassengerEntity data){
        System.out.println("it is working ");
        return repos.save(data);
    }

    @PutMapping("/{id}")
    public PassengerEntity update(@PathVariable Long id,@RequestBody PassengerEntity data){
        return services.updatePassenger(id, data);
    }
    @GetMapping("/{id}")
    public PassengerEntity getPassengerById(@PathVariable Long id ){
        return repos.findById(id).orElseThrow(()->new RuntimeException("Passenger Data Not Found"));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
         services.deletePassenger(id);
    }


}
