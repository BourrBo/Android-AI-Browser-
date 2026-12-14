package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i75 {
    public static final zn1 a = new zn1(new ol3((byte) 9), (byte) 0);
    public static final k75 b;
    public static final k75 c;

    static {
        long j = ps0.g;
        b = new k75(true, Float.NaN, j);
        c = new k75(false, Float.NaN, j);
    }

    public static k75 a(boolean z, float f, int i) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            f = Float.NaN;
        }
        long j = ps0.g;
        if (vk1.b(f, Float.NaN) && pl6.a(j, j)) {
            return z ? b : c;
        }
        return new k75(z, f, j);
    }
}
