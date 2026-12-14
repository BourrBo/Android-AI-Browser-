package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class cf7 extends kg7 {
    private static final cf7 zbb;
    private int zbd;
    private ge7 zbe;
    private byte zbg = 2;
    private og7 zbf = lg7.n;

    static {
        cf7 cf7Var = new cf7();
        zbb = cf7Var;
        kg7.d(cf7.class, cf7Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zbg);
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0001\u0001ᐉ\u0000\u0002\u0016", new Object[]{"zbd", "zbe", "zbf"});
        }
        if (i2 == 3) {
            return new cf7();
        }
        if (i2 == 4) {
            return new te7(zbb);
        }
        if (i2 == 5) {
            return zbb;
        }
        this.zbg = kg7Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
