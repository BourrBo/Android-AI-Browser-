package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class z27 extends hg7 {
    private static final z27 zbd;
    private byte zbf = 2;
    private qg7 zbe = hh7.n;

    static {
        z27 z27Var = new z27();
        zbd = z27Var;
        kg7.d(z27.class, z27Var);
    }

    public static z27 o() {
        return zbd;
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zbf);
        }
        if (i2 == 2) {
            return new ih7(zbd, "\u0001\u0001\u0000\u0000\u0003\u0003\u0001\u0000\u0001\u0000\u0003\u001b", new Object[]{"zbe", y27.class});
        }
        if (i2 == 3) {
            return new z27();
        }
        if (i2 == 4) {
            return new h17(zbd);
        }
        if (i2 == 5) {
            return zbd;
        }
        this.zbf = kg7Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
