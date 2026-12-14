package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ix0 {
    public static final b54 a = new b54("provider");
    public static final b54 b = new b54("provider");
    public static final b54 c = new b54("compositionLocalMap");
    public static final b54 d = new b54("providers");
    public static final b54 e = new b54("reference");

    public static final void a(String str) {
        throw new pw0(ps4.l("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    public static final Void b(String str) {
        throw new pw0(ps4.l("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }
}
