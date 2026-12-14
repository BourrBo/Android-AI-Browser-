package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class l87 extends kg7 {
    private static final l87 zbb;
    private int zbd;
    private ia7 zbe;
    private qg7 zbf;
    private qg7 zbg;

    static {
        l87 l87Var = new l87();
        zbb = l87Var;
        kg7.d(l87.class, l87Var);
    }

    public l87() {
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
            return new ih7(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001ဉ\u0000\u0002\u001b\u0003\u001b", new Object[]{"zbd", "zbe", "zbf", lb7.class, "zbg", c87.class});
        }
        if (i2 == 3) {
            return new l87();
        }
        if (i2 == 4) {
            return new d87(zbb);
        }
        if (i2 != 5) {
            return null;
        }
        return zbb;
    }
}
