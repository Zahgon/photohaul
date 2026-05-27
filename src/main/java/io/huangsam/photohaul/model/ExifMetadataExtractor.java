package io.huangsam.photohaul.model;

import com.drew.imaging.ImageMetadataReader;
import com.drew.imaging.ImageProcessingException;
import com.drew.metadata.Directory;
import com.drew.metadata.Metadata;
import com.drew.metadata.Tag;
import org.jspecify.annotations.NonNull;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

/**
 * Extracts metadata using the metadata-extractor library.
 */
public class ExifMetadataExtractor implements MetadataExtractor {

    private static final String TAKEN_KEY_ORIGINAL = "Date/Time Original";

    private static final String TAKEN_KEY_DIGITIZED = "Date/Time Digitized";

    private static final String TAKEN_KEY_BASE = "Date/Time";

    private static final String MAKE_KEY = "Make";

    private static final String MODEL_KEY = "Model";

    private static final String FOCAL_LENGTH_KEY = "Focal Length";

    private static final String SHUTTER_SPEED_KEY = "Shutter Speed Value";

    private static final String APERTURE_KEY = "Aperture Value";

    private static final String FLASH_KEY = "Flash";

    private static final String ISO_KEY = "ISO Speed Ratings";

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy:MM:dd HH:mm:ss");

    @Override
    @NonNull
    public PhotoMetadata extract(@NonNull Path path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private LocalDateTime parseDateTime(String dateTimeStr) {
        if (dateTimeStr == null) {
            return null;
        }
        try {
            return LocalDateTime.parse(dateTimeStr, DATE_FORMATTER);
        } catch (Exception e) {
            return null;
        }
    }
}
