package com.michaeleisemann.fosh;

public enum Model {
    FABLE ("claude-fable-5-2"),
    OPUS ("claude-opus-5-5"),
    SONNET ("claude-sonnet-5-5"),
    HAIKU ("claude-haiku-5-5");

    private final String slug;

    Model(String modelSlug) {
        slug = modelSlug;
    }

    public String getSlug() {
        return slug;
    }
}
