package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class kf7 extends kg7 {
    private static final kf7 zbb;
    private qg7 zbd;
    private qg7 zbe;

    static {
        kf7 kf7Var = new kf7();
        zbb = kf7Var;
        kg7.d(kf7.class, kf7Var);
    }

    public kf7() {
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
            return new ih7(zbb, "\u0001\u0002\u0000\u0000\u0001\u000f\u0002\u0000\u0002\u0000\u0001\u001b\u000f\u001a", new Object[]{"zbd", if7.class, "zbe"});
        }
        if (i2 == 3) {
            return new kf7();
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
