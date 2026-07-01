package ru.javarush.agarkov.cryptoanalizer.controllers;

import ru.javarush.agarkov.cryptoanalizer.entity.Result;
import ru.javarush.agarkov.cryptoanalizer.commands.Action;

public class MainController {
    public Result doAction(String actionName, String[] parameters) {
        // action == encode
        // parameters = [text.txt,encode.txt, 12]
        Action action = Actions.find(actionName);
        Result result = action.execute(parameters);

return result;
    }
}
