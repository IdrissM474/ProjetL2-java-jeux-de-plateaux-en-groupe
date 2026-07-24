package Modele;

import java.util.ArrayList;

public abstract class Observable {

    private ArrayList< Observer > observers;

    public Observable(){
        this.observers = new ArrayList<>();
    }

    public void addObserver( Observer O ){
        this.observers.add( O );
    }

    public void notifyObservers(){
        for( Observer O : this.observers ){
            O.update();
        }
    }

}
