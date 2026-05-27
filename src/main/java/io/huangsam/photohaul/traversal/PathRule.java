package io.huangsam.photohaul.traversal;

import org.jspecify.annotations.NonNull;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.function.Predicate;

public class PathRule {

    private static final List<String> ALLOW_LIST = List.of("jpg", "jpeg", "png", "gif", "cr2", "nef", "arw");

    @NonNull
    public static Predicate<Path> validExtensions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Predicate<Path> isImageContent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Predicate<Path> minimumBytes(long minThreshold) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Predicate<Path> isPublic() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
