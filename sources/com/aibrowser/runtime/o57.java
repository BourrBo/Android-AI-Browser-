package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class o57 extends kg7 {
    private static final o57 zbb;

    static {
        o57 o57Var = new o57();
        zbb = o57Var;
        kg7.d(o57.class, o57Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0000\u0000", null);
        }
        if (i2 == 3) {
            return new o57();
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
