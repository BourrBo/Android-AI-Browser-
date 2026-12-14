package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rn6 {
    public static final pm f = new pm(0.0f);
    public final hq6 a;
    public long b = Long.MIN_VALUE;
    public pm c = f;
    public boolean d;
    public float e;

    public rn6(qx5 qx5Var) {
        this.a = qx5Var.a(t60.M);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007d A[Catch: all -> 0x003a, PHI: r0 r2 r3 r13
  0x007d: PHI (r0v16 com.aibrowser.runtime.k82) = (r0v9 com.aibrowser.runtime.k82), (r0v17 com.aibrowser.runtime.k82) binds: [B:29:0x0075, B:37:0x00ac] A[DONT_GENERATE, DONT_INLINE]
  0x007d: PHI (r2v5 com.aibrowser.runtime.z72) = (r2v3 com.aibrowser.runtime.z72), (r2v6 com.aibrowser.runtime.z72) binds: [B:29:0x0075, B:37:0x00ac] A[DONT_GENERATE, DONT_INLINE]
  0x007d: PHI (r3v4 com.aibrowser.runtime.qn6) = (r3v2 com.aibrowser.runtime.qn6), (r3v5 com.aibrowser.runtime.qn6) binds: [B:29:0x0075, B:37:0x00ac] A[DONT_GENERATE, DONT_INLINE]
  0x007d: PHI (r13v1 float) = (r13v0 float), (r13v2 float) binds: [B:29:0x0075, B:37:0x00ac] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #0 {all -> 0x003a, blocks: (B:13:0x0035, B:44:0x00d5, B:20:0x004b, B:36:0x00a7, B:30:0x007d, B:33:0x008b, B:38:0x00ae, B:41:0x00b9), top: B:49:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:32:0x008a  */
    /* JADX WARN: Code duplicated, block: B:33:0x008b A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:13:0x0035, B:44:0x00d5, B:20:0x004b, B:36:0x00a7, B:30:0x007d, B:33:0x008b, B:38:0x00ae, B:41:0x00b9), top: B:49:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a7 A[Catch: all -> 0x003a, PHI: r0 r2 r3 r13
  0x00a7: PHI (r0v17 com.aibrowser.runtime.k82) = (r0v16 com.aibrowser.runtime.k82), (r0v20 com.aibrowser.runtime.k82) binds: [B:34:0x00a4, B:21:0x004e] A[DONT_GENERATE, DONT_INLINE]
  0x00a7: PHI (r2v6 com.aibrowser.runtime.z72) = (r2v5 com.aibrowser.runtime.z72), (r2v8 com.aibrowser.runtime.z72) binds: [B:34:0x00a4, B:21:0x004e] A[DONT_GENERATE, DONT_INLINE]
  0x00a7: PHI (r3v5 com.aibrowser.runtime.qn6) = (r3v4 com.aibrowser.runtime.qn6), (r3v7 com.aibrowser.runtime.qn6) binds: [B:34:0x00a4, B:21:0x004e] A[DONT_GENERATE, DONT_INLINE]
  0x00a7: PHI (r13v2 float) = (r13v1 float), (r13v4 float) binds: [B:34:0x00a4, B:21:0x004e] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x003a, blocks: (B:13:0x0035, B:44:0x00d5, B:20:0x004b, B:36:0x00a7, B:30:0x007d, B:33:0x008b, B:38:0x00ae, B:41:0x00b9), top: B:49:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ae A[Catch: all -> 0x003a, PHI: r0 r2 r3
  0x00ae: PHI (r0v12 com.aibrowser.runtime.k82) = (r0v16 com.aibrowser.runtime.k82), (r0v17 com.aibrowser.runtime.k82) binds: [B:32:0x008a, B:37:0x00ac] A[DONT_GENERATE, DONT_INLINE]
  0x00ae: PHI (r2v4 com.aibrowser.runtime.z72) = (r2v5 com.aibrowser.runtime.z72), (r2v6 com.aibrowser.runtime.z72) binds: [B:32:0x008a, B:37:0x00ac] A[DONT_GENERATE, DONT_INLINE]
  0x00ae: PHI (r3v3 com.aibrowser.runtime.qn6) = (r3v4 com.aibrowser.runtime.qn6), (r3v5 com.aibrowser.runtime.qn6) binds: [B:32:0x008a, B:37:0x00ac] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x003a, blocks: (B:13:0x0035, B:44:0x00d5, B:20:0x004b, B:36:0x00a7, B:30:0x007d, B:33:0x008b, B:38:0x00ae, B:41:0x00b9), top: B:49:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b9 A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:13:0x0035, B:44:0x00d5, B:20:0x004b, B:36:0x00a7, B:30:0x007d, B:33:0x008b, B:38:0x00ae, B:41:0x00b9), top: B:49:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00a4 -> B:36:0x00a7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(com.aibrowser.runtime.p6 r17, com.aibrowser.runtime.f30 r18, com.aibrowser.runtime.h11 r19) {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.rn6.a(com.aibrowser.runtime.p6, com.aibrowser.runtime.f30, com.aibrowser.runtime.h11):java.lang.Object");
    }
}
