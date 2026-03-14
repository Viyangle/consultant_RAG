package com.viyangle.consultant;

import com.viyangle.consultant.pojo.Reservation;
import com.viyangle.consultant.service.ReservationService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;

@SpringBootTest
public class ReservationServiceTest {
    @Autowired
    private ReservationService reservationService;
    @Test
    void testInsert() {
        Reservation reservation = new Reservation(null, "张三", "男", "13800000000", LocalDateTime.now(), "北京", 600);
        reservationService.insert(reservation);
    }
    @Test
    void testFindByPhone() {
        String phone = "13800000000";
        Reservation reservation = reservationService.findByPhone(phone);
        System.out.println(reservation);
    }
}
