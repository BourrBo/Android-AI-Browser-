package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class s17 extends kg7 {
    private static final s17 zbb;
    private byte zbe = 2;
    private qg7 zbd = hh7.n;

    static {
        s17 s17Var = new s17();
        zbb = s17Var;
        kg7.d(s17.class, s17Var);
    }

    public static s17 o() {
        return zbb;
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zbe);
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001Л", new Object[]{"zbd", r17.class});
        }
        if (i2 == 3) {
            return new s17();
        }
        if (i2 == 4) {
            return new j17(zbb);
        }
        if (i2 == 5) {
            return zbb;
        }
        this.zbe = kg7Var == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final qg7 p() {
        return this.zbd;
    }
}
