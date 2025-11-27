package com.playoclone.BookingService.repository;

import com.playoclone.BookingService.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import javax.persistence.LockModeType;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByAcademyIdAndStartTimeBetween(Long academyId, LocalDateTime start, LocalDateTime end);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT CASE WHEN COUNT(b) > 0 THEN true ELSE false END " +
            "FROM Booking b " +
            "WHERE b.courtId = :courtId " +
            "AND (b.startTime < :endTime AND b.endTime > :startTime)")
    boolean existsByCourtIdAndTimeOverlap(Long courtId, LocalDateTime startTime, LocalDateTime endTime);

}
