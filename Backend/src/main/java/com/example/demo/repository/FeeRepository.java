


package com.example.demo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Fee;

@Repository
public interface FeeRepository extends JpaRepository<Fee, Long> {

    List<Fee> findByPrnNumber(String prnNumber);

    Optional<Fee> findByReceiptNumber(String receiptNumber);
    @Query("SELECT SUM(f.dueAmount) FROM Fee f")
	Double sumDueAmount();
}
