package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jf7 extends kg7 {
    private static final jf7 zbb;
    private int zbd;
    private qg7 zbe;
    private qg7 zbf;
    private int zbg;

    static {
        jf7 jf7Var = new jf7();
        zbb = jf7Var;
        kg7.d(jf7.class, jf7Var);
    }

    public jf7() {
        hh7 hh7Var = hh7.n;
        this.zbe = hh7Var;
        this.zbf = hh7Var;
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003င\u0000", new Object[]{"zbd", "zbe", kf7.class, "zbf", hf7.class, "zbg"});
        }
        if (i2 == 3) {
            return new jf7();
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
