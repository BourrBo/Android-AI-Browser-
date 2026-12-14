package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class c77 extends kg7 {
    private static final c77 zbb;
    private int zbd;
    private float zbh;
    private byte zbi = 2;
    private String zbe = "";
    private String zbf = "";
    private qg7 zbg = hh7.n;

    static {
        c77 c77Var = new c77();
        zbb = c77Var;
        kg7.d(c77.class, c77Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zbi);
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0001\u0001ဈ\u0000\u0002ဈ\u0001\u0003Л\u0004ခ\u0002", new Object[]{"zbd", "zbe", "zbf", "zbg", ze7.class, "zbh"});
        }
        if (i2 == 3) {
            return new c77();
        }
        if (i2 == 4) {
            return new m67(zbb);
        }
        if (i2 == 5) {
            return zbb;
        }
        this.zbi = kg7Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
