package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class h67 extends kg7 {
    private static final h67 zbb;
    private int zbd;
    private String zbe = "";
    private qg7 zbf;
    private qg7 zbg;
    private long zbh;

    static {
        h67 h67Var = new h67();
        zbb = h67Var;
        kg7.d(h67.class, h67Var);
    }

    public h67() {
        hh7 hh7Var = hh7.n;
        this.zbf = hh7Var;
        this.zbg = hh7Var;
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001a\u0003\u001b\u0004ဂ\u0001", new Object[]{"zbd", "zbe", "zbf", "zbg", j67.class, "zbh"});
        }
        if (i2 == 3) {
            return new h67();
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
