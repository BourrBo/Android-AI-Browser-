package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class q67 extends hg7 {
    private static final q67 zbd;
    private byte zbe = 2;

    static {
        q67 q67Var = new q67();
        zbd = q67Var;
        kg7.d(q67.class, q67Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zbe);
        }
        if (i2 == 2) {
            return new ih7(zbd, "\u0001\u0000", null);
        }
        if (i2 == 3) {
            return new q67();
        }
        if (i2 == 4) {
            return new h17(zbd);
        }
        if (i2 == 5) {
            return zbd;
        }
        this.zbe = kg7Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
