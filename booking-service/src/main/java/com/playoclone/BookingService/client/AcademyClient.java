package com.playoclone.BookingService.client;

import com.playoclone.BookingService.dto.CourtDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "ACADEMY-SERVICE")
public interface AcademyClient {

    //Fetch Courts by Academy ID
    @GetMapping("/api/academy/id/{academyId}/courts")
    List<CourtDTO> getCourtsByAcademyId(@PathVariable("academyId") Long academyId);

    //Fetch Courts by Academy Name
    @GetMapping("/api/academy/name/{academy}/courts")
    List<CourtDTO> getCourtsByAcademyName(@PathVariable("academy") String academy);
}
