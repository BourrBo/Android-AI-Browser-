package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class l97 extends kg7 {
    private static final l97 zbb;
    private int zbd;
    private int zbe;
    private String zbf = "";
    private qg7 zbg = hh7.n;

    static {
        l97 l97Var = new l97();
        zbb = l97Var;
        kg7.d(l97.class, l97Var);
    }

    public static l97 p(byte[] bArr, yf7 yf7Var) {
        return (l97) kg7.m(zbb, bArr, yf7Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b", new Object[]{"zbd", "zbe", "zbf", "zbg", n27.class});
        }
        if (i2 == 3) {
            return new l97();
        }
        if (i2 == 4) {
            return new d87(zbb);
        }
        if (i2 != 5) {
            return null;
        }
        return zbb;
    }

    public final int o() {
        return this.zbe;
    }

    public final String q() {
        return this.zbf;
    }

    public final qg7 r() {
        return this.zbg;
    }
}
