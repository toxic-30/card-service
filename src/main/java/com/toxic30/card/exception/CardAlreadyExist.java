package com.toxic30.card.exception;

public class CardAlreadyExist extends RuntimeException{
    public CardAlreadyExist(String message){
        super(message);
    }
}
