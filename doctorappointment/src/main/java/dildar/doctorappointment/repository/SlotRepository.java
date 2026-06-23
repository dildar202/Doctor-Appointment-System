package dildar.doctorappointment.repository;

import dildar.doctorappointment.model.Slot;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SlotRepository extends JpaRepository<Slot, Long> {
    Optional<Slot> findByTime(String time);
}