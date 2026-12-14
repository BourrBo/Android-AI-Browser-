package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class i27 extends hg7 {
    private static final i27 zbd;
    private int zbe;
    private e27 zbf;
    private qg7 zbg;
    private float zbh;
    private float zbi;
    private float zbj;
    private float zbk;
    private float zbl;
    private qg7 zbm;
    private qg7 zbn;
    private long zbo;
    private long zbp;
    private long zbq;
    private float zbr;
    private g27 zbs;
    private byte zbt = 2;

    static {
        i27 i27Var = new i27();
        zbd = i27Var;
        kg7.d(i27.class, i27Var);
    }

    public i27() {
        hh7 hh7Var = hh7.n;
        this.zbg = hh7Var;
        this.zbm = hh7Var;
        this.zbn = hh7Var;
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zbt);
        }
        if (i2 == 2) {
            return new ih7(zbd, "\u0001\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0003\u0000\u0001ဉ\u0000\u0002\u001b\u0003ခ\u0001\u0004ခ\u0002\u0005ခ\u0003\u0006ခ\u0004\u0007\u001b\b\u001b\tဃ\u0007\nခ\t\u000bဃ\b\fဃ\u0006\rခ\u0005\u000eဉ\n", new Object[]{"zbe", "zbf", "zbg", h27.class, "zbh", "zbi", "zbj", "zbk", "zbm", f27.class, "zbn", c27.class, "zbp", "zbr", "zbq", "zbo", "zbl", "zbs"});
        }
        if (i2 == 3) {
            return new i27();
        }
        if (i2 == 4) {
            return new h17(zbd);
        }
        if (i2 == 5) {
            return zbd;
        }
        this.zbt = kg7Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
