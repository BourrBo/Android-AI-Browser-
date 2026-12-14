package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ai7 extends kg7 {
    private static final ai7 zbb;
    private int zbd;
    private qi7 zbe;
    private qg7 zbf;
    private qg7 zbg;

    static {
        ai7 ai7Var = new ai7();
        zbb = ai7Var;
        kg7.d(ai7.class, ai7Var);
    }

    public ai7() {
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
            return new ih7(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001ဉ\u0000\u0002\u001b\u0003\u001b", new Object[]{"zbd", "zbe", "zbf", yi7.class, "zbg", yh7.class});
        }
        if (i2 == 3) {
            return new ai7();
        }
        if (i2 == 4) {
            return new te7(zbb);
        }
        if (i2 != 5) {
            return null;
        }
        return zbb;
    }
}
