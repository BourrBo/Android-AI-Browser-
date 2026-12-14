package com.aibrowser.runtime;

import android.graphics.Path;
import android.util.Log;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class z36 implements tb2 {
    public final ya4 a;
    public final ci6 b;
    public ee4 c;
    public final float d;
    public final boolean e;
    public final HashMap f = new HashMap();
    public final boolean g;

    public z36(ci6 ci6Var, ya4 ya4Var, boolean z) {
        int i;
        this.d = 1.0f;
        this.a = ya4Var;
        this.b = ci6Var;
        this.g = z;
        ee2 ee2VarB = ci6Var.b();
        if (ee2VarB == null || (i = ee2VarB.f) == 1000) {
            return;
        }
        this.d = 1000.0f / i;
        this.e = true;
    }

    @Override // com.aibrowser.runtime.tb2
    public final Path a(int i) {
        boolean z = this.g;
        ya4 ya4Var = this.a;
        int iK = z ? ((wd4) ya4Var).t.k(i) : ((vd4) ya4Var).M(i);
        if (iK == 0 && !z && i == 10 && ya4Var.y()) {
            StringBuilder sbP = ps4.p("No glyph for code ", i, " in font ");
            sbP.append(ya4Var.getName());
            Log.w("PdfBox-Android", sbP.toString());
            return new Path();
        }
        Path path = (Path) this.f.get(Integer.valueOf(iK));
        if (path == null) {
            if (iK == 0 || iK >= ((ul3) this.b.D("maxp")).f) {
                if (z) {
                    Log.w("PdfBox-Android", "No glyph for code " + i + " (CID " + String.format("%04x", Integer.valueOf(((wd4) ya4Var).t.i(i))) + ") in font " + ya4Var.getName());
                } else {
                    StringBuilder sbP2 = ps4.p("No glyph for ", i, " in font ");
                    sbP2.append(ya4Var.getName());
                    Log.w("PdfBox-Android", sbP2.toString());
                }
            }
            Path pathG = this.c.g(i);
            if (iK == 0 && !ya4Var.h() && !ya4Var.y()) {
                pathG = null;
            }
            path = pathG;
            if (path == null) {
                path = new Path();
            } else if (this.e) {
                double d = this.d;
                path.transform(g6.d(d, d).g());
            }
        }
        return new Path(path);
    }
}
