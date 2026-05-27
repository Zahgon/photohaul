package io.huangsam.photohaul.migration.state;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * StateFileStorage implementation for local filesystem.
 *
 * <p>Stores the state file at the specified root path on the local filesystem.
 */
public class PathStateStorage implements StateFileStorage {

    @NonNull
    private final Path rootPath;

    /**
     * Creates a PathStateStorage for the given root path.
     *
     * @param rootPath the root directory where state files will be stored
     */
    public PathStateStorage(@NonNull Path rootPath) {
        this.rootPath = rootPath;
    }

    @Override
    @Nullable
    public String readStateFile(@NonNull String fileName) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeStateFile(@NonNull String fileName, @NonNull String content) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
