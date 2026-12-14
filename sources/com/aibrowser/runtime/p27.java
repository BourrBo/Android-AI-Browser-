package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class p27 extends hg7 {
    private static final p27 zbd;
    private int zbe;
    private l27 zbf;
    private qg7 zbg;
    private float zbh;
    private float zbi;
    private qg7 zbj;
    private vf7 zbk;
    private l27 zbl;
    private i27 zbm;
    private qg7 zbn;
    private byte zbo = 2;

    static {
        p27 p27Var = new p27();
        zbd = p27Var;
        kg7.d(p27.class, p27Var);
    }

    public p27() {
        hh7 hh7Var = hh7.n;
        this.zbg = hh7Var;
        this.zbj = hh7Var;
        this.zbk = vf7.l;
        this.zbn = hh7Var;
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zbo);
        }
        if (i2 == 2) {
            return new ih7(zbd, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0003\u0001\u0001ဉ\u0000\u0002\u001b\u0003ခ\u0001\u0004\u001b\u0005ᐉ\u0005\u0006\u001b\u0007ည\u0003\bဉ\u0004\tခ\u0002", new Object[]{"zbe", "zbf", "zbg", o27.class, "zbh", "zbj", m27.class, "zbm", "zbn", k27.class, "zbk", "zbl", "zbi"});
        }
        if (i2 == 3) {
            return new p27();
        }
        if (i2 == 4) {
            return new h17(zbd);
        }
        if (i2 == 5) {
            return zbd;
        }
        this.zbo = kg7Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
