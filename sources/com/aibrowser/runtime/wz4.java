package com.aibrowser.runtime;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wz4 {
    public final Context a;
    public final wi2 b;
    public final o36 c;
    public final o36 d;
    public final o36 e;
    public final gv0 f;

    public wz4(Context context, wi2 wi2Var, o36 o36Var, o36 o36Var2, o36 o36Var3, gv0 gv0Var) {
        this.a = context;
        this.b = wi2Var;
        this.c = o36Var;
        this.d = o36Var2;
        this.e = o36Var3;
        this.f = gv0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof wz4) {
            wz4 wz4Var = (wz4) obj;
            return qp2.o(this.a, wz4Var.a) && this.b.equals(wz4Var.b) && this.c == wz4Var.c && this.d == wz4Var.d && this.e == wz4Var.e && this.f == wz4Var.f;
        }
        return false;
    }

    public final int hashCode() {
        return (this.f.hashCode() + ((bv1.k.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
    }

    public final String toString() {
        return "Options(application=" + this.a + ", defaults=" + this.b + ", mainCoroutineContextLazy=" + this.c + ", memoryCacheLazy=" + this.d + ", diskCacheLazy=" + this.e + ", eventListenerFactory=" + bv1.k + ", componentRegistry=" + this.f + ", logger=null)";
    }
}
