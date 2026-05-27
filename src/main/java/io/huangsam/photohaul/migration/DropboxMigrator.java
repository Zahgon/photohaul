package io.huangsam.photohaul.migration;

import com.dropbox.core.DbxException;
import com.dropbox.core.v2.DbxClientV2;
import com.dropbox.core.v2.files.DbxUserFilesRequests;
import com.dropbox.core.v2.files.ListFolderErrorException;
import io.huangsam.photohaul.model.Photo;
import io.huangsam.photohaul.resolution.PhotoResolver;
import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.util.Collection;
import static org.slf4j.LoggerFactory.getLogger;

public class DropboxMigrator extends AbstractMigrator {

    private static final Logger LOG = getLogger(DropboxMigrator.class);

    @NonNull
    private final String targetRoot;

    private final DbxClientV2 dropboxClient;

    public DropboxMigrator(@NonNull String target, PhotoResolver resolver, DbxClientV2 client, boolean dryRun) {
        super(resolver, dryRun);
        if (!target.startsWith("/")) {
            throw new IllegalArgumentException("Target must begin with a '/' character");
        }
        targetRoot = target;
        dropboxClient = client;
    }

    @Override
    public void migratePhotos(@NonNull Collection<Photo> photos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    private String getTargetPath(Photo photo) {
        return targetRoot + "/" + resolvePath(photo);
    }
}
