package io.huangsam.photohaul.migration.factory;

import com.dropbox.core.DbxRequestConfig;
import com.dropbox.core.v2.DbxClientV2;
import io.huangsam.photohaul.Settings;
import io.huangsam.photohaul.migration.DropboxMigrator;
import io.huangsam.photohaul.migration.Migrator;
import io.huangsam.photohaul.resolution.PhotoResolver;
import org.jspecify.annotations.NonNull;

/**
 * Factory for creating DropboxMigrator instances.
 */
public class DropboxMigratorFactory implements MigratorFactoryStrategy {

    @Override
    @NonNull
    public Migrator create(@NonNull Settings settings, @NonNull PhotoResolver resolver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
