package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class b77 extends kg7 {
    private static final b77 zbb;
    private int zbd;
    private hc7 zbe;
    private hd7 zbf;
    private boolean zbg;
    private byte zbi = 2;
    private String zbh = "";

    static {
        b77 b77Var = new b77();
        zbb = b77Var;
        kg7.d(b77.class, b77Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zbi);
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0001\u0001ဉ\u0000\u0002ᐉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh"});
        }
        if (i2 == 3) {
            return new b77();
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
