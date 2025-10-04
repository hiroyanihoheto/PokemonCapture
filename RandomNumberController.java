package com.example.demo;

import java.util.List;
import java.util.Optional;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class RandomNumberController {

    @Autowired
    private PokemonResultRepository repository;

    @GetMapping("/startDice")
    public String showStartDice() {
        return "startDice";
    }

    @GetMapping("/dice")
    public String getRandomNumber(@RequestParam("characterName") String characterName, Model model) {
        if (characterName == null || characterName.trim().isEmpty()) {
            model.addAttribute("error", "ポケモン名を入力してください。");
            return "startDice";
        }

        String trimmedName = characterName.trim();
        Optional<PokemonResult> optional = repository.findById(trimmedName);

        if (optional.isPresent()) {
            PokemonResult stored = optional.get();
            model.addAttribute("alreadyDrawn", true);
            model.addAttribute("displayName", "【" + stored.getName() + "】");
            model.addAttribute("storedValue", "【" + stored.getResult() + "】");
            model.addAttribute("storedValueNumber", stored.getResult()); // 色分岐用
        } else {
            int randomNumber = new Random().nextInt(100); // 0〜99
            repository.save(new PokemonResult(trimmedName, randomNumber));
            model.addAttribute("alreadyDrawn", false);
            model.addAttribute("displayName", trimmedName);
            model.addAttribute("randomNumber", randomNumber);
        }

        return "diceResult";
    }

    @GetMapping("/delete")
    public String deletePokemon(@RequestParam("characterName") String characterName, Model model) {
        if (characterName != null && !characterName.trim().isEmpty()) {
            String trimmedName = characterName.trim();
            if (repository.existsById(trimmedName)) {
                repository.deleteById(trimmedName);
                model.addAttribute("deleted", trimmedName);
            }
        }
        return "redirect:/list";
    }

    @GetMapping("/list")
    public String showList(Model model) {
        List<PokemonResult> list = repository.findAll();
        model.addAttribute("results", list);
        return "list"; // list.html に一覧表示
    }
}
