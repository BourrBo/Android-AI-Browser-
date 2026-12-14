package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class k57 extends kg7 {
    private static final k57 zbb;
    private qg7 zbd;
    private qg7 zbe;

    static {
        k57 k57Var = new k57();
        zbb = k57Var;
        kg7.d(k57.class, k57Var);
    }

    public k57() {
        hh7 hh7Var = hh7.n;
        this.zbd = hh7Var;
        this.zbe = hh7Var;
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001b\u0002\u001b", new Object[]{"zbd", h57.class, "zbe", j57.class});
        }
        if (i2 == 3) {
            return new k57();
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
