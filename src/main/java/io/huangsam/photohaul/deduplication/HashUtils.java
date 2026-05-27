package io.huangsam.photohaul.deduplication;

import org.jspecify.annotations.NonNull;
import java.nio.file.Path;

/**
 * Utility class for hashing operations.
 */
public final class HashUtils {

    private HashUtils() {
        // Prevent instantiation
    }

    /**
     * Converts a byte array to a hexadecimal string.
     *
     * @param bytes The byte array to convert.
     * @return The hexadecimal string representation.
     */
    @NonNull
    public static String bytesToHex(byte @NonNull [] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Calculates the SHA-256 hash of a file.
     *
     * @param path The path to the file.
     * @return The hexadecimal string representation of the hash.
     * @throws java.io.IOException If an I/O error occurs.
     */
    @NonNull
    public static String calculateHash(@NonNull Path path) throws java.io.IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Calculates the SHA-256 hash of a file, optionally limiting the number of bytes read.
     *
     * @param path  The path to the file.
     * @param limit The maximum number of bytes to read. If negative, the entire file is read.
     * @return The hexadecimal string representation of the hash.
     * @throws java.io.IOException If an I/O error occurs.
     */
    @NonNull
    public static String calculateHash(@NonNull Path path, int limit) throws java.io.IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
