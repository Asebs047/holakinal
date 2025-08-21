package org.algorix.holakinal;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HolaController {
    @GetMapping("/")
    public String holaKinal(){
        return "Hola kinal, estoy en SB";
    }
}
