package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ol5 {
    public static final qm a = new qm(Float.NaN, Float.NaN);
    public static final ji6 b = new ji6(new uc5((byte) 21), new uc5((byte) 22));
    public static final long c;
    public static final qx5 d;

    static {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.01f)) << 32) | (((long) Float.floatToRawIntBits(0.01f)) & 4294967295L);
        c = jFloatToRawIntBits;
        d = new qx5(new c34(jFloatToRawIntBits));
    }

    public static final lq3 a(lq3 lq3Var, z72 z72Var, k82 k82Var) {
        return he.s(lq3Var, new cc0(z72Var, k82Var, (byte) 6));
    }
}
