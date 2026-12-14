package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bn5 {
    public static final nv5 b;
    public static final nv5 c;
    public static final nv5 d;
    public static final nv5 e;
    public static final int a = et2.L(100, "kotlinx.coroutines.semaphore.maxSpinCycles", 12);
    public static final int f = et2.L(16, "kotlinx.coroutines.semaphore.segmentSize", 12);

    static {
        byte b2 = 6;
        b = new nv5("PERMIT", b2);
        c = new nv5("TAKEN", b2);
        d = new nv5("BROKEN", b2);
        e = new nv5("CANCELLED", b2);
    }
}
