package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ji7 extends kg7 {
    private static final ji7 zbb;
    private int zbd;
    private int zbe;
    private hi7 zbh;
    private int zbj;
    private int zbk;
    private int zbn;
    private qg7 zbf = hh7.n;
    private int zbg = -1;
    private String zbi = "";
    private og7 zbl = lg7.n;
    private String zbm = "";

    static {
        ji7 ji7Var = new ji7();
        zbb = ji7Var;
        kg7.d(ji7.class, ji7Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\n\u0000\u0001\u0001\n\n\u0000\u0002\u0000\u0001᠌\u0000\u0002\u001b\u0003င\u0001\u0004ဉ\u0002\u0005ဈ\u0003\u0006᠌\u0004\u0007᠌\u0005\b'\tဈ\u0006\n᠌\u0007", new Object[]{"zbd", "zbe", b97.z, "zbf", ii7.class, "zbg", "zbh", "zbi", "zbj", b97.A, "zbk", b97.B, "zbl", "zbm", "zbn", b97.C});
        }
        if (i2 == 3) {
            return new ji7();
        }
        if (i2 == 4) {
            return new fi7(zbb);
        }
        if (i2 != 5) {
            return null;
        }
        return zbb;
    }
}
