package com.trialProject.MetroPassengers.MetroRepository;

import com.trialProject.MetroPassengers.MetroEntity.PassengerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MetroRepos extends JpaRepository<PassengerEntity,Long> {

}
