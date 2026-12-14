package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/p01;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/q01;", "io.coil-kt.coil3_coil-compose-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class p01 extends sq3 {
    public final yi2 k;
    public final zz4 l;
    public final ux m;
    public final k82 n;
    public final bb o;
    public final s01 p;
    public final fy q;
    public final String r;

    public p01(yi2 yi2Var, zz4 zz4Var, ux uxVar, k82 k82Var, bb bbVar, s01 s01Var, fy fyVar, String str) {
        this.k = yi2Var;
        this.l = zz4Var;
        this.m = uxVar;
        this.n = k82Var;
        this.o = bbVar;
        this.p = s01Var;
        this.q = fyVar;
        this.r = str;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        ux uxVar = this.m;
        zz4 zz4Var = this.l;
        yi2 yi2Var = this.k;
        vx vxVar = new vx(zz4Var, yi2Var, uxVar);
        cy cyVar = new cy(vxVar);
        cyVar.w = this.n;
        cyVar.x = this.p;
        cyVar.y = this.q;
        cyVar.l(vxVar);
        st5 st5Var = yi2Var.o;
        return new q01(cyVar, this.o, this.p, this.r, st5Var instanceof wz0 ? (wz0) st5Var : null);
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        q01 q01Var = (q01) kq3Var;
        long jH = q01Var.E.h();
        wz0 wz0Var = q01Var.D;
        ux uxVar = this.m;
        zz4 zz4Var = this.l;
        yi2 yi2Var = this.k;
        vx vxVar = new vx(zz4Var, yi2Var, uxVar);
        cy cyVar = q01Var.E;
        cyVar.w = this.n;
        s01 s01Var = this.p;
        cyVar.x = s01Var;
        cyVar.y = this.q;
        cyVar.l(vxVar);
        boolean zA = kt5.a(jH, cyVar.h());
        q01Var.y = this.o;
        st5 st5Var = yi2Var.o;
        q01Var.D = st5Var instanceof wz0 ? (wz0) st5Var : null;
        q01Var.z = s01Var;
        q01Var.A = 1.0f;
        q01Var.B = true;
        String str = q01Var.C;
        String str2 = this.r;
        if (!qp2.o(str, str2)) {
            q01Var.C = str2;
            hw2.q(q01Var);
        }
        boolean zO = qp2.o(wz0Var, q01Var.D);
        if (!zA || !zO) {
            ip2.y(q01Var);
        }
        t60.D(q01Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof p01) {
            p01 p01Var = (p01) obj;
            if (this.k.equals(p01Var.k) && this.l == p01Var.l && qp2.o(this.m, p01Var.m) && qp2.o(this.n, p01Var.n) && qp2.o(this.o, p01Var.o) && qp2.o(this.p, p01Var.p) && Float.compare(1.0f, 1.0f) == 0 && qp2.o(this.q, p01Var.q) && qp2.o(this.r, p01Var.r)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iF = gt2.f(l8.b(1.0f, (this.p.hashCode() + ((this.o.hashCode() + ps4.b(1, l8.c((this.m.hashCode() + ((this.l.hashCode() + (this.k.hashCode() * 31)) * 31)) * 31, 961, this.n), 31)) * 31)) * 31, 961), 31, true);
        fy fyVar = this.q;
        int iHashCode = (iF + (fyVar == null ? 0 : fyVar.hashCode())) * 31;
        String str = this.r;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "ContentPainterElement(request=" + this.k + ", imageLoader=" + this.l + ", modelEqualityDelegate=" + this.m + ", transform=" + this.n + ", onState=null, filterQuality=Low, alignment=" + this.o + ", contentScale=" + this.p + ", alpha=1.0, colorFilter=null, clipToBounds=true, previewHandler=" + this.q + ", contentDescription=" + this.r + ")";
    }
}
