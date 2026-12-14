package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/zp5;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/j50;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class zp5 extends sq3 {
    public final bq5 k;
    public final boolean l;
    public final long m;
    public final long n;

    public zp5(bq5 bq5Var, boolean z, long j, long j2) {
        this.k = bq5Var;
        this.l = z;
        this.m = j;
        this.n = j2;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        return new j50(new cl5(this, (byte) 1));
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        qz3 qz3Var;
        j50 j50Var = (j50) kq3Var;
        cl5 cl5Var = new cl5(this, (byte) 1);
        j50Var.y = cl5Var;
        if (j50Var.k.x && (qz3Var = t60.O(j50Var, 2).F) != null) {
            qz3Var.y1(cl5Var, true);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zp5)) {
            return false;
        }
        zp5 zp5Var = (zp5) obj;
        if (!vk1.b(3.0f, 3.0f) || !qp2.o(this.k, zp5Var.k) || this.l != zp5Var.l) {
            return false;
        }
        long j = zp5Var.m;
        int i = ps0.h;
        return pl6.a(this.m, j) && pl6.a(this.n, zp5Var.n);
    }

    public final int hashCode() {
        int iF = gt2.f((this.k.hashCode() + (Float.hashCode(3.0f) * 31)) * 31, 31, this.l);
        int i = ps0.h;
        return Long.hashCode(this.n) + gt2.g(this.m, iF, 31);
    }

    public final String toString() {
        String strC = vk1.c(3.0f);
        String strH = ps0.h(this.m);
        String strH2 = ps0.h(this.n);
        StringBuilder sb = new StringBuilder("ShadowGraphicsLayerElement(elevation=");
        sb.append(strC);
        sb.append(", shape=");
        sb.append(this.k);
        sb.append(", clip=");
        sb.append(this.l);
        sb.append(", ambientColor=");
        sb.append(strH);
        sb.append(", spotColor=");
        return ps4.n(sb, strH2, ")");
    }
}
