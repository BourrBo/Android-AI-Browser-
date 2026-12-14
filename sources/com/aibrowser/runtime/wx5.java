package com.aibrowser.runtime;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class wx5 {
    public static final HashMap a = new HashMap(38);
    public static final HashMap b = new HashMap(14);

    static {
        c("Courier-Bold");
        c("Courier-BoldOblique");
        c("Courier");
        c("Courier-Oblique");
        c("Helvetica");
        c("Helvetica-Bold");
        c("Helvetica-BoldOblique");
        c("Helvetica-Oblique");
        c("Symbol");
        c("Times-Bold");
        c("Times-BoldItalic");
        c("Times-Italic");
        c("Times-Roman");
        c("ZapfDingbats");
        d("CourierCourierNew", "Courier");
        d("CourierNew", "Courier");
        d("CourierNew,Italic", "Courier-Oblique");
        d("CourierNew,Bold", "Courier-Bold");
        d("CourierNew,BoldItalic", "Courier-BoldOblique");
        d("Arial", "Helvetica");
        d("Arial,Italic", "Helvetica-Oblique");
        d("Arial,Bold", "Helvetica-Bold");
        d("Arial,BoldItalic", "Helvetica-BoldOblique");
        d("TimesNewRoman", "Times-Roman");
        d("TimesNewRoman,Italic", "Times-Italic");
        d("TimesNewRoman,Bold", "Times-Bold");
        d("TimesNewRoman,BoldItalic", "Times-BoldItalic");
        d("Symbol,Italic", "Symbol");
        d("Symbol,Bold", "Symbol");
        d("Symbol,BoldItalic", "Symbol");
        d("Times", "Times-Roman");
        d("Times,Italic", "Times-Italic");
        d("Times,Bold", "Times-Bold");
        d("Times,BoldItalic", "Times-BoldItalic");
        d("ArialMT", "Helvetica");
        d("Arial-ItalicMT", "Helvetica-Oblique");
        d("Arial-BoldMT", "Helvetica-Bold");
        d("Arial-BoldItalicMT", "Helvetica-BoldOblique");
    }

    public static r42 a(String str) {
        String str2 = (String) a.get(str);
        if (str2 == null) {
            return null;
        }
        HashMap map = b;
        if (map.get(str2) == null) {
            synchronized (map) {
                if (map.get(str2) == null) {
                    try {
                        b(str2);
                    } catch (IOException e) {
                        throw new IllegalArgumentException(e);
                    }
                }
            }
        }
        return (r42) map.get(str2);
    }

    public static void b(String str) throws IOException {
        String strL = ps4.l("com/tom_roush/pdfbox/resources/afm/", str, ".afm");
        InputStream inputStreamA = pp2.b() ? pp2.a(strL) : yd4.class.getResourceAsStream("/".concat(strL));
        if (inputStreamA == null) {
            lw.u(ps4.l("resource '", strL, "' not found"));
            return;
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStreamA);
        try {
            b.put(str, new sj3(bufferedInputStream, (byte) 1).v());
        } finally {
            bufferedInputStream.close();
        }
    }

    public static void c(String str) {
        a.put(str, str);
    }

    public static void d(String str, String str2) {
        a.put(str, str2);
    }
}
