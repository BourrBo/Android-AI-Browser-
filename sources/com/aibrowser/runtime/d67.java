package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class d67 extends kg7 {
    private static final d67 zbb;
    private int zbd;
    private String zbe = "en";
    private int zbf = -1;
    private float zbg;
    private qg7 zbh;
    private qg7 zbi;

    static {
        d67 d67Var = new d67();
        zbb = d67Var;
        kg7.d(d67.class, d67Var);
    }

    public d67() {
        hh7 hh7Var = hh7.n;
        this.zbh = hh7Var;
        this.zbi = hh7Var;
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001ဈ\u0000\u0002င\u0001\u0003ခ\u0002\u0004\u001a\u0005\u001a", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi"});
        }
        if (i2 == 3) {
            return new d67();
        }
        if (i2 == 4) {
            return new i57(zbb);
        }
        if (i2 != 5) {
            return null;
        }
        return zbb;
    }
}
