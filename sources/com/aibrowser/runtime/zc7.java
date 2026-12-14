package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zc7 extends kg7 {
    private static final zc7 zbb;
    private int zbd;
    private String zbe = "";
    private float zbf;
    private qg7 zbg;
    private qg7 zbh;

    static {
        zc7 zc7Var = new zc7();
        zbb = zc7Var;
        kg7.d(zc7.class, zc7Var);
    }

    public zc7() {
        hh7 hh7Var = hh7.n;
        this.zbg = hh7Var;
        this.zbh = hh7Var;
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0004\u0005\u0000\u0000\u0001\u007f\u0005\u0000\u0002\u0000\u0001\f\u0002Ȉ\u0003\u0001\u0004Ț\u007fȚ", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh"});
        }
        if (i2 == 3) {
            return new zc7();
        }
        if (i2 == 4) {
            return new wa7(zbb);
        }
        if (i2 != 5) {
            return null;
        }
        return zbb;
    }
}
