package com.gridduel.exception;

public class GameNotFoundExcaption extends RuntimeException{
    public GameNotFoundExcaption(String code){
        super("No game found with code " + code);;
    }
}
