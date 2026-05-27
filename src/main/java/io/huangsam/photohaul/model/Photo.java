package io.huangsam.photohaul.model;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileTime;
import java.time.LocalDateTime;
import java.util.function.Supplier;

/**
 * Represents a photo with its metadata.
 *
 * <p>Metadata is extracted lazily on first access to improve performance
 * during photo collection.
 */
public class Photo {

    private final Path path;

    private final Supplier<PhotoMetadata> metadataSupplier;

    private PhotoMetadata metadata;

    public Photo(@NonNull Path path) {
        this(path, PhotoMetadata.EMPTY);
    }

    public Photo(@NonNull Path path, @NonNull PhotoMetadata metadata) {
        this(path, () -> metadata);
    }

    public Photo(@NonNull Path path, @NonNull Supplier<PhotoMetadata> metadataSupplier) {
        this.path = path;
        this.metadataSupplier = metadataSupplier;
    }

    /**
     * Get photo file name.
     *
     * @return file name
     */
    @NonNull
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the file path.
     *
     * @return the path
     */
    @NonNull
    public Path path() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get photo taken time metadata.
     *
     * @return taken time string or null
     */
    @Nullable
    public String taken() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get camera make metadata.
     *
     * @return make string or null
     */
    @Nullable
    public String make() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get camera model metadata.
     *
     * @return model string or null
     */
    @Nullable
    public String model() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get focal length metadata.
     *
     * @return focal length string or null
     */
    @Nullable
    public String focalLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get shutter speed metadata.
     *
     * @return shutter speed string or null
     */
    @Nullable
    public String shutterSpeed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get aperture metadata.
     *
     * @return aperture string or null
     */
    @Nullable
    public String aperture() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get flash metadata.
     *
     * @return flash string or null
     */
    @Nullable
    public String flash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get ISO metadata.
     *
     * @return ISO string or null
     */
    @Nullable
    public String iso() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get photo modified time.
     *
     * @return modified time as {@code FileTime}
     */
    @Nullable
    public FileTime modifiedAt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get photo taken time, parsed from image tags.
     *
     * @return taken time as {@code LocalDateTime}
     */
    @Nullable
    public LocalDateTime takenAt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the photo metadata, extracting it if necessary.
     *
     * @return photo metadata
     */
    @NonNull
    public synchronized PhotoMetadata metadata() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
