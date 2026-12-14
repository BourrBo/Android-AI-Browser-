package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/aibrowser/runtime/z24;", "Lcom/aibrowser/runtime/gs6;", "offline-pages"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class z24 extends gs6 {
    public final oz5 b;
    public final mz4 c;
    public final xy5 d = rl3.m(new a34(3));

    public z24(ln3 ln3Var, oz5 oz5Var) {
        this.b = oz5Var;
        this.c = qp2.i0(new k85(fj8.a(((m24) ln3Var.l).a, new String[]{"offline_pages"}, new ov3((byte) 10)), (byte) 0), b91.D(this), new qy5(5000L, Long.MAX_VALUE), lq1.k);
    }
}
