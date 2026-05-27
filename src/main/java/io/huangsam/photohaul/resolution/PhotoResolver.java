package io.huangsam.photohaul.resolution;

import io.huangsam.photohaul.model.Photo;
import org.jspecify.annotations.NonNull;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public record PhotoResolver(List<Function<Photo, String>> photoFunctions) {

    /**
     * Get default photo resolver with year-based resolution.
     *
     * @return default photo resolver
     */
    @NonNull
    public static PhotoResolver getDefault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Resolve photo to a list of path components.
     *
     * @param photo photo to resolve
     * @return list of path components
     */
    @NonNull
    public List<String> resolveList(@NonNull Photo photo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Resolve photo to a string path with delimiter.
     *
     * @param photo photo to resolve
     * @param delimiter delimiter for joining components
     * @return resolved path string
     */
    @NonNull
    public String resolveString(@NonNull Photo photo, @NonNull String delimiter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Resolve photo to a string path with default delimiter "/".
     *
     * @param photo photo to resolve
     * @return resolved path string
     */
    @NonNull
    public String resolveString(@NonNull Photo photo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get number of resolution functions.
     *
     * @return number of functions
     */
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
