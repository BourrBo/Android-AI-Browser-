package com.aibrowser.runtime;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class eh2 implements z72 {
    public final /* synthetic */ lh2 k;
    public final /* synthetic */ long l;

    public /* synthetic */ eh2(lh2 lh2Var, long j) {
        this.k = lh2Var;
        this.l = j;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        boolean z;
        lh2 lh2Var = this.k;
        long j = this.l;
        synchronized (lh2Var) {
            long j2 = lh2Var.w;
            long j3 = lh2Var.v;
            if (j2 < j3) {
                z = true;
            } else {
                lh2Var.v = j3 + 1;
                z = false;
            }
        }
        if (z) {
            ju1 ju1Var = ju1.PROTOCOL_ERROR;
            lh2Var.a(ju1Var, ju1Var, null);
            j = -1;
        } else {
            try {
                lh2Var.H.t(1, 0, false);
            } catch (IOException e) {
                ju1 ju1Var2 = ju1.PROTOCOL_ERROR;
                lh2Var.a(ju1Var2, ju1Var2, e);
            }
        }
        return Long.valueOf(j);
    }
}
