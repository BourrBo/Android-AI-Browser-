package com.aibrowser.runtime;

import android.util.Log;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vb2 {
    public static final vb2 d = b(4281, "glyphlist.txt");
    public static final vb2 e = b(201, "zapfdingbats.txt");
    public final HashMap a;
    public final HashMap b;
    public final ConcurrentHashMap c = new ConcurrentHashMap();

    static {
        try {
            if (System.getProperty("glyphlist_ext") == null) {
            } else {
                throw new UnsupportedOperationException("glyphlist_ext is no longer supported, use GlyphList.DEFAULT.addGlyphs(Properties) instead");
            }
        } catch (SecurityException unused) {
        }
    }

    public vb2(vb2 vb2Var, InputStream inputStream) throws IOException {
        this.a = new HashMap(vb2Var.a);
        this.b = new HashMap(vb2Var.b);
        c(inputStream);
    }

    public static vb2 b(int i, String str) {
        String strConcat = "com/tom_roush/pdfbox/resources/glyphlist/".concat(str);
        try {
            try {
                InputStream inputStreamA = pp2.b() ? pp2.a(strConcat) : vb2.class.getResourceAsStream("/".concat(strConcat));
                if (inputStreamA != null) {
                    vb2 vb2Var = new vb2(inputStreamA, i);
                    wk8.b(inputStreamA);
                    return vb2Var;
                }
                throw new IOException("GlyphList '" + strConcat + "' not found");
            } catch (IOException e2) {
                throw new RuntimeException(e2);
            }
        } catch (Throwable th) {
            wk8.b(null);
            throw th;
        }
    }

    public final String a(int i) {
        String str = (String) this.b.get(new String(new int[]{i}, 0, 1));
        return str == null ? ".notdef" : str;
    }

    public final void c(InputStream inputStream) throws IOException {
        HashMap map = this.b;
        HashMap map2 = this.a;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "ISO-8859-1"));
        while (bufferedReader.ready()) {
            try {
                String line = bufferedReader.readLine();
                if (line != null && !line.startsWith("#")) {
                    String[] strArrSplit = line.split(";");
                    if (strArrSplit.length < 2) {
                        throw new IOException("Invalid glyph list entry: " + line);
                    }
                    String str = strArrSplit[0];
                    String[] strArrSplit2 = strArrSplit[1].split(" ");
                    if (map2.containsKey(str)) {
                        Log.w("PdfBox-Android", "duplicate value for " + str + " -> " + strArrSplit[1] + " " + ((String) map2.get(str)));
                    }
                    int length = strArrSplit2.length;
                    int[] iArr = new int[length];
                    int length2 = strArrSplit2.length;
                    int i = 0;
                    int i2 = 0;
                    while (i < length2) {
                        iArr[i2] = Integer.parseInt(strArrSplit2[i], 16);
                        i++;
                        i2++;
                    }
                    String str2 = new String(iArr, 0, length);
                    map2.put(str, str2);
                    boolean z = zu6.n.l.containsKey(str) || vj3.n.l.containsKey(str) || tj3.n.l.containsKey(str) || l36.n.l.containsKey(str) || cz6.n.l.containsKey(str);
                    if (!map.containsKey(str2) || z) {
                        map.put(str2, str);
                    }
                }
            } catch (Throwable th) {
                bufferedReader.close();
                throw th;
            }
        }
        bufferedReader.close();
    }

    public final String d(String str) {
        String str2 = (String) this.a.get(str);
        if (str2 != null) {
            return str2;
        }
        ConcurrentHashMap concurrentHashMap = this.c;
        String strValueOf = (String) concurrentHashMap.get(str);
        if (strValueOf == null) {
            if (str.indexOf(46) > 0) {
                strValueOf = d(str.substring(0, str.indexOf(46)));
            } else if (str.startsWith("uni") && str.length() == 7) {
                int length = str.length();
                StringBuilder sb = new StringBuilder();
                int i = 3;
                while (true) {
                    int i2 = i + 4;
                    if (i2 > length) {
                        break;
                    }
                    try {
                        int i3 = Integer.parseInt(str.substring(i, i2), 16);
                        if (i3 <= 55295 || i3 >= 57344) {
                            sb.append((char) i3);
                        } else {
                            Log.w("PdfBox-Android", "Unicode character name with disallowed code area: " + str);
                        }
                        i = i2;
                    } catch (NumberFormatException unused) {
                        Log.w("PdfBox-Android", "Not a number in Unicode character name: ".concat(str));
                    }
                    Log.w("PdfBox-Android", "Not a number in Unicode character name: ".concat(str));
                }
                strValueOf = sb.toString();
            } else if (str.startsWith("u") && str.length() == 5) {
                try {
                    int i4 = Integer.parseInt(str.substring(1), 16);
                    if (i4 <= 55295 || i4 >= 57344) {
                        strValueOf = String.valueOf((char) i4);
                    } else {
                        Log.w("PdfBox-Android", "Unicode character name with disallowed code area: ".concat(str));
                    }
                } catch (NumberFormatException unused2) {
                    Log.w("PdfBox-Android", "Not a number in Unicode character name: ".concat(str));
                }
            }
            if (strValueOf != null) {
                concurrentHashMap.put(str, strValueOf);
            }
        }
        return strValueOf;
    }

    public vb2(InputStream inputStream, int i) throws IOException {
        this.a = new HashMap(i);
        this.b = new HashMap(i);
        c(inputStream);
    }
}
