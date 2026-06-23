package dildar.doctorappointment.service;

import dildar.doctorappointment.model.Slot;
import dildar.doctorappointment.repository.SlotRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SlotService {

    private final SlotRepository repo;

    public SlotService(SlotRepository repo) {
        this.repo = repo;
    }

    public List<Slot> getAllSlots() {
        return repo.findAll();
    }

    public Slot bookSlot(String time, String user) {
        Slot slot = repo.findByTime(time)
                .orElseThrow(() -> new RuntimeException("Slot not found"));

        if (slot.isBooked()) {
            throw new RuntimeException("Slot already booked");
        }

        slot.setBooked(true);
        slot.setBookedBy(user);

        return repo.save(slot);
    }

    public Slot cancelBooking(String time, String user) {
        Slot slot = repo.findByTime(time)
                .orElseThrow(() -> new RuntimeException("Slot not found"));

        slot.setBooked(false);
        slot.setBookedBy(null);

        return repo.save(slot);
    }
}