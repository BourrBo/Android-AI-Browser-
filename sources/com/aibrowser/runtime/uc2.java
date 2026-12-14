package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/uc2;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/vr5;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class uc2 extends sq3 {
    public final int A;
    public final g50 B;
    public final k53 C;
    public final float k;
    public final float l;
    public final float m;
    public final float n;
    public final float o;
    public final float p;
    public final float q;
    public final float r;
    public final float s;
    public final float t;
    public final long u;
    public final bq5 v;
    public final boolean w;
    public final long x;
    public final long y;
    public final int z;

    public uc2(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, long j, bq5 bq5Var, boolean z, long j2, long j3, int i, int i2, g50 g50Var, k53 k53Var) {
        this.k = f;
        this.l = f2;
        this.m = f3;
        this.n = f4;
        this.o = f5;
        this.p = f6;
        this.q = f7;
        this.r = f8;
        this.s = f9;
        this.t = f10;
        this.u = j;
        this.v = bq5Var;
        this.w = z;
        this.x = j2;
        this.y = j3;
        this.z = i;
        this.A = i2;
        this.B = g50Var;
        this.C = k53Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        vr5 vr5Var = new vr5();
        vr5Var.y = this.k;
        vr5Var.z = this.l;
        vr5Var.A = this.m;
        vr5Var.B = this.n;
        vr5Var.C = this.o;
        vr5Var.D = this.p;
        vr5Var.E = this.q;
        vr5Var.F = this.r;
        vr5Var.G = this.s;
        vr5Var.H = this.t;
        vr5Var.I = this.u;
        vr5Var.J = this.v;
        vr5Var.K = this.w;
        vr5Var.L = this.x;
        vr5Var.M = this.y;
        vr5Var.N = this.z;
        vr5Var.O = this.A;
        vr5Var.P = this.B;
        vr5Var.Q = this.C;
        vr5Var.R = new cl5(vr5Var, (byte) 2);
        return vr5Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        qz3 qz3Var;
        vr5 vr5Var = (vr5) kq3Var;
        vr5Var.y = this.k;
        vr5Var.z = this.l;
        vr5Var.A = this.m;
        vr5Var.B = this.n;
        vr5Var.C = this.o;
        vr5Var.D = this.p;
        vr5Var.E = this.q;
        vr5Var.F = this.r;
        vr5Var.G = this.s;
        vr5Var.H = this.t;
        vr5Var.I = this.u;
        vr5Var.J = this.v;
        vr5Var.K = this.w;
        vr5Var.L = this.x;
        vr5Var.M = this.y;
        vr5Var.N = this.z;
        vr5Var.O = this.A;
        vr5Var.P = this.B;
        vr5Var.Q = this.C;
        cl5 cl5Var = vr5Var.R;
        if (vr5Var.k.x && (qz3Var = t60.O(vr5Var, 2).F) != null) {
            qz3Var.y1(cl5Var, true);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uc2)) {
            return false;
        }
        uc2 uc2Var = (uc2) obj;
        if (Float.compare(this.k, uc2Var.k) != 0 || Float.compare(this.l, uc2Var.l) != 0 || Float.compare(this.m, uc2Var.m) != 0 || Float.compare(this.n, uc2Var.n) != 0 || Float.compare(this.o, uc2Var.o) != 0 || Float.compare(this.p, uc2Var.p) != 0 || Float.compare(this.q, uc2Var.q) != 0 || Float.compare(this.r, uc2Var.r) != 0 || Float.compare(this.s, uc2Var.s) != 0 || Float.compare(this.t, uc2Var.t) != 0 || !wf6.a(this.u, uc2Var.u) || !qp2.o(this.v, uc2Var.v) || this.w != uc2Var.w) {
            return false;
        }
        long j = uc2Var.x;
        int i = ps0.h;
        return pl6.a(this.x, j) && pl6.a(this.y, uc2Var.y) && this.z == uc2Var.z && this.A == uc2Var.A && qp2.o(this.B, uc2Var.B) && qp2.o(this.C, uc2Var.C);
    }

    public final int hashCode() {
        int iB = l8.b(this.t, l8.b(this.s, l8.b(this.r, l8.b(this.q, l8.b(this.p, l8.b(this.o, l8.b(this.n, l8.b(this.m, l8.b(this.l, Float.hashCode(this.k) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
        int i = wf6.c;
        int iF = gt2.f((this.v.hashCode() + gt2.g(this.u, iB, 31)) * 31, 961, this.w);
        int i2 = ps0.h;
        int iB2 = ps4.b(this.A, ps4.b(this.z, gt2.g(this.y, gt2.g(this.x, iF, 31), 31), 31), 31);
        g50 g50Var = this.B;
        return this.C.hashCode() + ((iB2 + (g50Var == null ? 0 : g50Var.hashCode())) * 31);
    }

    public final String toString() {
        String strB = wf6.b(this.u);
        String strH = ps0.h(this.x);
        String strH2 = ps0.h(this.y);
        String strI = ps4.i("CompositingStrategy(value=", this.z, ")");
        String strK0 = ds3.k0(this.A);
        StringBuilder sbO = ps4.o("GraphicsLayerElement(scaleX=", this.k, ", scaleY=", this.l, ", alpha=");
        sbO.append(this.m);
        sbO.append(", translationX=");
        sbO.append(this.n);
        sbO.append(", translationY=");
        sbO.append(this.o);
        sbO.append(", shadowElevation=");
        sbO.append(this.p);
        sbO.append(", rotationX=");
        sbO.append(this.q);
        sbO.append(", rotationY=");
        sbO.append(this.r);
        sbO.append(", rotationZ=");
        sbO.append(this.s);
        sbO.append(", cameraDistance=");
        sbO.append(this.t);
        sbO.append(", transformOrigin=");
        sbO.append(strB);
        sbO.append(", shape=");
        sbO.append(this.v);
        sbO.append(", clip=");
        sbO.append(this.w);
        sbO.append(", renderEffect=null, ambientShadowColor=");
        sbO.append(strH);
        sbO.append(", spotShadowColor=");
        l8.o(sbO, strH2, ", compositingStrategy=", strI, ", blendMode=");
        sbO.append(strK0);
        sbO.append(", colorFilter=");
        sbO.append(this.B);
        sbO.append(", outsets=");
        sbO.append(this.C);
        sbO.append(")");
        return sbO.toString();
    }
}
