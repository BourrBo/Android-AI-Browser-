package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class oj2 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ int l;
    public final /* synthetic */ int m;
    public final /* synthetic */ mj2 n;

    public /* synthetic */ oj2(mj2 mj2Var, int i, int i2) {
        this.k = (byte) 0;
        this.n = mj2Var;
        this.l = i;
        this.m = i2;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        mj2 mj2Var = this.n;
        int i = this.m;
        int i2 = this.l;
        k76 k76Var = (k76) obj;
        switch (b) {
            case 0:
                long jC = mj2Var.c(fo2.d(0, k76Var.l.length()));
                int iG = zb6.g(jC);
                int iF = zb6.f(jC);
                if (i2 < iG) {
                    i2 = iG;
                }
                if (i2 <= iF) {
                    iF = i2;
                }
                int iG2 = zb6.g(jC);
                int iF2 = zb6.f(jC);
                if (i < iG2) {
                    i = iG2;
                }
                if (i <= iF2) {
                    iF2 = i;
                }
                k76Var.g(mj2Var.b(fo2.d(iF, iF2)));
                break;
            case 1:
                if (i2 < 0 || i < 0) {
                    ul2.a("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i2 + " and " + i + " respectively.");
                }
                long jC2 = mj2Var.c(k76Var.p);
                int iF3 = zb6.f(jC2);
                int iA = iF3 + i;
                if (((iF3 ^ iA) & (i ^ iA)) < 0) {
                    iA = mj2Var.a();
                }
                long jB = mj2Var.b(fo2.d(zb6.f(jC2), Math.min(iA, mj2Var.a())));
                hl8.a(k76Var, zb6.g(jB), zb6.f(jB));
                int iG3 = zb6.g(jC2);
                int i3 = iG3 - i2;
                if (((i2 ^ iG3) & (iG3 ^ i3)) < 0) {
                    i3 = 0;
                }
                long jB2 = mj2Var.b(fo2.d(Math.max(0, i3), zb6.g(jC2)));
                hl8.a(k76Var, zb6.g(jB2), zb6.f(jB2));
                break;
            default:
                zb6 zb6Var = k76Var.q;
                ui4 ui4Var = k76Var.l;
                if (zb6Var != null) {
                    k76Var.f(null);
                }
                if (i2 < 0) {
                    i2 = 0;
                }
                if (i < 0) {
                    i = 0;
                }
                long jB3 = mj2Var.b(fo2.d(i2, i));
                int iO = et2.o(zb6.g(jB3), 0, ui4Var.length());
                int iO2 = et2.o(zb6.f(jB3), 0, ui4Var.length());
                if (iO != iO2) {
                    if (iO >= iO2) {
                        k76Var.e(iO2, iO, null);
                    } else {
                        k76Var.e(iO, iO2, null);
                    }
                }
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ oj2(int i, int i2, mj2 mj2Var, byte b) {
        this.k = b;
        this.l = i;
        this.m = i2;
        this.n = mj2Var;
    }
}
