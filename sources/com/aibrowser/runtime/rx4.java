package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class rx4 {
    public final ox4 a;
    public final boolean b;
    public final yv5 c;
    public final k82 d;
    public final boolean e;
    public final Object f;
    public boolean g = true;

    public rx4(ox4 ox4Var, Object obj, boolean z, yv5 yv5Var, k82 k82Var, boolean z2) {
        this.a = ox4Var;
        this.b = z;
        this.c = yv5Var;
        this.d = k82Var;
        this.e = z2;
        this.f = obj;
    }

    public final Object a() {
        if (this.b) {
            return null;
        }
        Object obj = this.f;
        if (obj != null) {
            return obj;
        }
        ix0.b("Unexpected form of a provided value");
        lw.m();
        return null;
    }
}
