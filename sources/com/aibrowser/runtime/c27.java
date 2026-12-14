package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class c27 extends kg7 {
    private static final c27 zbb;
    private int zbd;
    private int zbe;
    private String zbf = "";
    private float zbg;
    private float zbh;

    static {
        c27 c27Var = new c27();
        zbb = c27Var;
        kg7.d(c27.class, c27Var);
    }

    public static c27 o() {
        return zbb;
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ခ\u0002\u0004ခ\u0003", new Object[]{"zbd", "zbe", f17.h, "zbf", "zbg", "zbh"});
        }
        if (i2 == 3) {
            return new c27();
        }
        if (i2 == 4) {
            return new j17(zbb);
        }
        if (i2 != 5) {
            return null;
        }
        return zbb;
    }
}
