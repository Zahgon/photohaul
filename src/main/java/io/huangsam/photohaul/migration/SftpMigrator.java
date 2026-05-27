package io.huangsam.photohaul.migration;

import io.huangsam.photohaul.model.Photo;
import io.huangsam.photohaul.resolution.PhotoResolver;
import net.schmizz.sshj.SSHClient;
import net.schmizz.sshj.sftp.SFTPClient;
import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.function.Supplier;
import static org.slf4j.LoggerFactory.getLogger;

public class SftpMigrator extends AbstractMigrator {

    private static final Logger LOG = getLogger(SftpMigrator.class);

    @NonNull
    private final Config config;

    @NonNull
    private final String targetRoot;

    private final Supplier<SSHClient> sshClientSupplier;

    public record Config(@NonNull String host, int port, @NonNull String username, @NonNull String password) {
    }

    public SftpMigrator(@NonNull Config config, @NonNull String target, PhotoResolver resolver, boolean dryRun) {
        this(config, target, resolver, SSHClient::new, dryRun);
    }

    // For testing
    SftpMigrator(@NonNull Config config, @NonNull String target, PhotoResolver resolver, Supplier<SSHClient> sshClientSupplier, boolean dryRun) {
        super(resolver, dryRun);
        this.config = config;
        this.targetRoot = target;
        this.sshClientSupplier = sshClientSupplier;
    }

    @Override
    public void migratePhotos(java.util.@NonNull Collection<Photo> photos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    private String getTargetPath(@NonNull Photo photo) {
        return targetRoot + "/" + resolvePath(photo) + "/" + photo.name();
    }
}
