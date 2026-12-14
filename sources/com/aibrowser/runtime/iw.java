package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class iw extends ao2 {
    public static volatile iw d;
    public static final hw e = new hw((byte) 0);
    public final ob1 c = new ob1();

    public static iw G() {
        if (d != null) {
            return d;
        }
        synchronized (iw.class) {
            try {
                if (d == null) {
                    d = new iw();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return d;
    }
}
