package ru.javarush.agarkov.cryptoanalizer.commands;

import ru.javarush.agarkov.cryptoanalizer.entity.Result;

public interface Action {
    Result execute(String[] parameters);
}
