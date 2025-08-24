package com.Kishore.booking.Repository;

import com.Kishore.booking.Entity.Calender_2025;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RepositoryInterface  extends JpaRepository<Calender_2025,String> {

}
