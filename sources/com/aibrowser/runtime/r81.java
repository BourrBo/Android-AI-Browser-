package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@tn5(with = s81.class)
public abstract class r81 {
    public static final i81 Companion = new i81();
    public static final m81 a;

    static {
        new q81(1L).b(1000).b(1000).b(1000).b(60).b(60);
        a = new m81(1);
        new m81(Math.multiplyExact(1, 7));
        new o81(1);
        new o81(Math.multiplyExact(1, 3));
        int iMultiplyExact = Math.multiplyExact(1, 12);
        new o81(iMultiplyExact);
        new o81(Math.multiplyExact(iMultiplyExact, 100));
    }

    public static String a(int i, String str) {
        if (i == 1) {
            return str;
        }
        return i + '-' + str;
    }
}
