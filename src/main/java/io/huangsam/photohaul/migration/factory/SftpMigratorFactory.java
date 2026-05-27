package io.huangsam.photohaul.migration.factory;

import io.huangsam.photohaul.Settings;
import io.huangsam.photohaul.migration.Migrator;
import io.huangsam.photohaul.migration.SftpMigrator;
import io.huangsam.photohaul.resolution.PhotoResolver;
import org.jspecify.annotations.NonNull;

/**
 * Factory for creating SftpMigrator instances.
 */
public class SftpMigratorFactory implements MigratorFactoryStrategy {

    @Override
    @NonNull
    public Migrator create(@NonNull Settings settings, @NonNull PhotoResolver resolver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
