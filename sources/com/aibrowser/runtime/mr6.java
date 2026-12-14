package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class mr6 implements bq5 {
    public static final mr6 b = new mr6((byte) 0);
    public final /* synthetic */ byte a;

    public /* synthetic */ mr6(byte b2) {
        this.a = b2;
    }

    @Override // com.aibrowser.runtime.bq5
    public final qu2 a(long j, p53 p53Var, wc1 wc1Var) {
        switch (this.a) {
            case 0:
                float fB0 = wc1Var.B0(30.0f);
                return new g74(new c15(-fB0, 0.0f, Float.intBitsToFloat((int) (j >> 32)) + fB0, Float.intBitsToFloat((int) (j & 4294967295L))));
            default:
                return new g74(fo2.c(0L, j));
        }
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return "RectangleShape";
            default:
                return super.toString();
        }
    }
}
