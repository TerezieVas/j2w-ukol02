package cz.czechitas.java2webapps.ukol2;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

@Controller
public class MainController {
    private final Random random = new Random();

    @GetMapping(value = "/citatDne")
    public ModelAndView citat() {
        ModelAndView modelAndView = new ModelAndView("citatDne");
        modelAndView.addObject("citat", zvolNahodnyCitat()); //- citat - tím se budu odkazovat v ftlh souboru ${citat}
        modelAndView.addObject("obrazekPozadi", zvolNahodnyObrazek()); //do citatDne.ftlh přijde ${obrazekPozadi}
        return modelAndView;
    }

    private static List<String> readAllLines(String resource) {
        //Soubory z resources se získávají pomocí classloaderu. Nejprve musíme získat aktuální classloader.
        ClassLoader classLoader = Thread.currentThread().getContextClassLoader();

        //Pomocí metody getResourceAsStream() získáme z classloaderu InpuStream, který čte z příslušného souboru.
        //Následně InputStream převedeme na BufferedRead, který čte text v kódování UTF-8
        try (
                InputStream inputStream = classLoader.getResourceAsStream(resource);
                InputStreamReader inputStreamReader = new InputStreamReader(inputStream, StandardCharsets.UTF_8);
                BufferedReader reader = new BufferedReader(inputStreamReader)
        ) {
            return reader
                    .lines()                        // Metoda lines() vrací stream řádků ze souboru.
                    .collect(Collectors.toList());  // Pomocí kolektoru převedeme Stream<String> na List<String>.
        } catch (IOException e) {
            throw new RuntimeException("Nepodařilo se načíst soubor " + resource, e);
        }
    }
// příklad volání: readAllLines("citaty.txt")

    private int nahodnyIndex() {
        return random.nextInt(7);
    }//náhodný index citátů

    private String zvolNahodnyCitat() {
        return "" + (readAllLines("citaty.txt").get(nahodnyIndex()));
    }

    List<String> seznamObrazku = List.of("images/obrazek1.jpg", "images/obrazek2.jpg", "images/obrazek3.jpg", "images/obrazek4.jpg", "images/obrazek5.jpg", "images/obrazek6.jpg", "images/obrazek7.jpg", "images/obrazek8.jpg", "images/obrazek9.jpg");

    private int nahodnyIndexObrazku() {
        return random.nextInt(8);
    }

    private String zvolNahodnyObrazek() {
        return "" + (seznamObrazku.get(nahodnyIndexObrazku()));
    }
}
