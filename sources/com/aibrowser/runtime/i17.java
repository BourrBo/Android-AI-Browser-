package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class i17 extends hg7 {
    private static final i17 zbd;
    private int zbe;
    private int zbf;
    private byte zbg = 2;

    static {
        i17 i17Var = new i17();
        zbd = i17Var;
        kg7.d(i17.class, i17Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zbg);
        }
        if (i2 == 2) {
            return new ih7(zbd, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zbe", "zbf", f17.c});
        }
        if (i2 == 3) {
            return new i17();
        }
        if (i2 == 4) {
            return new h17(zbd);
        }
        if (i2 == 5) {
            return zbd;
        }
        this.zbg = kg7Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
