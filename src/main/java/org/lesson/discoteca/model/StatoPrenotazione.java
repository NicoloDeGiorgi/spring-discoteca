package org.lesson.discoteca.model;

public enum StatoPrenotazione {

	IN_ATTESA("In corso"),
	CONFERMATA("Confermata"),
	COMPLETATA("Completata"),
	ANNULLATA("Annullata");

    private final String label;

    StatoPrenotazione (String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}


