package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class tm5 {
    public final String a;
    public final o82 b;
    public final boolean c;

    public /* synthetic */ tm5(String str) {
        this(str, new qc5((byte) 17));
    }

    public final String toString() {
        return ps4.k("AccessibilityKey: ", this.a);
    }

    public tm5(String str, o82 o82Var) {
        this.a = str;
        this.b = o82Var;
    }

    public tm5(int i, String str) {
        this(str);
        this.c = true;
    }

    public tm5(String str, boolean z, o82 o82Var) {
        this(str, o82Var);
        this.c = z;
    }
}
