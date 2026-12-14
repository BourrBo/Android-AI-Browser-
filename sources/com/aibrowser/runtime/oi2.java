package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class oi2 {
    public final int a;

    public /* synthetic */ oi2(int i) {
        this.a = i;
    }

    public static final /* synthetic */ oi2 a(int i) {
        return new oi2(i);
    }

    public static boolean b(int i, Object obj) {
        return (obj instanceof oi2) && i == ((oi2) obj).a;
    }

    public static final boolean c(int i) {
        return i == 0;
    }

    public final /* synthetic */ int d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        return b(this.a, obj);
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        int i = this.a;
        if (i == 0) {
            return "Argb8888";
        }
        if (i == 1) {
            return "Alpha8";
        }
        if (i == 2) {
            return "Rgb565";
        }
        if (i == 3) {
            return "F16";
        }
        return i == 4 ? "Gpu" : "Unknown";
    }
}
