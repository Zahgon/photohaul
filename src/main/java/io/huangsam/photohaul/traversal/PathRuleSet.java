package io.huangsam.photohaul.traversal;

import org.jspecify.annotations.NonNull;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.function.Predicate;

public record PathRuleSet(List<Predicate<Path>> rules) {

    @NonNull
    public static PathRuleSet getDefault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean matches(Path path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
