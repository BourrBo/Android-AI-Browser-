package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class t77 extends kg7 {
    private static final t77 zbb;
    private qg7 zbd = hh7.n;

    static {
        t77 t77Var = new t77();
        zbb = t77Var;
        kg7.d(t77.class, t77Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zbd", r77.class});
        }
        if (i2 == 3) {
            return new t77();
        }
        if (i2 == 4) {
            return new m67(zbb);
        }
        if (i2 != 5) {
            return null;
        }
        return zbb;
    }
}
