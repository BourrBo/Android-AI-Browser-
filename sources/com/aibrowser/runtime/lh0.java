package com.aibrowser.runtime;

import android.graphics.Path;
import android.util.Log;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class lh0 implements tb2 {
    public final HashMap a = new HashMap();
    public final q94 b;
    public final String c;

    public lh0(q94 q94Var) {
        this.b = q94Var;
        this.c = q94Var.o();
    }

    @Override // com.aibrowser.runtime.tb2
    public final Path a(int i) {
        q94 q94Var = this.b;
        Integer numValueOf = Integer.valueOf(i);
        HashMap map = this.a;
        Path path = (Path) map.get(numValueOf);
        if (path != null) {
            return path;
        }
        try {
            e42 e42Var = q94Var.u;
            int i2 = q94Var.i(i);
            pi6 pi6VarV = q94Var.v(i2);
            boolean zM = false;
            if (pi6VarV != null) {
                if (pi6VarV.o != 0) {
                    zM = true;
                }
            } else if (!q94Var.v || !(e42Var instanceof hh0)) {
                zM = e42Var.m(q94Var.u(i));
            } else if (((hh0) e42Var).c(i2).o != 0) {
                zM = true;
            }
            if (!zM) {
                Log.w("PdfBox-Android", "No glyph for " + i + " (CID " + String.format("%04x", Integer.valueOf(q94Var.k.t.i(i))) + ") in font " + this.c);
            }
            Path pathG = q94Var.g(i);
            map.put(Integer.valueOf(i), pathG);
            return pathG;
        } catch (IOException e) {
            Log.e("PdfBox-Android", "Glyph rendering failed", e);
            return new Path();
        }
    }
}
