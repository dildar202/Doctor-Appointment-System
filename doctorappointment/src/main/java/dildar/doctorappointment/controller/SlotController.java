package dildar.doctorappointment.controller;

import dildar.doctorappointment.model.Slot;
import dildar.doctorappointment.service.SlotService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/slots")
public class SlotController {

    private final SlotService slotService;

    public SlotController(SlotService slotService) {
        this.slotService = slotService;
    }

    @GetMapping
    public List<Slot> getAllSlots() {
        return slotService.getAllSlots();
    }

    @PostMapping("/{time}/book")
    public Slot bookSlot(@PathVariable String time,
                         @RequestParam String user) {
        return slotService.bookSlot(time, user);
    }

    @PostMapping("/{time}/cancel")
    public Slot cancelSlot(@PathVariable String time,
                           @RequestParam String user) {
        return slotService.cancelBooking(time, user);
    }
}