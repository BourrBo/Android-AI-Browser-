package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i56 {
    public final String a;
    public final boolean b;
    public o56 c;
    public long d;

    public i56(String str, boolean z) {
        str.getClass();
        this.a = str;
        this.b = z;
        this.d = -1L;
    }

    public final long a() {
        return this.d;
    }

    public final o56 b() {
        return this.c;
    }

    public abstract long c();

    public final void d() {
        this.d = -1L;
    }

    public final String toString() {
        return this.a;
    }
}
