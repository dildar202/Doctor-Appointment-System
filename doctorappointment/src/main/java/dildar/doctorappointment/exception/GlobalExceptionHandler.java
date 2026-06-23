package dildar.doctorappointment.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(SlotAlreadyBookedException.class)
    public String handleAlreadyBooked(SlotAlreadyBookedException ex, Model model) {

        model.addAttribute("error", ex.getMessage());
        return "redirect:/?error=" + ex.getMessage();
    }

    @ExceptionHandler(SlotNotFoundException.class)
    public String handleNotFound(SlotNotFoundException ex, Model model) {

        model.addAttribute("error", ex.getMessage());
        return "redirect:/?error=" + ex.getMessage();
    }

    @ExceptionHandler(Exception.class)
    public String handleGeneral(Exception ex) {
        return "redirect:/?error=Something went wrong";
    }
}