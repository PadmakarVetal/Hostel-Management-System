package com.example.demo.dto;



import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.demo.model.Room;
import com.example.demo.repository.RoomRepository;

@Configuration
public class RoomDataLoader {

@Bean
CommandLineRunner loadRooms(RoomRepository repo){

return args -> {

if(repo.count()>0) return;   // only first time

// Ground Floor (1–25)
for(int i=1;i<=25;i++){
 repo.save(new Room(i,0));
}

// First Floor (101–125)
for(int i=101;i<=125;i++){
 repo.save(new Room(i,1));
}

// Second Floor (201–225)
for(int i=201;i<=225;i++){
 repo.save(new Room(i,2));
}

System.out.println("✅ Rooms created successfully");

};

}
}
