package com.aibrowser.runtime;

import android.util.Log;
import java.io.Closeable;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ga4 implements Closeable {
    public static final /* synthetic */ int q = 0;
    public final xh0 k;
    public ha4 l;
    public final ty4 m;
    public final HashSet n = new HashSet();
    public final HashSet o = new HashSet();
    public final lc p = new lc((byte) 6);

    static {
        ea4.l.h(new float[]{1.0f, 1.0f, 1.0f, 1.0f});
        try {
            ei0.g0(sb4.R0);
            ei0.g0("1");
        } catch (IOException unused) {
        }
    }

    public ga4(xh0 xh0Var, qy4 qy4Var) {
        this.k = xh0Var;
        this.m = qy4Var;
    }

    public final ha4 a() {
        ha4 ha4Var = this.l;
        if (ha4Var != null) {
            return ha4Var;
        }
        th0 th0VarL0 = this.k.o.l0(ci0.o4);
        if (th0VarL0 instanceof vh0) {
            ha4 ha4Var2 = new ha4((vh0) th0VarL0, this);
            this.l = ha4Var2;
            return ha4Var2;
        }
        ha4 ha4Var3 = new ha4(this);
        this.l = ha4Var3;
        return ha4Var3;
    }

    public final float b() {
        float f;
        float f2 = this.k.k;
        if (f2 < 1.4f) {
            return f2;
        }
        String strU0 = a().k.u0(ci0.h5);
        if (strU0 != null) {
            try {
                f = Float.parseFloat(strU0);
            } catch (NumberFormatException e) {
                Log.e("PdfBox-Android", "Can't extract the version number of the document catalog.", e);
                f = -1.0f;
            }
        } else {
            f = -1.0f;
        }
        return Math.max(f, f2);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        xh0 xh0Var = this.k;
        if (xh0Var.q) {
            return;
        }
        IOException iOExceptionA = wk8.a(xh0Var, "COSDocument", null);
        ty4 ty4Var = this.m;
        if (ty4Var != null) {
            iOExceptionA = wk8.a(ty4Var, "RandomAccessRead pdfSource", iOExceptionA);
        }
        Iterator it = this.o.iterator();
        while (it.hasNext()) {
            iOExceptionA = wk8.a((ci6) it.next(), "TrueTypeFont", iOExceptionA);
        }
        if (iOExceptionA != null) {
            throw iOExceptionA;
        }
    }
}
