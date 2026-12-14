package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class b27 extends kg7 {
    private static final b27 zbb;
    private qg7 zbd;
    private qg7 zbe;

    static {
        b27 b27Var = new b27();
        zbb = b27Var;
        kg7.d(b27.class, b27Var);
    }

    public b27() {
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
            return new ih7(zbb, "\u0001\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001b\u0002\u001b", new Object[]{"zbd", a27.class, "zbe", r27.class});
        }
        if (i2 == 3) {
            return new b27();
        }
        if (i2 == 4) {
            return new j17(zbb);
        }
        if (i2 != 5) {
            return null;
        }
        return zbb;
    }
}
