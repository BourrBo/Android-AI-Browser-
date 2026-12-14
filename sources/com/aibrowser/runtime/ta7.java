package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ta7 extends kg7 {
    private static final ta7 zbb;
    private int zbd;
    private Object zbf;
    private boolean zbg;
    private long zbi;
    private float zbm;
    private float zbn;
    private float zbo;
    private int zbe = 0;
    private byte zbp = 2;
    private qg7 zbh = hh7.n;
    private boolean zbj = true;
    private ng7 zbk = cg7.n;
    private float zbl = 0.15f;

    static {
        ta7 ta7Var = new ta7();
        zbb = ta7Var;
        kg7.d(ta7.class, ta7Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zbp);
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\n\u0001\u0001\u0002\r\n\u0000\u0002\u0001\u0002м\u0000\u0003ဇ\u0000\u0004\u001b\u0005\u0013\u0006ခ\u0003\u0007ခ\u0004\bခ\u0005\u000bခ\u0006\fဂ\u0001\rဇ\u0002", new Object[]{"zbf", "zbe", "zbd", cb7.class, "zbg", "zbh", qa7.class, "zbk", "zbl", "zbm", "zbn", "zbo", "zbi", "zbj"});
        }
        if (i2 == 3) {
            return new ta7();
        }
        if (i2 == 4) {
            return new o97(zbb);
        }
        if (i2 == 5) {
            return zbb;
        }
        this.zbp = kg7Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
