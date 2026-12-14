package com.google.ai.edge.litertlm;

import com.aibrowser.runtime.j06;
import com.aibrowser.runtime.lw;
import com.aibrowser.runtime.ps4;
import com.aibrowser.runtime.q06;
import com.aibrowser.runtime.t60;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020 ¢\u0006\u0004\b#\u0010\u0003J\u0010\u0010$\u001a\u00020 H\u0086 ¢\u0006\u0004\b$\u0010\u0003R\u0014\u0010%\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010'\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/google/ai/edge/litertlm/NativeLibraryLoader;", "", "<init>", "()V", "", "isLoaded", "()Z", "", "libName", "tryLoadLibrary", "(Ljava/lang/String;)Z", "resourcePath", "tryExtractAndLoad", "(Ljava/lang/String;Ljava/lang/String;)Z", "Ljava/io/InputStream;", "resource", "resourceName", "extractToDirectory", "extractResource", "(Ljava/io/InputStream;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "os", "()Ljava/lang/String;", "architecture", "src", "Ljava/io/File;", "dstFile", "", "copy", "(Ljava/io/InputStream;Ljava/io/File;)J", "createTemporaryDirectory", "()Ljava/io/File;", "msg", "Lcom/aibrowser/runtime/nm6;", "log", "(Ljava/lang/String;)V", "load", "nativeCheckLoaded", "JNI_LIBNAME", "Ljava/lang/String;", "DEBUG", "Z", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NativeLibraryLoader {
    private static final boolean DEBUG;
    public static final NativeLibraryLoader INSTANCE = new NativeLibraryLoader();
    private static final String JNI_LIBNAME = "litertlm_jni";

    static {
        DEBUG = System.getProperty("com.google.ai.edge.litertlm.NativeLibraryLoader.DEBUG") != null;
    }

    private NativeLibraryLoader() {
    }

    private final String architecture() {
        String property = System.getProperty("os.arch", "");
        property.getClass();
        String lowerCase = property.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return lowerCase.equals("amd64") ? "x86_64" : lowerCase;
    }

    private final long copy(InputStream src, File dstFile) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(dstFile);
        try {
            byte[] bArr = new byte[1048576];
            int i = src.read(bArr);
            long j = 0;
            while (i >= 0) {
                fileOutputStream.write(bArr, 0, i);
                j += (long) i;
                i = src.read(bArr);
            }
            fileOutputStream.close();
            return j;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                t60.r(fileOutputStream, th);
                throw th2;
            }
        }
    }

    private final File createTemporaryDirectory() {
        String property = System.getProperty("java.io.tmpdir");
        property.getClass();
        File file = new File(property);
        String str = "litertlm_native_libraries-" + System.currentTimeMillis() + "-";
        for (int i = 0; i < 1000; i++) {
            File file2 = new File(file, ps4.h(i, str));
            if (file2.mkdir()) {
                return file2;
            }
        }
        lw.r(ps4.l("Could not create a temporary directory (tried to make ", str, "*) to extract LiteRT-LM native libraries."));
        return null;
    }

    private final String extractResource(InputStream resource, String resourceName, String extractToDirectory) throws IOException {
        File file = new File(extractToDirectory, resourceName);
        file.deleteOnExit();
        String string = file.toString();
        string.getClass();
        log("extracting native library to: ".concat(string));
        log("copied " + copy(resource, file) + " bytes to " + string);
        return string;
    }

    private final boolean isLoaded() {
        try {
            nativeCheckLoaded();
            return true;
        } catch (UnsatisfiedLinkError unused) {
            return false;
        }
    }

    private final void log(String msg) {
        if (DEBUG) {
            System.err.println("com.google.ai.edge.litertlm.NativeLibraryLoader: " + msg);
        }
    }

    private final String os() {
        String property = System.getProperty("os.name", "");
        property.getClass();
        String lowerCase = property.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (j06.f0(lowerCase, "linux", false)) {
            return "linux";
        }
        if (j06.f0(lowerCase, "os x", false) || j06.f0(lowerCase, "darwin", false)) {
            return "darwin";
        }
        if (j06.f0(lowerCase, "windows", false)) {
            return "windows";
        }
        Pattern patternCompile = Pattern.compile("\\s");
        patternCompile.getClass();
        String strReplaceAll = patternCompile.matcher(lowerCase).replaceAll("");
        strReplaceAll.getClass();
        return strReplaceAll;
    }

    private final boolean tryExtractAndLoad(String resourcePath, String libName) {
        log(ps4.k("Attempting to extract from: ", resourcePath));
        ClassLoader classLoader = NativeLibraryLoader.class.getClassLoader();
        InputStream resourceAsStream = classLoader != null ? classLoader.getResourceAsStream(resourcePath) : null;
        if (resourceAsStream == null) {
            log(ps4.k("Resource not found: ", resourcePath));
            return false;
        }
        try {
            File fileCreateTemporaryDirectory = createTemporaryDirectory();
            fileCreateTemporaryDirectory.deleteOnExit();
            String canonicalPath = fileCreateTemporaryDirectory.getCanonicalPath();
            canonicalPath.getClass();
            System.load(extractResource(resourceAsStream, libName, canonicalPath));
            return true;
        } catch (IOException e) {
            log("Failed to extract " + resourcePath + ": " + e);
            return false;
        } catch (UnsatisfiedLinkError e2) {
            log("Failed to load extracted library from " + resourcePath + ": " + e2);
            return false;
        }
    }

    private final boolean tryLoadLibrary(String libName) {
        try {
            System.loadLibrary(libName);
            return true;
        } catch (UnsatisfiedLinkError e) {
            log("System.loadLibrary(" + libName + ") failed: " + e.getMessage());
            return false;
        }
    }

    public final void load() {
        if (isLoaded()) {
            log("Skip loading as the native library is loaded already.");
            return;
        }
        if (tryLoadLibrary(JNI_LIBNAME)) {
            log("Loaded litertlm_jni from library path.");
            return;
        }
        String strMapLibraryName = System.mapLibraryName(JNI_LIBNAME);
        strMapLibraryName.getClass();
        String strA0 = q06.a0(strMapLibraryName, ".dylib", ".so");
        String strConcat = "com/google/ai/edge/litertlm/jni/".concat(strA0);
        if (tryExtractAndLoad(strConcat, strA0)) {
            log("Loaded litertlm_jni from JAR: ".concat(strConcat));
            return;
        }
        StringBuilder sbR = ps4.r("com/google/ai/edge/litertlm/jni/", os(), "-", architecture(), "/");
        sbR.append(strA0);
        String string = sbR.toString();
        if (tryExtractAndLoad(string, strA0)) {
            log("Loaded litertlm_jni from JAR: ".concat(string));
            return;
        }
        throw new UnsatisfiedLinkError("Failed to load native library litertlm_jni. Tried system path, " + strConcat + ", and " + string);
    }

    public final native void nativeCheckLoaded();
}
