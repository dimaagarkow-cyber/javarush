package ru.javarush.agarkov.cryptoanalizer.controllers;
import ru.javarush.agarkov.cryptoanalizer.commands.Action;
import ru.javarush.agarkov.cryptoanalizer.controllers.Actions;
import ru.javarush.agarkov.cryptoanalizer.commands.Decoder;
import ru.javarush.agarkov.cryptoanalizer.commands.Encoder;
import ru.javarush.agarkov.cryptoanalizer.exceptions.AppException;

import java.awt.*;

public enum Actions {
    ENCODE(new Encoder()),
    DECODE(new Decoder());

    private final Action action;

    Actions(Action action) {
        this.action = action;
    }

    public static Action find(String actionName) {
        try {
            Actions value = Actions.valueOf(actionName.toUpperCase());
            Action action = value.action;
            return value.action;
        } catch (IllegalArgumentException e) {
            throw new AppException();
        }
    }
}
