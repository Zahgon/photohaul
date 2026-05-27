package io.huangsam.photohaul;

import io.huangsam.photohaul.migration.MigratorMode;
import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;
import static org.slf4j.LoggerFactory.getLogger;

public record Settings(Properties properties, FileSystem fileSystem) {

    private static final Logger LOG = getLogger(Settings.class);

    private static final String CONFIG_FILE_SYSTEM_PROPERTY = "photohaul.config";

    private static final String CONFIG_FILE_DEFAULT = "config.properties";

    /**
     * Provides the default Settings instance, attempting to load from a system property
     * or falling back to a default file name.
     *
     * @return A Settings instance.
     * @throws IllegalStateException if the settings file is not found.
     */
    @NonNull
    public static Settings getDefault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Loads settings from a classpath resource name, with a filesystem fallback.
     * The loading order is as follows:
     *
     * <ol>
     *     <li>Try classpath resource via {@link java.lang.ClassLoader#getResourceAsStream(String)}</li>
     *     <li>If not found, try reading from the filesystem path specified by {@code name}</li>
     * </ol>
     *
     * @param name The classpath resource name or filesystem path.
     * @return A Settings instance.
     * @throws IllegalStateException if the settings file is not found in either location.
     * @throws RuntimeException      if the settings file cannot be parsed.
     */
    public static Settings load(@NonNull String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves a mandatory string value from settings. Throws NullPointerException if key is not found.
     *
     * @param key The key to look up.
     * @return The string value associated with the key.
     * @throws NullPointerException if the key is not found.
     */
    @NonNull
    public String getValue(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves a string value from settings, with a fallback default.
     *
     * @param key   The key to look up.
     * @param other The default value to return if the key is not found.
     * @return The string value, or the default if not found.
     */
    public String getValue(String key, String other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Constructs the full source path by resolving a path from the "path.source" property
     * against the user's home directory.
     *
     * @return The resolved source path.
     * @throws IllegalArgumentException if "path.source" is missing.
     */
    @NonNull
    public Path getSourcePath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the MigratorMode from the {@code migrator.mode} property.
     *
     * @return The MigratorMode enum value.
     * @throws IllegalArgumentException if "migrator.mode" is missing or invalid.
     */
    @NonNull
    public MigratorMode getMigratorMode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check if delta migration is enabled.
     *
     * <p>When enabled, only new or modified files will be migrated based on
     * comparing file metadata (size and last modified time) against a state file
     * maintained at the destination.
     *
     * @return true if delta migration is enabled (delta.enabled=true), false by default
     */
    public boolean isDeltaEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check if dry run mode is enabled.
     *
     * <p>When enabled, the migration process will simulate all operations without
     * actually moving or copying any files. This is useful for auditing the migration
     * logic and verifying target paths before committing to changes.
     *
     * @return true if dry run is enabled (dryrun.enabled=true), false by default
     */
    public boolean isDryRun() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
