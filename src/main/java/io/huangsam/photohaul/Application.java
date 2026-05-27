package io.huangsam.photohaul;

import io.huangsam.photohaul.deduplication.PhotoDeduplicator;
import io.huangsam.photohaul.migration.MigrationException;
import io.huangsam.photohaul.migration.Migrator;
import io.huangsam.photohaul.migration.MigratorMode;
import io.huangsam.photohaul.migration.factory.MigratorFactory;
import io.huangsam.photohaul.model.Photo;
import io.huangsam.photohaul.resolution.PhotoResolver;
import io.huangsam.photohaul.traversal.PathRuleSet;
import io.huangsam.photohaul.traversal.PathWalker;
import io.huangsam.photohaul.traversal.PhotoCollector;
import org.slf4j.Logger;
import java.util.Collection;
import static org.slf4j.LoggerFactory.getLogger;

public record Application(Settings settings, PhotoCollector photoCollector, PathRuleSet pathRuleSet, PhotoDeduplicator deduplicator, PhotoResolver photoResolver, MigratorFactory migratorFactory) {

    private static final Logger LOG = getLogger(Application.class);

    /**
     * Run the photo migration process.
     *
     * <p>Collects photos from the source path, deduplicates them, and migrates
     * them to the configured destination using the specified migrator.
     */
    public void run() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
