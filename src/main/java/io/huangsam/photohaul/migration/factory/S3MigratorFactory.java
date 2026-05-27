package io.huangsam.photohaul.migration.factory;

import io.huangsam.photohaul.Settings;
import io.huangsam.photohaul.migration.Migrator;
import io.huangsam.photohaul.migration.S3Migrator;
import io.huangsam.photohaul.resolution.PhotoResolver;
import org.jspecify.annotations.NonNull;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;

/**
 * Factory for creating S3Migrator instances.
 */
public class S3MigratorFactory implements MigratorFactoryStrategy {

    @Override
    @NonNull
    public Migrator create(@NonNull Settings settings, @NonNull PhotoResolver resolver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
