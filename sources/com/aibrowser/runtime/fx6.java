package com.aibrowser.runtime;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class fx6 extends x26 implements o82 {
    public md0 k;
    public byte l;
    public /* synthetic */ Object m;
    public final /* synthetic */ ContentResolver n;
    public final /* synthetic */ Uri o;
    public final /* synthetic */ gx6 p;
    public final /* synthetic */ rd0 q;
    public final /* synthetic */ Context r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fx6(ContentResolver contentResolver, Uri uri, gx6 gx6Var, rd0 rd0Var, Context context, g11 g11Var) {
        super(2, g11Var);
        this.n = contentResolver;
        this.o = uri;
        this.p = gx6Var;
        this.q = rd0Var;
        this.r = context;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        fx6 fx6Var = new fx6(this.n, this.o, this.p, this.q, this.r, g11Var);
        fx6Var.m = obj;
        return fx6Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((fx6) create((f12) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004f  */
    /* JADX WARN: Code duplicated, block: B:21:0x0050  */
    /* JADX WARN: Code duplicated, block: B:24:0x005c A[Catch: all -> 0x001c, TRY_LEAVE, TryCatch #0 {all -> 0x001c, blocks: (B:7:0x0016, B:18:0x0043, B:22:0x0054, B:24:0x005c, B:14:0x002b, B:17:0x003c), top: B:31:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0081  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007e, code lost:
    
        if (r6.d(r7, r10) == r5) goto L26;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007e -> B:8:0x0019). Please report as a decompilation issue!!! */
    @Override // com.aibrowser.runtime.s10
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            byte r0 = r10.l
            r1 = 2
            r2 = 1
            com.aibrowser.runtime.gx6 r3 = r10.p
            android.content.ContentResolver r4 = r10.n
            com.aibrowser.runtime.e31 r5 = com.aibrowser.runtime.e31.k
            if (r0 == 0) goto L2f
            if (r0 == r2) goto L25
            if (r0 != r1) goto L1e
            com.aibrowser.runtime.md0 r0 = r10.k
            java.lang.Object r6 = r10.m
            com.aibrowser.runtime.f12 r6 = (com.aibrowser.runtime.f12) r6
            com.aibrowser.runtime.et2.M(r11)     // Catch: java.lang.Throwable -> L1c
        L19:
            r11 = r6
            r6 = r0
            goto L43
        L1c:
            r10 = move-exception
            goto L87
        L1e:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r10)
            r10 = 0
            return r10
        L25:
            com.aibrowser.runtime.md0 r0 = r10.k
            java.lang.Object r6 = r10.m
            com.aibrowser.runtime.f12 r6 = (com.aibrowser.runtime.f12) r6
            com.aibrowser.runtime.et2.M(r11)     // Catch: java.lang.Throwable -> L1c
            goto L54
        L2f:
            com.aibrowser.runtime.et2.M(r11)
            java.lang.Object r11 = r10.m
            com.aibrowser.runtime.f12 r11 = (com.aibrowser.runtime.f12) r11
            android.net.Uri r0 = r10.o
            r6 = 0
            r4.registerContentObserver(r0, r6, r3)
            com.aibrowser.runtime.rd0 r0 = r10.q     // Catch: java.lang.Throwable -> L1c
            com.aibrowser.runtime.md0 r6 = new com.aibrowser.runtime.md0     // Catch: java.lang.Throwable -> L1c
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L1c
        L43:
            r10.m = r11     // Catch: java.lang.Throwable -> L1c
            r10.k = r6     // Catch: java.lang.Throwable -> L1c
            r10.l = r2     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r0 = r6.b(r10)     // Catch: java.lang.Throwable -> L1c
            if (r0 != r5) goto L50
            goto L80
        L50:
            r9 = r6
            r6 = r11
            r11 = r0
            r0 = r9
        L54:
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Throwable -> L1c
            boolean r11 = r11.booleanValue()     // Catch: java.lang.Throwable -> L1c
            if (r11 == 0) goto L81
            r0.c()     // Catch: java.lang.Throwable -> L1c
            android.content.Context r11 = r10.r     // Catch: java.lang.Throwable -> L1c
            com.aibrowser.runtime.du3 r7 = com.aibrowser.runtime.hx6.a     // Catch: java.lang.Throwable -> L1c
            android.content.ContentResolver r11 = r11.getContentResolver()     // Catch: java.lang.Throwable -> L1c
            java.lang.String r7 = "animator_duration_scale"
            r8 = 1065353216(0x3f800000, float:1.0)
            float r11 = android.provider.Settings.Global.getFloat(r11, r7, r8)     // Catch: java.lang.Throwable -> L1c
            java.lang.Float r7 = new java.lang.Float     // Catch: java.lang.Throwable -> L1c
            r7.<init>(r11)     // Catch: java.lang.Throwable -> L1c
            r10.m = r6     // Catch: java.lang.Throwable -> L1c
            r10.k = r0     // Catch: java.lang.Throwable -> L1c
            r10.l = r1     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r11 = r6.d(r7, r10)     // Catch: java.lang.Throwable -> L1c
            if (r11 != r5) goto L19
        L80:
            return r5
        L81:
            r4.unregisterContentObserver(r3)
            com.aibrowser.runtime.nm6 r10 = com.aibrowser.runtime.nm6.a
            return r10
        L87:
            r4.unregisterContentObserver(r3)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.fx6.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
