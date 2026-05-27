package io.huangsam.photohaul.migration;

import io.huangsam.photohaul.model.Photo;
import io.huangsam.photohaul.resolution.PhotoResolver;
import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import java.util.Collection;
import static org.slf4j.LoggerFactory.getLogger;

public class S3Migrator extends AbstractMigrator {

    private static final Logger LOG = getLogger(S3Migrator.class);

    @NonNull
    private final String bucketName;

    private final S3Client s3Client;

    public S3Migrator(@NonNull String bucket, PhotoResolver resolver, S3Client client, boolean dryRun) {
        super(resolver, dryRun);
        bucketName = bucket;
        s3Client = client;
    }

    @Override
    public void migratePhotos(@NonNull Collection<Photo> photos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    private String getTargetKey(@NonNull Photo photo) {
        return resolvePath(photo) + "/" + photo.name();
    }
}
