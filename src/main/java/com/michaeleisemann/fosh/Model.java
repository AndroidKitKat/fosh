package com.michaeleisemann.fosh;

import java.util.Optional;

public enum Model {
    FABLE ("claude-fable-5-2"),
    OPUS ("claude-opus-5-5"),
    SONNET ("claude-sonnet-5-5"),
    HAIKU ("claude-haiku-5-5");

    private final String slug;

    Model(String modelSlug) {
        slug = modelSlug;
    }

    public static Optional<Model> fromInput(String userModel) {
        for (Model m : Model.values()) {
            if (userModel.equalsIgnoreCase(m.name())) {
                return Optional.of(m);
            }
        }
        return Optional.empty();
    }



    public String getSlug() {
        return slug;
    }
}
