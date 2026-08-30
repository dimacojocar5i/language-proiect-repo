package languageproiect.language_proiect_repo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloRestController {

    @GetMapping("/en")
    public String showEnglishMessage() {
    return "Hello!";
    }

    @GetMapping("/ro")
    public String showRomanianMessage() {
        return "Salut!";
    }

    @GetMapping("/ru")
    public String showRussianMessage() {
        return "Привет!";
    }


}
