package io.casehub.examples.manor.model;

public enum ProfileMode {
    BASELINE,
    JUNGIAN,
    BELBIN,
    COMPOSITE,
    GENERIC,
    EMERGENT;

    public io.casehub.neocortex.cognition.character.CharacterSource characterSource() {
        return this == EMERGENT
               ? io.casehub.neocortex.cognition.character.CharacterSource.EMERGENT
               : io.casehub.neocortex.cognition.character.CharacterSource.BRIEFED;
    }

    public boolean renamesCharacters() {
        return this == GENERIC || this == EMERGENT;
    }
}
