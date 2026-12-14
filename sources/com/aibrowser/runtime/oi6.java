package com.aibrowser.runtime;

import android.graphics.Path;
import android.util.Log;
import java.io.IOException;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class oi6 implements tb2 {
    public final HashMap a = new HashMap();
    public final dd4 b;

    public oi6(dd4 dd4Var) {
        this.b = dd4Var;
    }

    @Override // com.aibrowser.runtime.tb2
    public final Path a(int i) {
        String strConcat;
        dd4 dd4Var = this.b;
        Integer numValueOf = Integer.valueOf(i);
        HashMap map = this.a;
        Path path = (Path) map.get(numValueOf);
        if (path != null) {
            return path;
        }
        try {
            String strF = dd4Var.t.f(i);
            if (!dd4Var.J(strF)) {
                Log.w("PdfBox-Android", "No glyph for code " + i + " (" + strF + ") in font " + dd4Var.getName());
                if (i == 10 && dd4Var.y()) {
                    Path path2 = new Path();
                    map.put(Integer.valueOf(i), path2);
                    return path2;
                }
                String strD = dd4Var.u.d(strF);
                if (strD != null && strD.length() == 1) {
                    String upperCase = Integer.toString(strD.codePointAt(0), 16).toUpperCase(Locale.US);
                    int length = upperCase.length();
                    if (length == 1) {
                        strConcat = "uni000".concat(upperCase);
                    } else if (length != 2) {
                        strConcat = length != 3 ? "uni".concat(upperCase) : "uni0".concat(upperCase);
                    } else {
                        strConcat = "uni00".concat(upperCase);
                    }
                    if (dd4Var.J(strConcat)) {
                        strF = strConcat;
                    }
                }
            }
            Path pathH = dd4Var.H(strF);
            return pathH == null ? dd4Var.H(".notdef") : pathH;
        } catch (IOException e) {
            Log.e("PdfBox-Android", "Glyph rendering failed", e);
            return new Path();
        }
    }
}
