package io.huangsam.photohaul.migration.factory;

import io.huangsam.photohaul.Settings;
import io.huangsam.photohaul.migration.Migrator;
import io.huangsam.photohaul.migration.PathMigrator;
import io.huangsam.photohaul.resolution.PhotoResolver;
import org.jspecify.annotations.NonNull;
import java.nio.file.Path;

/**
 * Factory for creating PathMigrator instances.
 */
public class PathMigratorFactory implements MigratorFactoryStrategy {

    @Override
    @NonNull
    public Migrator create(@NonNull Settings settings, @NonNull PhotoResolver resolver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    private Path getPathTargetDirectory(@NonNull Settings settings) {
        return settings.fileSystem().getPath(System.getProperty("user.home")).resolve(settings.getValue("path.target"));
    }
}
