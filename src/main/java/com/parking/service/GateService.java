package com.parking.service;

import javafx.animation.PauseTransition;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.ReadOnlyBooleanWrapper;
import javafx.util.Duration;

public class GateService {

    private final ReadOnlyBooleanWrapper open = new ReadOnlyBooleanWrapper(false);
    private final PauseTransition autoClose = new PauseTransition(Duration.seconds(3));

    public GateService() {
        autoClose.setOnFinished(event -> closeGate());
    }

    public ReadOnlyBooleanProperty openProperty() {
        return open.getReadOnlyProperty();
    }

    public void openGate() {
        open.set(true);
        autoClose.playFromStart();
    }

    public void closeGate() {
        autoClose.stop();
        open.set(false);
    }
}
