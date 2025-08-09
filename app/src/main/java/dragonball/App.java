package dragonball;

import dragonball.Model.Character;
import dragonball.Model.Match;
import dragonball.Service.ApiManager;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.apache.commons.collections4.Bag;
import org.apache.commons.collections4.bag.HashBag;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class App {
    private static final Logger logger = LogManager.getLogger(App.class.getName());

    private static Match[] createMatches(Character[] characters) {
        Queue<Character> fightersQueue = new LinkedList<Character>();
        for (Character character : characters) {
            fightersQueue.add(character);
        }

        int numberOfMatches = fightersQueue.size() / 2;
        Match[] matchesArray = new Match[numberOfMatches];
        
        Character fighter;
        Match match;
        for (int i = 0; i < numberOfMatches; i++) {
            fighter = fightersQueue.poll();
            match = new Match(fighter);
            matchesArray[i] = match;
        }

        for (int i = 0; i < numberOfMatches; i++) {
            fighter = fightersQueue.poll();
            match = matchesArray[i];
            match.setFighter2(fighter);
        }

        if (!fightersQueue.isEmpty()) {
            logger.warn("The following characters have not been assigned to a match: " + fightersQueue.toString());
        } else {
            logger.info("All characters have been assigned to a match.");
        }

        return matchesArray;
    };

    private static Stack<Character> getPowerfulFighters(Character[] characters, int minKi) {
        Stack<Character> powerfulFighters = new Stack<>();
        for (Character character : characters) {
            int intKi = Integer.parseInt(character.ki.replace(".", ""));
            if (intKi >= minKi) {
                logger.info("Character " + character.name + " has a ki of " + character.ki + " and is powerful enough.");
                powerfulFighters.push(character);
            }
            else {
                logger.info("Character " + character.name + " has a ki of " + character.ki + " and is not powerful enough.");
            }
        }

        return powerfulFighters;
    }

    private static Bag<String> census(Character[] characters) {
        Bag<String> razialCensus = new HashBag<>();
        for (Character character : characters) {
            razialCensus.add(character.race);
        }

        return razialCensus;
    };

    public static void main(String[] args) throws Exception {
        String apiUrl = "https://dragonball-api.com/api/characters";
        ApiManager apiManager = new ApiManager(apiUrl);
        Gson gson = new Gson();

        JsonObject jsonResponse = apiManager.sendHttpRequest();
        if (jsonResponse == null) {
            logger.error("Error al obtener la respuesta de la API");
            return;
        }

        Character[] charactersArray = gson.fromJson(
            jsonResponse.getAsJsonArray("items"), Character[].class
        );

        for (Character character : charactersArray) {
            logger.info(character.toString());
        }

        Match[] matches = createMatches(charactersArray);
        for (Match match : matches) {
            logger.info(match.toString());
            System.out.println(match.toString());
        }

        Stack<Character> powerfulFighters = getPowerfulFighters(charactersArray, 1000000);
        
        Character character;
        System.out.println("The most powerful fighters are:");
        while (!powerfulFighters.isEmpty()) {
            character = powerfulFighters.pop();
            logger.info(character.toString());
            System.out.println(character.name + " - ki: " + character.ki);
        }

        Bag<String> razialCensus = census(charactersArray);
        logger.info("Razial Census: " + razialCensus.toString());
        System.out.println("Razial Census: " + razialCensus.toString());
        System.out.println("Number of razials: " + (razialCensus.uniqueSet().size()));
    }
}