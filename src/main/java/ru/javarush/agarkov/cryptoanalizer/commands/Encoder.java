package ru.javarush.agarkov.cryptoanalizer.commands;

import ru.javarush.agarkov.cryptoanalizer.entity.Result;
import ru.javarush.agarkov.cryptoanalizer.entity.ResultCode;

public class Encoder implements  Action {
    @Override
    public Result execute(String[] parameters) {
        //TODO something do
        return new Result ("encode all right", ResultCode.OK);
    }
}
