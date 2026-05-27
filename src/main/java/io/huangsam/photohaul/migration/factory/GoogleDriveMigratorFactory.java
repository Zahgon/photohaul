package io.huangsam.photohaul.migration.factory;

import com.google.api.client.http.HttpRequestInitializer;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.services.drive.Drive;
import com.google.api.services.drive.DriveScopes;
import com.google.auth.http.HttpCredentialsAdapter;
import com.google.auth.oauth2.GoogleCredentials;
import io.huangsam.photohaul.Settings;
import io.huangsam.photohaul.migration.GoogleDriveMigrator;
import io.huangsam.photohaul.migration.MigrationException;
import io.huangsam.photohaul.migration.Migrator;
import io.huangsam.photohaul.migration.MigratorMode;
import io.huangsam.photohaul.resolution.PhotoResolver;
import org.jspecify.annotations.NonNull;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/**
 * Factory for creating GoogleDriveMigrator instances.
 */
public class GoogleDriveMigratorFactory implements MigratorFactoryStrategy {

    private static final JsonFactory JSON_FACTORY = GsonFactory.getDefaultInstance();

    private static final List<String> SCOPES = List.of(DriveScopes.DRIVE);

    @Override
    @NonNull
    public Migrator create(@NonNull Settings settings, @NonNull PhotoResolver resolver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
