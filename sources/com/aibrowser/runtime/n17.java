package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class n17 extends kg7 {
    private static final n17 zbb;
    private int zbd;
    private xd7 zbf;
    private float zbg;
    private byte zbh = 2;
    private int zbe = 2;

    static {
        n17 n17Var = new n17();
        zbb = n17Var;
        kg7.d(n17.class, n17Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zbh);
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0003\u0000\u0001\u0001\u0007\u0003\u0000\u0000\u0001\u0001᠌\u0000\u0002ᐉ\u0001\u0007ခ\u0002", new Object[]{"zbd", "zbe", f17.d, "zbf", "zbg"});
        }
        if (i2 == 3) {
            return new n17();
        }
        if (i2 == 4) {
            return new j17(zbb);
        }
        if (i2 == 5) {
            return zbb;
        }
        this.zbh = kg7Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
