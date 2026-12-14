package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class x67 extends kg7 {
    private static final x67 zbb;
    private int zbA;
    private boolean zbB;
    private v67 zbC;
    private int zbd;
    private boolean zbg;
    private zd7 zbh;
    private boolean zbi;
    private int zbj;
    private int zbk;
    private boolean zbl;
    private boolean zbm;
    private float zbn;
    private float zbo;
    private boolean zbp;
    private boolean zbq;
    private boolean zbt;
    private int zbu;
    private boolean zbv;
    private boolean zbx;
    private fe7 zby;
    private boolean zbz;
    private String zbe = "";
    private String zbf = "";
    private boolean zbr = true;
    private boolean zbs = true;
    private float zbw = 0.75f;

    static {
        x67 x67Var = new x67();
        zbb = x67Var;
        kg7.d(x67.class, x67Var);
    }

    public static t67 o() {
        return (t67) zbb.k();
    }

    public static /* synthetic */ void p(x67 x67Var, String str) {
        x67Var.zbd |= 1;
        x67Var.zbe = str;
    }

    public static /* synthetic */ void q(x67 x67Var, String str) {
        x67Var.zbd |= 2;
        x67Var.zbf = str;
    }

    public static /* synthetic */ void r(x67 x67Var) {
        x67Var.zbd |= 4;
        x67Var.zbg = true;
    }

    public static /* synthetic */ void s(x67 x67Var, zd7 zd7Var) {
        x67Var.zbh = zd7Var;
        x67Var.zbd |= 8;
    }

    public static /* synthetic */ void t(x67 x67Var) {
        x67Var.zbd |= 16;
        x67Var.zbi = true;
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0019\u0000\u0001\u0001\u001b\u0019\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ခ\t\u0004ဇ\u0007\u0005ခ\n\u0006ဇ\b\bင\u0016\tင\u0006\nဇ\u000b\u000bဇ\f\fဇ\r\rဇ\u000e\u000eဇ\u000f\u000fင\u0010\u0010ဇ\u0011\u0011ခ\u0012\u0012ဇ\u0013\u0013ဉ\u0014\u0014ဇ\u0002\u0015ဉ\u0018\u0016ဇ\u0017\u0017ဉ\u0003\u0018ဇ\u0004\u0019ဇ\u0015\u001bင\u0005", new Object[]{"zbd", "zbe", "zbf", "zbn", "zbl", "zbo", "zbm", "zbA", "zbk", "zbp", "zbq", "zbr", "zbs", "zbt", "zbu", "zbv", "zbw", "zbx", "zby", "zbg", "zbC", "zbB", "zbh", "zbi", "zbz", "zbj"});
        }
        if (i2 == 3) {
            return new x67();
        }
        if (i2 == 4) {
            return new t67(zbb);
        }
        if (i2 != 5) {
            return null;
        }
        return zbb;
    }
}
