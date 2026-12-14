package com.aibrowser.runtime;

import android.content.res.AssetManager;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class cw1 {
    public static final byte[] A;
    public static final byte[] B;
    public static final String[] C;
    public static final int[] D;
    public static final byte[] E;
    public static final zv1 F;
    public static final zv1[][] G;
    public static final zv1[] H;
    public static final HashMap[] I;
    public static final HashMap[] J;
    public static final Set K;
    public static final HashMap L;
    public static final Charset M;
    public static final byte[] N;
    public static final byte[] O;
    public static final boolean m = Log.isLoggable("ExifInterface", 3);
    public static final int[] n;
    public static final int[] o;
    public static final byte[] p;
    public static final byte[] q;
    public static final byte[] r;
    public static final byte[] s;
    public static final byte[] t;
    public static final byte[] u;
    public static final byte[] v;
    public static final byte[] w;
    public static final byte[] x;
    public static final byte[] y;
    public static final byte[] z;
    public final FileDescriptor a;
    public final AssetManager.AssetInputStream b;
    public int c;
    public final HashMap[] d;
    public final HashSet e;
    public ByteOrder f;
    public boolean g;
    public int h;
    public int i;
    public int j;
    public int k;
    public yv1 l;

    static {
        Arrays.asList(1, 6, 3, 8);
        Arrays.asList(2, 7, 4, 5);
        n = new int[]{8, 8, 8};
        o = new int[]{8};
        p = new byte[]{-1, -40, -1};
        q = new byte[]{102, 116, 121, 112};
        r = new byte[]{109, 105, 102, 49};
        s = new byte[]{104, 101, 105, 99};
        t = new byte[]{97, 118, 105, 102};
        u = new byte[]{97, 118, 105, 115};
        v = new byte[]{79, 76, 89, 77, 80, 0};
        w = new byte[]{79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
        x = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
        y = "XML:com.adobe.xmp\u0000\u0000\u0000\u0000\u0000".getBytes(StandardCharsets.UTF_8);
        z = new byte[]{82, 73, 70, 70};
        A = new byte[]{87, 69, 66, 80};
        B = new byte[]{69, 88, 73, 70};
        "VP8X".getBytes(Charset.defaultCharset());
        "VP8L".getBytes(Charset.defaultCharset());
        "VP8 ".getBytes(Charset.defaultCharset());
        "ANIM".getBytes(Charset.defaultCharset());
        "ANMF".getBytes(Charset.defaultCharset());
        C = new String[]{"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        D = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        E = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
        zv1[] zv1VarArr = {new zv1("NewSubfileType", 254, 4), new zv1("SubfileType", 255, 4), new zv1(256, 3, 4, "ImageWidth"), new zv1(257, 3, 4, "ImageLength"), new zv1("BitsPerSample", 258, 3), new zv1("Compression", 259, 3), new zv1("PhotometricInterpretation", 262, 3), new zv1("ImageDescription", 270, 2), new zv1("Make", 271, 2), new zv1("Model", 272, 2), new zv1(273, 3, 4, "StripOffsets"), new zv1("Orientation", 274, 3), new zv1("SamplesPerPixel", 277, 3), new zv1(278, 3, 4, "RowsPerStrip"), new zv1(279, 3, 4, "StripByteCounts"), new zv1("XResolution", 282, 5), new zv1("YResolution", 283, 5), new zv1("PlanarConfiguration", 284, 3), new zv1("ResolutionUnit", 296, 3), new zv1("TransferFunction", 301, 3), new zv1("Software", 305, 2), new zv1("DateTime", 306, 2), new zv1("Artist", 315, 2), new zv1("WhitePoint", 318, 5), new zv1("PrimaryChromaticities", 319, 5), new zv1("SubIFDPointer", 330, 4), new zv1("JPEGInterchangeFormat", 513, 4), new zv1("JPEGInterchangeFormatLength", 514, 4), new zv1("YCbCrCoefficients", 529, 5), new zv1("YCbCrSubSampling", 530, 3), new zv1("YCbCrPositioning", 531, 3), new zv1("ReferenceBlackWhite", 532, 5), new zv1("Copyright", 33432, 2), new zv1("ExifIFDPointer", 34665, 4), new zv1("GPSInfoIFDPointer", 34853, 4), new zv1("SensorTopBorder", 4, 4), new zv1("SensorLeftBorder", 5, 4), new zv1("SensorBottomBorder", 6, 4), new zv1("SensorRightBorder", 7, 4), new zv1("ISO", 23, 3), new zv1("JpgFromRaw", 46, 7), new zv1("Xmp", 700, 1)};
        zv1[] zv1VarArr2 = {new zv1("ExposureTime", 33434, 5), new zv1("FNumber", 33437, 5), new zv1("ExposureProgram", 34850, 3), new zv1("SpectralSensitivity", 34852, 2), new zv1("PhotographicSensitivity", 34855, 3), new zv1("OECF", 34856, 7), new zv1("SensitivityType", 34864, 3), new zv1("StandardOutputSensitivity", 34865, 4), new zv1("RecommendedExposureIndex", 34866, 4), new zv1("ISOSpeed", 34867, 4), new zv1("ISOSpeedLatitudeyyy", 34868, 4), new zv1("ISOSpeedLatitudezzz", 34869, 4), new zv1("ExifVersion", 36864, 2), new zv1("DateTimeOriginal", 36867, 2), new zv1("DateTimeDigitized", 36868, 2), new zv1("OffsetTime", 36880, 2), new zv1("OffsetTimeOriginal", 36881, 2), new zv1("OffsetTimeDigitized", 36882, 2), new zv1("ComponentsConfiguration", 37121, 7), new zv1("CompressedBitsPerPixel", 37122, 5), new zv1("ShutterSpeedValue", 37377, 10), new zv1("ApertureValue", 37378, 5), new zv1("BrightnessValue", 37379, 10), new zv1("ExposureBiasValue", 37380, 10), new zv1("MaxApertureValue", 37381, 5), new zv1("SubjectDistance", 37382, 5), new zv1("MeteringMode", 37383, 3), new zv1("LightSource", 37384, 3), new zv1("Flash", 37385, 3), new zv1("FocalLength", 37386, 5), new zv1("SubjectArea", 37396, 3), new zv1("MakerNote", 37500, 7), new zv1("UserComment", 37510, 7), new zv1("SubSecTime", 37520, 2), new zv1("SubSecTimeOriginal", 37521, 2), new zv1("SubSecTimeDigitized", 37522, 2), new zv1("FlashpixVersion", 40960, 7), new zv1("ColorSpace", 40961, 3), new zv1(40962, 3, 4, "PixelXDimension"), new zv1(40963, 3, 4, "PixelYDimension"), new zv1("RelatedSoundFile", 40964, 2), new zv1("InteroperabilityIFDPointer", 40965, 4), new zv1("FlashEnergy", 41483, 5), new zv1("SpatialFrequencyResponse", 41484, 7), new zv1("FocalPlaneXResolution", 41486, 5), new zv1("FocalPlaneYResolution", 41487, 5), new zv1("FocalPlaneResolutionUnit", 41488, 3), new zv1("SubjectLocation", 41492, 3), new zv1("ExposureIndex", 41493, 5), new zv1("SensingMethod", 41495, 3), new zv1("FileSource", 41728, 7), new zv1("SceneType", 41729, 7), new zv1("CFAPattern", 41730, 7), new zv1("CustomRendered", 41985, 3), new zv1("ExposureMode", 41986, 3), new zv1("WhiteBalance", 41987, 3), new zv1("DigitalZoomRatio", 41988, 5), new zv1("FocalLengthIn35mmFilm", 41989, 3), new zv1("SceneCaptureType", 41990, 3), new zv1("GainControl", 41991, 3), new zv1("Contrast", 41992, 3), new zv1("Saturation", 41993, 3), new zv1("Sharpness", 41994, 3), new zv1("DeviceSettingDescription", 41995, 7), new zv1("SubjectDistanceRange", 41996, 3), new zv1("ImageUniqueID", 42016, 2), new zv1("CameraOwnerName", 42032, 2), new zv1("BodySerialNumber", 42033, 2), new zv1("LensSpecification", 42034, 5), new zv1("LensMake", 42035, 2), new zv1("LensModel", 42036, 2), new zv1("Gamma", 42240, 5), new zv1("DNGVersion", 50706, 1), new zv1(50720, 3, 4, "DefaultCropSize")};
        zv1[] zv1VarArr3 = {new zv1("GPSVersionID", 0, 1), new zv1("GPSLatitudeRef", 1, 2), new zv1(2, 5, 10, "GPSLatitude"), new zv1("GPSLongitudeRef", 3, 2), new zv1(4, 5, 10, "GPSLongitude"), new zv1("GPSAltitudeRef", 5, 1), new zv1("GPSAltitude", 6, 5), new zv1("GPSTimeStamp", 7, 5), new zv1("GPSSatellites", 8, 2), new zv1("GPSStatus", 9, 2), new zv1("GPSMeasureMode", 10, 2), new zv1("GPSDOP", 11, 5), new zv1("GPSSpeedRef", 12, 2), new zv1("GPSSpeed", 13, 5), new zv1("GPSTrackRef", 14, 2), new zv1("GPSTrack", 15, 5), new zv1("GPSImgDirectionRef", 16, 2), new zv1("GPSImgDirection", 17, 5), new zv1("GPSMapDatum", 18, 2), new zv1("GPSDestLatitudeRef", 19, 2), new zv1("GPSDestLatitude", 20, 5), new zv1("GPSDestLongitudeRef", 21, 2), new zv1("GPSDestLongitude", 22, 5), new zv1("GPSDestBearingRef", 23, 2), new zv1("GPSDestBearing", 24, 5), new zv1("GPSDestDistanceRef", 25, 2), new zv1("GPSDestDistance", 26, 5), new zv1("GPSProcessingMethod", 27, 7), new zv1("GPSAreaInformation", 28, 7), new zv1("GPSDateStamp", 29, 2), new zv1("GPSDifferential", 30, 3), new zv1("GPSHPositioningError", 31, 5)};
        zv1[] zv1VarArr4 = {new zv1("InteroperabilityIndex", 1, 2)};
        zv1[] zv1VarArr5 = {new zv1("NewSubfileType", 254, 4), new zv1("SubfileType", 255, 4), new zv1(256, 3, 4, "ThumbnailImageWidth"), new zv1(257, 3, 4, "ThumbnailImageLength"), new zv1("BitsPerSample", 258, 3), new zv1("Compression", 259, 3), new zv1("PhotometricInterpretation", 262, 3), new zv1("ImageDescription", 270, 2), new zv1("Make", 271, 2), new zv1("Model", 272, 2), new zv1(273, 3, 4, "StripOffsets"), new zv1("ThumbnailOrientation", 274, 3), new zv1("SamplesPerPixel", 277, 3), new zv1(278, 3, 4, "RowsPerStrip"), new zv1(279, 3, 4, "StripByteCounts"), new zv1("XResolution", 282, 5), new zv1("YResolution", 283, 5), new zv1("PlanarConfiguration", 284, 3), new zv1("ResolutionUnit", 296, 3), new zv1("TransferFunction", 301, 3), new zv1("Software", 305, 2), new zv1("DateTime", 306, 2), new zv1("Artist", 315, 2), new zv1("WhitePoint", 318, 5), new zv1("PrimaryChromaticities", 319, 5), new zv1("SubIFDPointer", 330, 4), new zv1("JPEGInterchangeFormat", 513, 4), new zv1("JPEGInterchangeFormatLength", 514, 4), new zv1("YCbCrCoefficients", 529, 5), new zv1("YCbCrSubSampling", 530, 3), new zv1("YCbCrPositioning", 531, 3), new zv1("ReferenceBlackWhite", 532, 5), new zv1("Copyright", 33432, 2), new zv1("ExifIFDPointer", 34665, 4), new zv1("GPSInfoIFDPointer", 34853, 4), new zv1("DNGVersion", 50706, 1), new zv1(50720, 3, 4, "DefaultCropSize")};
        F = new zv1("StripOffsets", 273, 3);
        G = new zv1[][]{zv1VarArr, zv1VarArr2, zv1VarArr3, zv1VarArr4, zv1VarArr5, zv1VarArr, new zv1[]{new zv1("ThumbnailImage", 256, 7), new zv1("CameraSettingsIFDPointer", 8224, 4), new zv1("ImageProcessingIFDPointer", 8256, 4)}, new zv1[]{new zv1("PreviewImageStart", 257, 4), new zv1("PreviewImageLength", 258, 4)}, new zv1[]{new zv1("AspectFrame", 4371, 3)}, new zv1[]{new zv1("ColorSpace", 55, 3)}};
        H = new zv1[]{new zv1("SubIFDPointer", 330, 4), new zv1("ExifIFDPointer", 34665, 4), new zv1("GPSInfoIFDPointer", 34853, 4), new zv1("InteroperabilityIFDPointer", 40965, 4), new zv1("CameraSettingsIFDPointer", 8224, 1), new zv1("ImageProcessingIFDPointer", 8256, 1)};
        I = new HashMap[10];
        J = new HashMap[10];
        K = Collections.unmodifiableSet(new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance")));
        L = new HashMap();
        Charset charsetForName = Charset.forName("US-ASCII");
        M = charsetForName;
        N = "Exif\u0000\u0000".getBytes(charsetForName);
        O = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        int i = 0;
        while (true) {
            zv1[][] zv1VarArr6 = G;
            if (i >= zv1VarArr6.length) {
                HashMap map = L;
                zv1[] zv1VarArr7 = H;
                map.put(Integer.valueOf(zv1VarArr7[0].a), 5);
                map.put(Integer.valueOf(zv1VarArr7[1].a), 1);
                map.put(Integer.valueOf(zv1VarArr7[2].a), 2);
                map.put(Integer.valueOf(zv1VarArr7[3].a), 3);
                map.put(Integer.valueOf(zv1VarArr7[4].a), 7);
                map.put(Integer.valueOf(zv1VarArr7[5].a), 8);
                Pattern.compile(".*[1-9].*");
                Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            I[i] = new HashMap();
            J[i] = new HashMap();
            for (zv1 zv1Var : zv1VarArr6[i]) {
                I[i].put(Integer.valueOf(zv1Var.a), zv1Var);
                J[i].put(zv1Var.b, zv1Var);
            }
            i++;
        }
    }

    public cw1(InputStream inputStream) throws IOException {
        zv1[][] zv1VarArr = G;
        this.d = new HashMap[zv1VarArr.length];
        this.e = new HashSet(zv1VarArr.length);
        this.f = ByteOrder.BIG_ENDIAN;
        boolean z2 = inputStream instanceof AssetManager.AssetInputStream;
        boolean z3 = m;
        if (z2) {
            this.b = (AssetManager.AssetInputStream) inputStream;
            this.a = null;
        } else if (inputStream instanceof FileInputStream) {
            FileInputStream fileInputStream = (FileInputStream) inputStream;
            try {
                Os.lseek(fileInputStream.getFD(), 0L, OsConstants.SEEK_CUR);
                this.b = null;
                this.a = fileInputStream.getFD();
            } catch (Exception unused) {
                if (z3) {
                    Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
                }
                this.b = null;
                this.a = null;
            }
        } else {
            this.b = null;
            this.a = null;
        }
        for (int i = 0; i < zv1VarArr.length; i++) {
            try {
                try {
                    this.d[i] = new HashMap();
                } catch (IOException | UnsupportedOperationException e) {
                    if (z3) {
                        Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file (ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                    }
                    a();
                    if (!z3) {
                        return;
                    }
                }
            } catch (Throwable th) {
                a();
                if (z3) {
                    q();
                }
                throw th;
            }
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
        int iG = g(bufferedInputStream);
        this.c = iG;
        if (iG == 4 || iG == 9 || iG == 13 || iG == 14) {
            xv1 xv1Var = new xv1(bufferedInputStream);
            int i2 = this.c;
            if (i2 == 4) {
                f(xv1Var, 0, 0);
            } else if (i2 == 13) {
                i(xv1Var);
            } else if (i2 == 9) {
                j(xv1Var);
            } else if (i2 == 14) {
                m(xv1Var);
            }
        } else {
            bw1 bw1Var = new bw1(bufferedInputStream);
            int i3 = this.c;
            if (i3 == 12 || i3 == 15) {
                e(bw1Var, i3);
            } else if (i3 == 7) {
                h(bw1Var);
            } else if (i3 == 10) {
                l(bw1Var);
            } else {
                k(bw1Var);
            }
            bw1Var.seek(this.h);
            v(bw1Var);
        }
        a();
        if (!z3) {
            return;
        }
        q();
    }

    public static ByteOrder r(xv1 xv1Var) throws IOException {
        short s2 = xv1Var.readShort();
        boolean z2 = m;
        if (s2 == 18761) {
            if (z2) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s2 != 19789) {
            bv1.u("Invalid byte order: ", Integer.toHexString(s2));
            return null;
        }
        if (z2) {
            Log.d("ExifInterface", "readExifSegment: Byte Align MM");
        }
        return ByteOrder.BIG_ENDIAN;
    }

    public final void a() {
        String strB = b("DateTimeOriginal");
        HashMap[] mapArr = this.d;
        if (strB != null && b("DateTime") == null) {
            HashMap map = mapArr[0];
            byte[] bytes = strB.concat(WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR).getBytes(M);
            map.put("DateTime", new yv1(bytes, 2, bytes.length));
        }
        if (b("ImageWidth") == null) {
            mapArr[0].put("ImageWidth", yv1.a(0L, this.f));
        }
        if (b("ImageLength") == null) {
            mapArr[0].put("ImageLength", yv1.a(0L, this.f));
        }
        if (b("Orientation") == null) {
            mapArr[0].put("Orientation", yv1.a(0L, this.f));
        }
        if (b("LightSource") == null) {
            mapArr[1].put("LightSource", yv1.a(0L, this.f));
        }
    }

    public final String b(String str) {
        yv1 yv1VarD = d(str);
        if (yv1VarD != null) {
            int i = yv1VarD.a;
            if (str.equals("GPSTimeStamp")) {
                if (i != 5 && i != 10) {
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + i);
                    return null;
                }
                aw1[] aw1VarArr = (aw1[]) yv1VarD.g(this.f);
                if (aw1VarArr == null || aw1VarArr.length != 3) {
                    Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(aw1VarArr));
                    return null;
                }
                aw1 aw1Var = aw1VarArr[0];
                Integer numValueOf = Integer.valueOf((int) (aw1Var.a / aw1Var.b));
                aw1 aw1Var2 = aw1VarArr[1];
                Integer numValueOf2 = Integer.valueOf((int) (aw1Var2.a / aw1Var2.b));
                aw1 aw1Var3 = aw1VarArr[2];
                return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (aw1Var3.a / aw1Var3.b)));
            }
            boolean zContains = K.contains(str);
            ByteOrder byteOrder = this.f;
            if (!zContains) {
                return yv1VarD.f(byteOrder);
            }
            try {
                return Double.toString(yv1VarD.d(byteOrder));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public final int c() {
        yv1 yv1VarD = d("Orientation");
        if (yv1VarD == null) {
            return 1;
        }
        try {
            return yv1VarD.e(this.f);
        } catch (NumberFormatException unused) {
            return 1;
        }
    }

    public final yv1 d(String str) {
        yv1 yv1Var;
        int i;
        yv1 yv1Var2;
        if ("ISOSpeedRatings".equals(str)) {
            if (m) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        if ("Xmp".equals(str) && (i = this.c) != 4 && ((i == 9 || i == 15 || i == 12 || i == 13) && (yv1Var2 = this.l) != null)) {
            return yv1Var2;
        }
        for (int i2 = 0; i2 < G.length; i2++) {
            yv1 yv1Var3 = (yv1) this.d[i2].get(str);
            if (yv1Var3 != null) {
                return yv1Var3;
            }
        }
        if (!"Xmp".equals(str) || (yv1Var = this.l) == null) {
            return null;
        }
        return yv1Var;
    }

    public final void e(bw1 bw1Var, int i) {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i2;
        if (i == 15 && Build.VERSION.SDK_INT < 31) {
            lw.w("Reading EXIF from AVIF files is supported from SDK 31 and above");
            return;
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever.setDataSource(new wv1(bw1Var));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                HashMap[] mapArr = this.d;
                if (strExtractMetadata != null) {
                    mapArr[0].put("ImageWidth", yv1.c(Integer.parseInt(strExtractMetadata), this.f));
                }
                if (strExtractMetadata3 != null) {
                    mapArr[0].put("ImageLength", yv1.c(Integer.parseInt(strExtractMetadata3), this.f));
                }
                if (strExtractMetadata2 != null) {
                    int i3 = Integer.parseInt(strExtractMetadata2);
                    if (i3 == 90) {
                        i2 = 6;
                    } else if (i3 != 180) {
                        i2 = i3 != 270 ? 1 : 8;
                    } else {
                        i2 = 3;
                    }
                    mapArr[0].put("Orientation", yv1.c(i2, this.f));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i4 = Integer.parseInt(strExtractMetadata4);
                    int i5 = Integer.parseInt(strExtractMetadata5);
                    if (i5 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    bw1Var.seek(i4);
                    byte[] bArr = new byte[6];
                    bw1Var.readFully(bArr);
                    int i6 = i4 + 6;
                    int i7 = i5 - 6;
                    if (!Arrays.equals(bArr, N)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i7];
                    bw1Var.readFully(bArr2);
                    this.h = i6;
                    s(0, bArr2);
                }
                String strExtractMetadata8 = mediaMetadataRetriever.extractMetadata(41);
                String strExtractMetadata9 = mediaMetadataRetriever.extractMetadata(42);
                if (strExtractMetadata8 != null && strExtractMetadata9 != null) {
                    int i8 = Integer.parseInt(strExtractMetadata8);
                    int i9 = Integer.parseInt(strExtractMetadata9);
                    long j = i8;
                    bw1Var.seek(j);
                    byte[] bArr3 = new byte[i9];
                    bw1Var.readFully(bArr3);
                    this.l = new yv1(j, bArr3, 1, i9);
                }
                if (m) {
                    Log.d("ExifInterface", "Heif meta: " + strExtractMetadata + "x" + strExtractMetadata3 + ", rotation " + strExtractMetadata2);
                }
                try {
                    mediaMetadataRetriever.release();
                } catch (IOException unused) {
                }
            } catch (RuntimeException e) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.", e);
            }
        } catch (Throwable th) {
            try {
                mediaMetadataRetriever.release();
                throw th;
            } catch (IOException unused2) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00b0 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:37:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:38:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:56:0x015f A[LOOP:0: B:10:0x0034->B:56:0x015f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:74:0x0166 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x00a2. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:31:0x00a5. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x00a8. Please report as an issue. */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1092)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    public final void f(com.aibrowser.runtime.xv1 r23, int r24, int r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 448
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.cw1.f(com.aibrowser.runtime.xv1, int, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:146:0x01a5  */
    public final int g(BufferedInputStream bufferedInputStream) throws Throwable {
        int i;
        xv1 xv1Var;
        int i2;
        xv1 xv1Var2;
        int i3;
        int i4;
        long j;
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        int i5 = 0;
        while (true) {
            byte[] bArr2 = p;
            if (i5 >= bArr2.length) {
                return 4;
            }
            if (bArr[i5] != bArr2[i5]) {
                byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
                for (int i6 = 0; i6 < bytes.length; i6++) {
                    if (bArr[i6] != bytes[i6]) {
                        xv1 xv1Var3 = null;
                        try {
                            xv1Var = new xv1(bArr);
                            try {
                                try {
                                    long j2 = xv1Var.readInt();
                                    byte[] bArr3 = new byte[4];
                                    xv1Var.readFully(bArr3);
                                    if (Arrays.equals(bArr3, q)) {
                                        if (j2 == 1) {
                                            j2 = xv1Var.readLong();
                                            j = 16;
                                            if (j2 < 16) {
                                            }
                                            xv1Var.close();
                                            i = 0;
                                            i2 = 0;
                                        } else {
                                            j = 8;
                                        }
                                        if (j2 > 5000) {
                                            j2 = 5000;
                                        }
                                        long j3 = j2 - j;
                                        if (j3 < 8) {
                                            xv1Var.close();
                                            i = 0;
                                            i2 = 0;
                                        } else {
                                            byte[] bArr4 = new byte[4];
                                            long j4 = 0;
                                            boolean z2 = false;
                                            boolean z3 = false;
                                            boolean z4 = false;
                                            while (true) {
                                                if (j4 < j3 / 4) {
                                                    try {
                                                        xv1Var.readFully(bArr4);
                                                        if (j4 != 1) {
                                                            i = 0;
                                                            try {
                                                                if (Arrays.equals(bArr4, r)) {
                                                                    z2 = true;
                                                                } else if (Arrays.equals(bArr4, s)) {
                                                                    z3 = true;
                                                                } else if (Arrays.equals(bArr4, t) || Arrays.equals(bArr4, u)) {
                                                                    z4 = true;
                                                                }
                                                                if (!z2) {
                                                                    continue;
                                                                } else if (z3) {
                                                                    xv1Var.close();
                                                                    i2 = 12;
                                                                } else if (z4) {
                                                                    xv1Var.close();
                                                                    i2 = 15;
                                                                }
                                                            } catch (Exception e) {
                                                                e = e;
                                                                if (m) {
                                                                    Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
                                                                }
                                                                if (xv1Var != null) {
                                                                    xv1Var.close();
                                                                }
                                                                i2 = i;
                                                            }
                                                        }
                                                        j4++;
                                                    } catch (EOFException unused) {
                                                        i = 0;
                                                        xv1Var.close();
                                                        i2 = i;
                                                    }
                                                } else {
                                                    i = 0;
                                                }
                                                xv1Var.close();
                                                i2 = i;
                                            }
                                        }
                                    } else {
                                        xv1Var.close();
                                        i = 0;
                                        i2 = 0;
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    i = 0;
                                }
                            } catch (Throwable th) {
                                th = th;
                                xv1Var3 = xv1Var;
                                if (xv1Var3 != null) {
                                    xv1Var3.close();
                                }
                                throw th;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            i = 0;
                            xv1Var = null;
                        } catch (Throwable th2) {
                            th = th2;
                            if (xv1Var3 != null) {
                                xv1Var3.close();
                            }
                            throw th;
                        }
                        if (i2 != 0) {
                            return i2;
                        }
                        try {
                            xv1Var2 = new xv1(bArr);
                            try {
                                ByteOrder byteOrderR = r(xv1Var2);
                                this.f = byteOrderR;
                                xv1Var2.m = byteOrderR;
                                short s2 = xv1Var2.readShort();
                                i3 = (s2 == 20306 || s2 == 21330) ? 1 : i;
                                xv1Var2.close();
                            } catch (Exception unused2) {
                                if (xv1Var2 != null) {
                                    xv1Var2.close();
                                }
                                i3 = i;
                            } catch (Throwable th3) {
                                th = th3;
                                xv1Var3 = xv1Var2;
                                if (xv1Var3 != null) {
                                    xv1Var3.close();
                                }
                                throw th;
                            }
                        } catch (Exception unused3) {
                            xv1Var2 = null;
                        } catch (Throwable th4) {
                            th = th4;
                        }
                        if (i3 != 0) {
                            return 7;
                        }
                        try {
                            xv1 xv1Var4 = new xv1(bArr);
                            try {
                                ByteOrder byteOrderR2 = r(xv1Var4);
                                this.f = byteOrderR2;
                                xv1Var4.m = byteOrderR2;
                                i4 = xv1Var4.readShort() != 85 ? i : 1;
                                xv1Var4.close();
                            } catch (Exception unused4) {
                                xv1Var3 = xv1Var4;
                                if (xv1Var3 != null) {
                                    xv1Var3.close();
                                }
                                i4 = i;
                            } catch (Throwable th5) {
                                th = th5;
                                xv1Var3 = xv1Var4;
                                if (xv1Var3 != null) {
                                    xv1Var3.close();
                                }
                                throw th;
                            }
                        } catch (Exception unused5) {
                        } catch (Throwable th6) {
                            th = th6;
                        }
                        if (i4 != 0) {
                            return 10;
                        }
                        int i7 = i;
                        while (true) {
                            byte[] bArr5 = x;
                            if (i7 >= bArr5.length) {
                                return 13;
                            }
                            if (bArr[i7] != bArr5[i7]) {
                                int i8 = i;
                                while (true) {
                                    byte[] bArr6 = z;
                                    if (i8 >= bArr6.length) {
                                        int i9 = i;
                                        while (true) {
                                            byte[] bArr7 = A;
                                            if (i9 >= bArr7.length) {
                                                return 14;
                                            }
                                            if (bArr[bArr6.length + i9 + 4] != bArr7[i9]) {
                                                break;
                                            }
                                            i9++;
                                        }
                                    } else {
                                        if (bArr[i8] != bArr6[i8]) {
                                            break;
                                        }
                                        i8++;
                                    }
                                }
                                return i;
                            }
                            i7++;
                        }
                    }
                }
                return 9;
            }
            i5++;
        }
    }

    public final void h(bw1 bw1Var) throws Throwable {
        int i;
        int i2;
        k(bw1Var);
        HashMap[] mapArr = this.d;
        yv1 yv1Var = (yv1) mapArr[1].get("MakerNote");
        if (yv1Var != null) {
            bw1 bw1Var2 = new bw1(yv1Var.d);
            bw1Var2.m = this.f;
            byte[] bArr = v;
            byte[] bArr2 = new byte[bArr.length];
            bw1Var2.readFully(bArr2);
            bw1Var2.seek(0L);
            byte[] bArr3 = w;
            byte[] bArr4 = new byte[bArr3.length];
            bw1Var2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                bw1Var2.seek(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                bw1Var2.seek(12L);
            }
            t(bw1Var2, 6);
            yv1 yv1Var2 = (yv1) mapArr[7].get("PreviewImageStart");
            yv1 yv1Var3 = (yv1) mapArr[7].get("PreviewImageLength");
            if (yv1Var2 != null && yv1Var3 != null) {
                mapArr[5].put("JPEGInterchangeFormat", yv1Var2);
                mapArr[5].put("JPEGInterchangeFormatLength", yv1Var3);
            }
            yv1 yv1Var4 = (yv1) mapArr[8].get("AspectFrame");
            if (yv1Var4 != null) {
                int[] iArr = (int[]) yv1Var4.g(this.f);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i3 = iArr[2];
                int i4 = iArr[0];
                if (i3 <= i4 || (i = iArr[3]) <= (i2 = iArr[1])) {
                    return;
                }
                int i5 = (i3 - i4) + 1;
                int i6 = (i - i2) + 1;
                if (i5 < i6) {
                    int i7 = i5 + i6;
                    i6 = i7 - i6;
                    i5 = i7 - i6;
                }
                yv1 yv1VarC = yv1.c(i5, this.f);
                yv1 yv1VarC2 = yv1.c(i6, this.f);
                mapArr[0].put("ImageWidth", yv1VarC);
                mapArr[0].put("ImageLength", yv1VarC2);
            }
        }
    }

    public final void i(xv1 xv1Var) throws Throwable {
        if (m) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + xv1Var);
        }
        xv1Var.m = ByteOrder.BIG_ENDIAN;
        int i = xv1Var.l;
        xv1Var.a(x.length);
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            if (z2 && z3) {
                return;
            }
            try {
                int i2 = xv1Var.readInt();
                int i3 = xv1Var.readInt();
                int i4 = xv1Var.l;
                int i5 = i4 + i2 + 4;
                int i6 = i4 - i;
                if (i6 == 16 && i3 != 1229472850) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appear as the first chunk");
                }
                if (i3 == 1229278788) {
                    return;
                }
                if (i3 == 1700284774 && !z2) {
                    this.h = i6;
                    byte[] bArr = new byte[i2];
                    xv1Var.readFully(bArr);
                    int i7 = xv1Var.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(i3 >>> 24);
                    crc32.update(i3 >>> 16);
                    crc32.update(i3 >>> 8);
                    crc32.update(i3);
                    crc32.update(bArr);
                    if (((int) crc32.getValue()) != i7) {
                        throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i7 + ", calculated CRC value: " + crc32.getValue());
                    }
                    s(0, bArr);
                    y();
                    v(new xv1(bArr));
                    z2 = true;
                } else if (i3 == 1767135348 && !z3) {
                    byte[] bArr2 = y;
                    if (i2 >= bArr2.length) {
                        int length = bArr2.length;
                        byte[] bArr3 = new byte[length];
                        xv1Var.readFully(bArr3);
                        if (Arrays.equals(bArr3, bArr2)) {
                            int i8 = xv1Var.l - i;
                            int i9 = i2 - length;
                            byte[] bArr4 = new byte[i9];
                            xv1Var.readFully(bArr4);
                            this.l = new yv1(i8, bArr4, 1, i9);
                            z3 = true;
                        }
                    }
                }
                xv1Var.a(i5 - xv1Var.l);
            } catch (EOFException e) {
                throw new IOException("Encountered corrupt PNG file.", e);
            }
        }
    }

    public final void j(xv1 xv1Var) throws Throwable {
        boolean z2 = m;
        if (z2) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + xv1Var);
        }
        xv1Var.a(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        xv1Var.readFully(bArr);
        xv1Var.readFully(bArr2);
        xv1Var.readFully(bArr3);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        int i3 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i2];
        xv1Var.a(i - xv1Var.l);
        xv1Var.readFully(bArr4);
        f(new xv1(bArr4), i, 5);
        xv1Var.a(i3 - xv1Var.l);
        xv1Var.m = ByteOrder.BIG_ENDIAN;
        int i4 = xv1Var.readInt();
        if (z2) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + i4);
        }
        for (int i5 = 0; i5 < i4; i5++) {
            int unsignedShort = xv1Var.readUnsignedShort();
            int unsignedShort2 = xv1Var.readUnsignedShort();
            if (unsignedShort == F.a) {
                short s2 = xv1Var.readShort();
                short s3 = xv1Var.readShort();
                yv1 yv1VarC = yv1.c(s2, this.f);
                yv1 yv1VarC2 = yv1.c(s3, this.f);
                HashMap[] mapArr = this.d;
                mapArr[0].put("ImageLength", yv1VarC);
                mapArr[0].put("ImageWidth", yv1VarC2);
                if (z2) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) s2) + ", width: " + ((int) s3));
                    return;
                }
                return;
            }
            xv1Var.a(unsignedShort2);
        }
    }

    public final void k(bw1 bw1Var) throws Throwable {
        p(bw1Var);
        t(bw1Var, 0);
        x(bw1Var, 0);
        x(bw1Var, 5);
        x(bw1Var, 4);
        y();
        if (this.c == 8) {
            HashMap[] mapArr = this.d;
            yv1 yv1Var = (yv1) mapArr[1].get("MakerNote");
            if (yv1Var != null) {
                bw1 bw1Var2 = new bw1(yv1Var.d);
                bw1Var2.m = this.f;
                bw1Var2.a(6);
                t(bw1Var2, 9);
                yv1 yv1Var2 = (yv1) mapArr[9].get("ColorSpace");
                if (yv1Var2 != null) {
                    mapArr[1].put("ColorSpace", yv1Var2);
                }
            }
        }
    }

    public final void l(bw1 bw1Var) throws Throwable {
        if (m) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + bw1Var);
        }
        k(bw1Var);
        HashMap[] mapArr = this.d;
        yv1 yv1Var = (yv1) mapArr[0].get("JpgFromRaw");
        if (yv1Var != null) {
            f(new xv1(yv1Var.d), (int) yv1Var.c, 5);
        }
        yv1 yv1Var2 = (yv1) mapArr[0].get("ISO");
        yv1 yv1Var3 = (yv1) mapArr[1].get("PhotographicSensitivity");
        if (yv1Var2 == null || yv1Var3 != null) {
            return;
        }
        mapArr[1].put("PhotographicSensitivity", yv1Var2);
    }

    public final void m(xv1 xv1Var) throws Throwable {
        if (m) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + xv1Var);
        }
        xv1Var.m = ByteOrder.LITTLE_ENDIAN;
        xv1Var.a(z.length);
        int i = xv1Var.readInt() + 8;
        byte[] bArr = A;
        xv1Var.a(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                xv1Var.readFully(bArr2);
                int i2 = xv1Var.readInt();
                int i3 = length + 8;
                if (Arrays.equals(B, bArr2)) {
                    byte[] bArrCopyOfRange = new byte[i2];
                    xv1Var.readFully(bArrCopyOfRange);
                    byte[] bArr3 = N;
                    if (qh8.b(bArrCopyOfRange, bArr3)) {
                        bArrCopyOfRange = Arrays.copyOfRange(bArrCopyOfRange, bArr3.length, i2);
                    }
                    this.h = i3;
                    s(0, bArrCopyOfRange);
                    v(new xv1(bArrCopyOfRange));
                    return;
                }
                if (i2 % 2 == 1) {
                    i2++;
                }
                length = i3 + i2;
                if (length == i) {
                    return;
                }
                if (length > i) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                xv1Var.a(i2);
            } catch (EOFException e) {
                throw new IOException("Encountered corrupt WebP file.", e);
            }
        }
    }

    public final void n(xv1 xv1Var, HashMap map) throws Throwable {
        yv1 yv1Var = (yv1) map.get("JPEGInterchangeFormat");
        yv1 yv1Var2 = (yv1) map.get("JPEGInterchangeFormatLength");
        if (yv1Var == null || yv1Var2 == null) {
            return;
        }
        int iE = yv1Var.e(this.f);
        int iE2 = yv1Var2.e(this.f);
        if (this.c == 7) {
            iE += this.i;
        }
        if (iE > 0 && iE2 > 0 && this.b == null && this.a == null) {
            xv1Var.a(iE);
            xv1Var.readFully(new byte[iE2]);
        }
        if (m) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + iE + ", length: " + iE2);
        }
    }

    public final boolean o(HashMap map) {
        yv1 yv1Var = (yv1) map.get("ImageLength");
        yv1 yv1Var2 = (yv1) map.get("ImageWidth");
        if (yv1Var == null || yv1Var2 == null) {
            return false;
        }
        return yv1Var.e(this.f) <= 512 && yv1Var2.e(this.f) <= 512;
    }

    public final void p(bw1 bw1Var) throws IOException {
        ByteOrder byteOrderR = r(bw1Var);
        this.f = byteOrderR;
        bw1Var.m = byteOrderR;
        int unsignedShort = bw1Var.readUnsignedShort();
        int i = this.c;
        if (i != 7 && i != 10 && unsignedShort != 42) {
            bv1.u("Invalid start code: ", Integer.toHexString(unsignedShort));
            return;
        }
        int i2 = bw1Var.readInt();
        if (i2 < 8) {
            lw.u(ps4.h(i2, "Invalid first Ifd offset: "));
            return;
        }
        int i3 = i2 - 8;
        if (i3 > 0) {
            bw1Var.a(i3);
        }
    }

    public final void q() {
        int i = 0;
        while (true) {
            HashMap[] mapArr = this.d;
            if (i >= mapArr.length) {
                return;
            }
            StringBuilder sbP = ps4.p("The size of tag group[", i, "]: ");
            sbP.append(mapArr[i].size());
            Log.d("ExifInterface", sbP.toString());
            for (Map.Entry entry : mapArr[i].entrySet()) {
                yv1 yv1Var = (yv1) entry.getValue();
                Log.d("ExifInterface", "tagName: " + ((String) entry.getKey()) + ", tagType: " + yv1Var.toString() + ", tagValue: '" + yv1Var.f(this.f) + "'");
            }
            i++;
        }
    }

    public final void s(int i, byte[] bArr) throws IOException {
        bw1 bw1Var = new bw1(bArr);
        p(bw1Var);
        t(bw1Var, i);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0210  */
    /* JADX WARN: Code duplicated, block: B:103:0x0214  */
    /* JADX WARN: Code duplicated, block: B:108:0x0221  */
    /* JADX WARN: Code duplicated, block: B:109:0x0226  */
    /* JADX WARN: Code duplicated, block: B:110:0x0232  */
    /* JADX WARN: Code duplicated, block: B:112:0x0239  */
    /* JADX WARN: Code duplicated, block: B:115:0x0253 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:119:0x025b  */
    /* JADX WARN: Code duplicated, block: B:127:0x0299  */
    /* JADX WARN: Code duplicated, block: B:129:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:132:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:134:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:137:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:139:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:148:0x0328  */
    /* JADX WARN: Code duplicated, block: B:175:0x032b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x014f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0158  */
    /* JADX WARN: Code duplicated, block: B:74:0x0160  */
    /* JADX WARN: Code duplicated, block: B:76:0x0166  */
    /* JADX WARN: Code duplicated, block: B:77:0x017a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0181  */
    /* JADX WARN: Code duplicated, block: B:82:0x018b  */
    /* JADX WARN: Code duplicated, block: B:83:0x018d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0191  */
    /* JADX WARN: Code duplicated, block: B:86:0x0194  */
    /* JADX WARN: Code duplicated, block: B:90:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:93:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:95:0x0206  */
    /* JADX WARN: Code duplicated, block: B:97:0x0209  */
    /* JADX WARN: Code duplicated, block: B:99:0x020c  */
    /* JADX WARN: Instruction removed from duplicated block: B:129:0x02a1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:76:0x0166, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:93:0x01eb, please report this as an issue */
    public final void t(bw1 bw1Var, int i) throws IOException {
        HashMap[] mapArr;
        long j;
        long j2;
        boolean z2;
        int i2;
        long j3;
        Integer num;
        HashSet hashSet;
        long j4;
        String str;
        int unsignedShort;
        long j5;
        String strJ;
        int i3;
        int i4 = bw1Var.l;
        int i5 = bw1Var.o;
        Integer numValueOf = Integer.valueOf(i4);
        HashSet hashSet2 = this.e;
        hashSet2.add(numValueOf);
        short s2 = bw1Var.readShort();
        boolean z3 = m;
        if (z3) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + ((int) s2));
        }
        if (s2 <= 0) {
            return;
        }
        short s3 = 0;
        while (true) {
            mapArr = this.d;
            if (s3 >= s2) {
                break;
            }
            int unsignedShort2 = bw1Var.readUnsignedShort();
            int unsignedShort3 = bw1Var.readUnsignedShort();
            int i6 = bw1Var.readInt();
            long j6 = ((long) bw1Var.l) + 4;
            short s4 = s2;
            zv1 zv1Var = (zv1) I[i].get(Integer.valueOf(unsignedShort2));
            if (z3) {
                Log.d("ExifInterface", String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i), Integer.valueOf(unsignedShort2), zv1Var != null ? zv1Var.b : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i6)));
            }
            if (zv1Var != null) {
                if (unsignedShort3 > 0) {
                    int[] iArr = D;
                    if (unsignedShort3 < iArr.length) {
                        byte b = zv1Var.c;
                        if (b == 7 || unsignedShort3 == 7 || b == unsignedShort3 || (i2 = zv1Var.d) == unsignedShort3 || (((b == 4 || i2 == 4) && unsignedShort3 == 3) || (((b == 9 || i2 == 9) && unsignedShort3 == 8) || ((b == 12 || i2 == 12) && unsignedShort3 == 11)))) {
                            if (unsignedShort3 == 7) {
                                unsignedShort3 = b;
                            }
                            j = j6;
                            j2 = ((long) i6) * ((long) iArr[unsignedShort3]);
                            if (j2 < 0 || j2 > 2147483647L) {
                                if (z3 != 0) {
                                    Log.d("ExifInterface", "Skip the tag entry since the number of components is invalid: " + i6);
                                }
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        } else if (z3 != 0) {
                            Log.d("ExifInterface", "Skip the tag entry since data format (" + C[unsignedShort3] + ") is unexpected for tag: " + zv1Var.b);
                        }
                    }
                    if (z2) {
                        j3 = j;
                        if (j2 > 4) {
                            i3 = bw1Var.readInt();
                            if (z3 != 0) {
                                Log.d("ExifInterface", "seek to data offset: " + i3);
                            }
                            if (this.c == 7) {
                                if ("MakerNote".equals(zv1Var.b)) {
                                    this.i = i3;
                                } else if (i != 6 && "ThumbnailImage".equals(zv1Var.b)) {
                                    this.j = i3;
                                    this.k = i6;
                                    yv1 yv1VarC = yv1.c(6, this.f);
                                    yv1 yv1VarA = yv1.a(this.j, this.f);
                                    yv1 yv1VarA2 = yv1.a(this.k, this.f);
                                    mapArr[4].put("Compression", yv1VarC);
                                    mapArr[4].put("JPEGInterchangeFormat", yv1VarA);
                                    mapArr[4].put("JPEGInterchangeFormatLength", yv1VarA2);
                                }
                            }
                            bw1Var.seek(i3);
                        } else {
                            j3 = j3;
                            unsignedShort2 = unsignedShort2;
                            zv1Var = zv1Var;
                        }
                        num = (Integer) L.get(Integer.valueOf(unsignedShort2));
                        if (z3 != 0) {
                            Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j2);
                        }
                        if (num != null) {
                            if (unsignedShort3 != 3) {
                                if (unsignedShort3 == 4) {
                                    j5 = ((long) bw1Var.readInt()) & 4294967295L;
                                } else if (unsignedShort3 == 8) {
                                    unsignedShort = bw1Var.readShort();
                                } else if (unsignedShort3 != 9 || unsignedShort3 == 13) {
                                    unsignedShort = bw1Var.readInt();
                                } else {
                                    j5 = -1;
                                }
                                if (z3 != 0) {
                                    Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), zv1Var.b));
                                }
                                if (j5 > 0 || (i5 != -1 && j5 >= i5)) {
                                    hashSet = hashSet2;
                                    if (z3 != 0) {
                                        strJ = gt2.j("Skip jump into the IFD since its offset is invalid: ", j5);
                                        if (i5 != -1) {
                                            strJ = strJ + " (total length: " + i5 + ")";
                                        }
                                        Log.d("ExifInterface", strJ);
                                    }
                                } else {
                                    hashSet = hashSet2;
                                    if (!hashSet.contains(Integer.valueOf((int) j5))) {
                                        bw1Var.seek(j5);
                                        t(bw1Var, num.intValue());
                                    } else if (z3 != 0) {
                                        Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + j5 + ")");
                                    }
                                }
                                bw1Var.seek(j3);
                            } else {
                                unsignedShort = bw1Var.readUnsignedShort();
                            }
                            j5 = unsignedShort;
                            if (z3 != 0) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), zv1Var.b));
                            }
                            if (j5 > 0) {
                                hashSet = hashSet2;
                                if (z3 != 0) {
                                    strJ = gt2.j("Skip jump into the IFD since its offset is invalid: ", j5);
                                    if (i5 != -1) {
                                        strJ = strJ + " (total length: " + i5 + ")";
                                    }
                                    Log.d("ExifInterface", strJ);
                                }
                            } else {
                                hashSet = hashSet2;
                                if (z3 != 0) {
                                    strJ = gt2.j("Skip jump into the IFD since its offset is invalid: ", j5);
                                    if (i5 != -1) {
                                        strJ = strJ + " (total length: " + i5 + ")";
                                    }
                                    Log.d("ExifInterface", strJ);
                                }
                            }
                            bw1Var.seek(j3);
                        } else {
                            hashSet = hashSet2;
                            j4 = j3;
                            int i7 = bw1Var.l + this.h;
                            byte[] bArr = new byte[(int) j2];
                            bw1Var.readFully(bArr);
                            yv1 yv1Var = new yv1(i7, bArr, unsignedShort3, i6);
                            HashMap map = mapArr[i];
                            str = zv1Var.b;
                            map.put(str, yv1Var);
                            if ("DNGVersion".equals(str)) {
                                this.c = 3;
                            }
                            if (((!"Make".equals(str) || "Model".equals(str)) && yv1Var.f(this.f).contains("PENTAX")) || ("Compression".equals(str) && yv1Var.e(this.f) == 65535)) {
                                this.c = 8;
                            }
                            if (bw1Var.l != j4) {
                                bw1Var.seek(j4);
                            }
                        }
                    } else {
                        bw1Var.seek(j);
                        hashSet = hashSet2;
                    }
                    s3 = (short) (s3 + 1);
                    hashSet2 = hashSet;
                    s2 = s4;
                    z3 = z3;
                }
                j = j6;
                if (z3 != 0) {
                    Log.d("ExifInterface", "Skip the tag entry since data format is invalid: " + unsignedShort3);
                }
                j2 = 0;
                z2 = false;
                if (z2) {
                    bw1Var.seek(j);
                    hashSet = hashSet2;
                } else {
                    j3 = j;
                    if (j2 > 4) {
                        i3 = bw1Var.readInt();
                        if (z3 != 0) {
                            Log.d("ExifInterface", "seek to data offset: " + i3);
                        }
                        if (this.c == 7) {
                            if ("MakerNote".equals(zv1Var.b)) {
                                this.i = i3;
                            } else if (i != 6) {
                            }
                        }
                        bw1Var.seek(i3);
                    } else {
                        j3 = j3;
                        unsignedShort2 = unsignedShort2;
                        zv1Var = zv1Var;
                    }
                    num = (Integer) L.get(Integer.valueOf(unsignedShort2));
                    if (z3 != 0) {
                        Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j2);
                    }
                    if (num != null) {
                        if (unsignedShort3 != 3) {
                            if (unsignedShort3 == 4) {
                                j5 = ((long) bw1Var.readInt()) & 4294967295L;
                            } else if (unsignedShort3 == 8) {
                                if (unsignedShort3 != 9) {
                                }
                                unsignedShort = bw1Var.readInt();
                            } else {
                                unsignedShort = bw1Var.readShort();
                            }
                            if (z3 != 0) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), zv1Var.b));
                            }
                            if (j5 > 0) {
                                hashSet = hashSet2;
                                if (z3 != 0) {
                                    strJ = gt2.j("Skip jump into the IFD since its offset is invalid: ", j5);
                                    if (i5 != -1) {
                                        strJ = strJ + " (total length: " + i5 + ")";
                                    }
                                    Log.d("ExifInterface", strJ);
                                }
                            } else {
                                hashSet = hashSet2;
                                if (z3 != 0) {
                                    strJ = gt2.j("Skip jump into the IFD since its offset is invalid: ", j5);
                                    if (i5 != -1) {
                                        strJ = strJ + " (total length: " + i5 + ")";
                                    }
                                    Log.d("ExifInterface", strJ);
                                }
                            }
                            bw1Var.seek(j3);
                        } else {
                            unsignedShort = bw1Var.readUnsignedShort();
                        }
                        j5 = unsignedShort;
                        if (z3 != 0) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), zv1Var.b));
                        }
                        if (j5 > 0) {
                            hashSet = hashSet2;
                            if (z3 != 0) {
                                strJ = gt2.j("Skip jump into the IFD since its offset is invalid: ", j5);
                                if (i5 != -1) {
                                    strJ = strJ + " (total length: " + i5 + ")";
                                }
                                Log.d("ExifInterface", strJ);
                            }
                        } else {
                            hashSet = hashSet2;
                            if (z3 != 0) {
                                strJ = gt2.j("Skip jump into the IFD since its offset is invalid: ", j5);
                                if (i5 != -1) {
                                    strJ = strJ + " (total length: " + i5 + ")";
                                }
                                Log.d("ExifInterface", strJ);
                            }
                        }
                        bw1Var.seek(j3);
                    } else {
                        hashSet = hashSet2;
                        j4 = j3;
                        int i8 = bw1Var.l + this.h;
                        byte[] bArr2 = new byte[(int) j2];
                        bw1Var.readFully(bArr2);
                        yv1 yv1Var2 = new yv1(i8, bArr2, unsignedShort3, i6);
                        HashMap map2 = mapArr[i];
                        str = zv1Var.b;
                        map2.put(str, yv1Var2);
                        if ("DNGVersion".equals(str)) {
                            this.c = 3;
                        }
                        if (!"Make".equals(str)) {
                        }
                        this.c = 8;
                        if (bw1Var.l != j4) {
                            bw1Var.seek(j4);
                        }
                    }
                }
                s3 = (short) (s3 + 1);
                hashSet2 = hashSet;
                s2 = s4;
                z3 = z3;
            } else if (z3) {
                Log.d("ExifInterface", "Skip the tag entry since tag number is not defined: " + unsignedShort2);
            }
            j = j6;
            j2 = 0;
            z2 = false;
            if (z2) {
                bw1Var.seek(j);
                hashSet = hashSet2;
            } else {
                j3 = j;
                if (j2 > 4) {
                    i3 = bw1Var.readInt();
                    if (z3 != 0) {
                        Log.d("ExifInterface", "seek to data offset: " + i3);
                    }
                    if (this.c == 7) {
                        if ("MakerNote".equals(zv1Var.b)) {
                            this.i = i3;
                        } else if (i != 6) {
                        }
                    }
                    bw1Var.seek(i3);
                } else {
                    j3 = j3;
                    unsignedShort2 = unsignedShort2;
                    zv1Var = zv1Var;
                }
                num = (Integer) L.get(Integer.valueOf(unsignedShort2));
                if (z3 != 0) {
                    Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j2);
                }
                if (num != null) {
                    if (unsignedShort3 != 3) {
                        if (unsignedShort3 == 4) {
                            j5 = ((long) bw1Var.readInt()) & 4294967295L;
                        } else if (unsignedShort3 == 8) {
                            if (unsignedShort3 != 9) {
                            }
                            unsignedShort = bw1Var.readInt();
                        } else {
                            unsignedShort = bw1Var.readShort();
                        }
                        if (z3 != 0) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), zv1Var.b));
                        }
                        if (j5 > 0) {
                            hashSet = hashSet2;
                            if (z3 != 0) {
                                strJ = gt2.j("Skip jump into the IFD since its offset is invalid: ", j5);
                                if (i5 != -1) {
                                    strJ = strJ + " (total length: " + i5 + ")";
                                }
                                Log.d("ExifInterface", strJ);
                            }
                        } else {
                            hashSet = hashSet2;
                            if (z3 != 0) {
                                strJ = gt2.j("Skip jump into the IFD since its offset is invalid: ", j5);
                                if (i5 != -1) {
                                    strJ = strJ + " (total length: " + i5 + ")";
                                }
                                Log.d("ExifInterface", strJ);
                            }
                        }
                        bw1Var.seek(j3);
                    } else {
                        unsignedShort = bw1Var.readUnsignedShort();
                    }
                    j5 = unsignedShort;
                    if (z3 != 0) {
                        Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), zv1Var.b));
                    }
                    if (j5 > 0) {
                        hashSet = hashSet2;
                        if (z3 != 0) {
                            strJ = gt2.j("Skip jump into the IFD since its offset is invalid: ", j5);
                            if (i5 != -1) {
                                strJ = strJ + " (total length: " + i5 + ")";
                            }
                            Log.d("ExifInterface", strJ);
                        }
                    } else {
                        hashSet = hashSet2;
                        if (z3 != 0) {
                            strJ = gt2.j("Skip jump into the IFD since its offset is invalid: ", j5);
                            if (i5 != -1) {
                                strJ = strJ + " (total length: " + i5 + ")";
                            }
                            Log.d("ExifInterface", strJ);
                        }
                    }
                    bw1Var.seek(j3);
                } else {
                    hashSet = hashSet2;
                    j4 = j3;
                    int i9 = bw1Var.l + this.h;
                    byte[] bArr3 = new byte[(int) j2];
                    bw1Var.readFully(bArr3);
                    yv1 yv1Var3 = new yv1(i9, bArr3, unsignedShort3, i6);
                    HashMap map3 = mapArr[i];
                    str = zv1Var.b;
                    map3.put(str, yv1Var3);
                    if ("DNGVersion".equals(str)) {
                        this.c = 3;
                    }
                    if (!"Make".equals(str)) {
                    }
                    this.c = 8;
                    if (bw1Var.l != j4) {
                        bw1Var.seek(j4);
                    }
                }
            }
            s3 = (short) (s3 + 1);
            hashSet2 = hashSet;
            s2 = s4;
            z3 = z3;
        }
        HashSet hashSet3 = hashSet2;
        boolean z4 = z3;
        int i10 = bw1Var.readInt();
        if (z4) {
            Log.d("ExifInterface", String.format("nextIfdOffset: %d", Integer.valueOf(i10)));
        }
        long j7 = i10;
        if (j7 <= 0) {
            if (z4) {
                Log.d("ExifInterface", "Stop reading file since a wrong offset may cause an infinite loop: " + i10);
                return;
            }
            return;
        }
        if (hashSet3.contains(Integer.valueOf(i10))) {
            if (z4) {
                Log.d("ExifInterface", "Stop reading file since re-reading an IFD may cause an infinite loop: " + i10);
                return;
            }
            return;
        }
        bw1Var.seek(j7);
        if (mapArr[4].isEmpty()) {
            t(bw1Var, 4);
        } else if (mapArr[5].isEmpty()) {
            t(bw1Var, 5);
        }
    }

    public final void u(String str, int i, String str2) {
        HashMap[] mapArr = this.d;
        if (mapArr[i].isEmpty() || mapArr[i].get(str) == null) {
            return;
        }
        HashMap map = mapArr[i];
        map.put(str2, (yv1) map.get(str));
        mapArr[i].remove(str);
    }

    public final void v(xv1 xv1Var) throws Throwable {
        yv1 yv1Var;
        int iE;
        HashMap map = this.d[4];
        yv1 yv1Var2 = (yv1) map.get("Compression");
        if (yv1Var2 == null) {
            n(xv1Var, map);
            return;
        }
        int iE2 = yv1Var2.e(this.f);
        if (iE2 != 1) {
            if (iE2 == 6) {
                n(xv1Var, map);
                return;
            } else if (iE2 != 7) {
                return;
            }
        }
        yv1 yv1Var3 = (yv1) map.get("BitsPerSample");
        if (yv1Var3 != null) {
            int[] iArr = (int[]) yv1Var3.g(this.f);
            int[] iArr2 = n;
            if (Arrays.equals(iArr2, iArr) || (this.c == 3 && (yv1Var = (yv1) map.get("PhotometricInterpretation")) != null && (((iE = yv1Var.e(this.f)) == 1 && Arrays.equals(iArr, o)) || (iE == 6 && Arrays.equals(iArr, iArr2))))) {
                yv1 yv1Var4 = (yv1) map.get("StripOffsets");
                yv1 yv1Var5 = (yv1) map.get("StripByteCounts");
                if (yv1Var4 == null || yv1Var5 == null) {
                    return;
                }
                long[] jArrA = qh8.a(yv1Var4.g(this.f));
                long[] jArrA2 = qh8.a(yv1Var5.g(this.f));
                if (jArrA == null || jArrA.length == 0) {
                    Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
                    return;
                }
                if (jArrA2 == null || jArrA2.length == 0) {
                    Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
                    return;
                }
                if (jArrA.length != jArrA2.length) {
                    Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
                    return;
                }
                long j = 0;
                for (long j2 : jArrA2) {
                    j += j2;
                }
                byte[] bArr = new byte[(int) j];
                this.g = true;
                int i = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < jArrA.length; i3++) {
                    int i4 = (int) jArrA[i3];
                    int i5 = (int) jArrA2[i3];
                    if (i3 < jArrA.length - 1 && i4 + i5 != jArrA[i3 + 1]) {
                        this.g = false;
                    }
                    int i6 = i4 - i;
                    if (i6 < 0) {
                        Log.d("ExifInterface", "Invalid strip offset value");
                        return;
                    }
                    try {
                        xv1Var.a(i6);
                        int i7 = i + i6;
                        byte[] bArr2 = new byte[i5];
                        try {
                            xv1Var.readFully(bArr2);
                            i = i7 + i5;
                            System.arraycopy(bArr2, 0, bArr, i2, i5);
                            i2 += i5;
                        } catch (EOFException unused) {
                            Log.d("ExifInterface", "Failed to read " + i5 + " bytes.");
                            return;
                        }
                    } catch (EOFException unused2) {
                        Log.d("ExifInterface", "Failed to skip " + i6 + " bytes.");
                        return;
                    }
                }
                if (this.g) {
                    long j3 = jArrA[0];
                    return;
                }
                return;
            }
        }
        if (m) {
            Log.d("ExifInterface", "Unsupported data type value");
        }
    }

    public final void w(int i, int i2) throws Throwable {
        HashMap[] mapArr = this.d;
        boolean zIsEmpty = mapArr[i].isEmpty();
        boolean z2 = m;
        if (zIsEmpty || mapArr[i2].isEmpty()) {
            if (z2) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        yv1 yv1Var = (yv1) mapArr[i].get("ImageLength");
        yv1 yv1Var2 = (yv1) mapArr[i].get("ImageWidth");
        yv1 yv1Var3 = (yv1) mapArr[i2].get("ImageLength");
        yv1 yv1Var4 = (yv1) mapArr[i2].get("ImageWidth");
        if (yv1Var == null || yv1Var2 == null) {
            if (z2) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (yv1Var3 == null || yv1Var4 == null) {
            if (z2) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int iE = yv1Var.e(this.f);
        int iE2 = yv1Var2.e(this.f);
        int iE3 = yv1Var3.e(this.f);
        int iE4 = yv1Var4.e(this.f);
        if (iE >= iE3 || iE2 >= iE4) {
            return;
        }
        HashMap map = mapArr[i];
        mapArr[i] = mapArr[i2];
        mapArr[i2] = map;
    }

    public final void x(bw1 bw1Var, int i) throws Throwable {
        yv1 yv1VarC;
        yv1 yv1VarC2;
        HashMap[] mapArr = this.d;
        yv1 yv1Var = (yv1) mapArr[i].get("DefaultCropSize");
        yv1 yv1Var2 = (yv1) mapArr[i].get("SensorTopBorder");
        yv1 yv1Var3 = (yv1) mapArr[i].get("SensorLeftBorder");
        yv1 yv1Var4 = (yv1) mapArr[i].get("SensorBottomBorder");
        yv1 yv1Var5 = (yv1) mapArr[i].get("SensorRightBorder");
        if (yv1Var != null) {
            int i2 = yv1Var.a;
            ByteOrder byteOrder = this.f;
            if (i2 == 5) {
                aw1[] aw1VarArr = (aw1[]) yv1Var.g(byteOrder);
                if (aw1VarArr == null || aw1VarArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(aw1VarArr));
                    return;
                }
                yv1VarC = yv1.b(aw1VarArr[0], this.f);
                yv1VarC2 = yv1.b(aw1VarArr[1], this.f);
            } else {
                int[] iArr = (int[]) yv1Var.g(byteOrder);
                if (iArr == null || iArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
                yv1VarC = yv1.c(iArr[0], this.f);
                yv1VarC2 = yv1.c(iArr[1], this.f);
            }
            mapArr[i].put("ImageWidth", yv1VarC);
            mapArr[i].put("ImageLength", yv1VarC2);
            return;
        }
        if (yv1Var2 != null && yv1Var3 != null && yv1Var4 != null && yv1Var5 != null) {
            int iE = yv1Var2.e(this.f);
            int iE2 = yv1Var4.e(this.f);
            int iE3 = yv1Var5.e(this.f);
            int iE4 = yv1Var3.e(this.f);
            if (iE2 <= iE || iE3 <= iE4) {
                return;
            }
            yv1 yv1VarC3 = yv1.c(iE2 - iE, this.f);
            yv1 yv1VarC4 = yv1.c(iE3 - iE4, this.f);
            mapArr[i].put("ImageLength", yv1VarC3);
            mapArr[i].put("ImageWidth", yv1VarC4);
            return;
        }
        yv1 yv1Var6 = (yv1) mapArr[i].get("ImageLength");
        yv1 yv1Var7 = (yv1) mapArr[i].get("ImageWidth");
        if (yv1Var6 == null || yv1Var7 == null) {
            yv1 yv1Var8 = (yv1) mapArr[i].get("JPEGInterchangeFormat");
            yv1 yv1Var9 = (yv1) mapArr[i].get("JPEGInterchangeFormatLength");
            if (yv1Var8 == null || yv1Var9 == null) {
                return;
            }
            int iE5 = yv1Var8.e(this.f);
            int iE6 = yv1Var8.e(this.f);
            bw1Var.seek(iE5);
            byte[] bArr = new byte[iE6];
            bw1Var.readFully(bArr);
            f(new xv1(bArr), iE5, i);
        }
    }

    public final void y() throws Throwable {
        w(0, 5);
        w(0, 4);
        w(5, 4);
        HashMap[] mapArr = this.d;
        yv1 yv1Var = (yv1) mapArr[1].get("PixelXDimension");
        yv1 yv1Var2 = (yv1) mapArr[1].get("PixelYDimension");
        if (yv1Var != null && yv1Var2 != null) {
            mapArr[0].put("ImageWidth", yv1Var);
            mapArr[0].put("ImageLength", yv1Var2);
        }
        if (mapArr[4].isEmpty() && o(mapArr[5])) {
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap();
        }
        if (!o(mapArr[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        u("ThumbnailOrientation", 0, "Orientation");
        u("ThumbnailImageLength", 0, "ImageLength");
        u("ThumbnailImageWidth", 0, "ImageWidth");
        u("ThumbnailOrientation", 5, "Orientation");
        u("ThumbnailImageLength", 5, "ImageLength");
        u("ThumbnailImageWidth", 5, "ImageWidth");
        u("Orientation", 4, "ThumbnailOrientation");
        u("ImageLength", 4, "ThumbnailImageLength");
        u("ImageWidth", 4, "ThumbnailImageWidth");
    }
}
