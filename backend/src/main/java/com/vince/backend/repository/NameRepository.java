package com.vince.backend.repository;

import com.vince.backend.model.NameEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Takes data access requests from the service and handles the actual background SQL commands to retrieve or save database records
public interface NameRepository extends JpaRepository<NameEntry, Long> { // Parameter is the name of the Entity and the exact data type of its primary key

}
