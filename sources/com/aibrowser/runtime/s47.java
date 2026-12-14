package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class s47 extends kg7 {
    private static final s47 zbb;
    private qg7 zbd;
    private qg7 zbe;
    private qg7 zbf;
    private qg7 zbg;

    static {
        s47 s47Var = new s47();
        zbb = s47Var;
        kg7.d(s47.class, s47Var);
    }

    public s47() {
        hh7 hh7Var = hh7.n;
        this.zbd = hh7Var;
        this.zbe = hh7Var;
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
            return new ih7(zbb, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u001b\u0002\u001b\u0003\u001b\u0004\u001b", new Object[]{"zbd", l47.class, "zbe", f47.class, "zbf", u47.class, "zbg", r47.class});
        }
        if (i2 == 3) {
            return new s47();
        }
        if (i2 == 4) {
            return new c47(zbb);
        }
        if (i2 != 5) {
            return null;
        }
        return zbb;
    }
}
