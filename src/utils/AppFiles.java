package utils;

import java.io.File;

/**
 * Resolves resource files relative to an optional root directory,
 * set with the system property {@code javapong.root} (used by the web version).
 */
public final class AppFiles {
    private AppFiles() {}

    public static File get(String path) {
        String root = System.getProperty("javapong.root");
        return root == null ? new File(path) : new File(root, path);
    }
}
