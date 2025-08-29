package com.planner.api.repository;

import com.planner.api.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional; // <-- सुनिश्चित करें कि यह IMPORT मौजूद है

public interface UserRepository extends JpaRepository<User, Long> {

    // यह मेथड Optional<User> लौटाना चाहिए
    Optional<User> findByEmail(String email);

}