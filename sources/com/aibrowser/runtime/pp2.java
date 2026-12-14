package com.aibrowser.runtime;

import android.content.res.AssetManager;
import android.util.Log;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class pp2 {
    public static final al6 a = al6.q;
    public static AssetManager b;

    public static InputStream a(String str) {
        if (b == null) {
            Log.e("PdfBox-Android", "PDFBoxResourceLoader is not initialized, call PDFBoxResourceLoader.init() before use");
        }
        return b.open(str);
    }

    public static boolean b() {
        return b != null;
    }
}
