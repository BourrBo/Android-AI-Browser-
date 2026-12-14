package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class m1 {
    public static final m1 b;
    public static final m1 c;
    public final Throwable a;

    static {
        if (s1.n) {
            c = null;
            b = null;
        } else {
            c = new m1(null, false);
            b = new m1(null, true);
        }
    }

    public m1(Throwable th, boolean z) {
        this.a = th;
    }
}
