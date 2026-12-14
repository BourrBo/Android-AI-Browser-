package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class lc7 extends kg7 {
    private static final lc7 zbb;
    private int zbd;
    private oc7 zbg;
    private byte zbh = 2;
    private String zbe = "";
    private String zbf = "";

    static {
        lc7 lc7Var = new lc7();
        zbb = lc7Var;
        kg7.d(lc7.class, lc7Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zbh);
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001Ȉ\u0002Ȉ\u0003ᐉ\u0000", new Object[]{"zbd", "zbe", "zbf", "zbg"});
        }
        if (i2 == 3) {
            return new lc7();
        }
        if (i2 == 4) {
            return new wa7(zbb);
        }
        if (i2 == 5) {
            return zbb;
        }
        this.zbh = kg7Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
