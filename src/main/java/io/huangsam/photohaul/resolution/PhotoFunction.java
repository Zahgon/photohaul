package io.huangsam.photohaul.resolution;

import io.huangsam.photohaul.model.Photo;
import org.jspecify.annotations.NonNull;
import java.nio.file.attribute.FileTime;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.function.Function;

public class PhotoFunction {

    /**
     * Create function to extract aperture metadata.
     *
     * @return function for aperture
     */
    @NonNull
    public static Function<Photo, String> aperture() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create function to extract flash metadata.
     *
     * @return function for flash
     */
    @NonNull
    public static Function<Photo, String> flash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create function to extract focal length metadata.
     *
     * @return function for focal length
     */
    @NonNull
    public static Function<Photo, String> focalLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create function to extract camera make metadata.
     *
     * @return function for make
     */
    @NonNull
    public static Function<Photo, String> make() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create function to extract camera model metadata.
     *
     * @return function for model
     */
    @NonNull
    public static Function<Photo, String> model() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create function to extract shutter speed metadata.
     *
     * @return function for shutter speed
     */
    @NonNull
    public static Function<Photo, String> shutterSpeed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create function to extract year from modified time.
     *
     * @return function for year modified
     */
    @NonNull
    public static Function<Photo, String> yearModified() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create function to extract year from taken time.
     *
     * @return function for year taken
     */
    @NonNull
    public static Function<Photo, String> yearTaken() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
