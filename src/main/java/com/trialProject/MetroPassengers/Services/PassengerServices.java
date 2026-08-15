package com.trialProject.MetroPassengers.Services;

import com.trialProject.MetroPassengers.MetroEntity.PassengerEntity;
import com.trialProject.MetroPassengers.MetroRepository.MetroRepos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PassengerServices {
    @Autowired
    public MetroRepos repos;
    public PassengerEntity updatePassenger(Long id,PassengerEntity data){
        PassengerEntity existing = repos.findById(id).orElseThrow(()-> new RuntimeException("Passsenger Not Found"));

        existing.setPassengerName(data.getPassengerName());
        existing.setBookingEmail(data.getBookingEmail());
        existing.setTravelTicketNo((data.getTravelTicketNo()));

        return repos.save(existing);

    }

    public String deletePassenger(Long id){
         repos.deleteById(id);
         return "Deleted  SuccessFully";
    }
}
