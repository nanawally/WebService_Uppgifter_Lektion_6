package com.nanawally.WebService_Uppgifter_Lektion_6.repository;

import com.nanawally.WebService_Uppgifter_Lektion_6.model.CustomUser;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CustomUserRepository extends JpaRepository<CustomUser, Long> {

    List<CustomUser> findByUsername(String username);
}
