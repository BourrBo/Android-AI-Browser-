package com.aibrowser.runtime;

import android.util.Log;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xh0 extends th0 implements Closeable {
    public vh0 o;
    public final sd5 r;
    public long s;
    public float k = 1.4f;
    public final HashMap l = new HashMap();
    public final HashMap m = new HashMap();
    public final ArrayList n = new ArrayList();
    public final boolean p = true;
    public boolean q = false;

    public xh0(sd5 sd5Var) {
        this.r = sd5Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.q) {
            return;
        }
        Iterator it = new ArrayList(this.l.values()).iterator();
        IOException iOExceptionA = null;
        while (it.hasNext()) {
            th0 th0Var = ((fi0) it.next()).k;
            if (th0Var instanceof ki0) {
                iOExceptionA = wk8.a((ki0) th0Var, "COSStream", iOExceptionA);
            }
        }
        Iterator it2 = this.n.iterator();
        while (it2.hasNext()) {
            iOExceptionA = wk8.a((ki0) it2.next(), "COSStream", iOExceptionA);
        }
        sd5 sd5Var = this.r;
        if (sd5Var != null) {
            iOExceptionA = wk8.a(sd5Var, "ScratchFile", iOExceptionA);
        }
        this.q = true;
        if (iOExceptionA != null) {
            throw iOExceptionA;
        }
    }

    public final fi0 f0(gi0 gi0Var) {
        HashMap map = this.l;
        fi0 fi0Var = gi0Var != null ? (fi0) map.get(gi0Var) : null;
        if (fi0Var == null) {
            fi0Var = new fi0(null);
            if (gi0Var != null) {
                fi0Var.l = gi0Var.k;
                fi0Var.m = gi0Var.l;
                map.put(gi0Var, fi0Var);
            }
        }
        return fi0Var;
    }

    public final void finalize() throws IOException {
        if (this.q) {
            return;
        }
        if (this.p) {
            Log.w("PdfBox-Android", "Warning: You did not close a PDF Document");
        }
        close();
    }
}
