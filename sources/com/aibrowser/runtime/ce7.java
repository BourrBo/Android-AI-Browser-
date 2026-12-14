package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ce7 extends kg7 {
    private static final ce7 zbb;
    private boolean zbh;
    private boolean zbi;
    private qg7 zbm;
    private boolean zbn;
    private boolean zbo;
    private String zbp;
    private qg7 zbq;
    private zg7 zbd = zg7.l;
    private String zbe = "";
    private String zbf = "";
    private String zbg = "";
    private String zbj = "";
    private String zbk = "";
    private String zbl = "";

    static {
        ce7 ce7Var = new ce7();
        zbb = ce7Var;
        kg7.d(ce7.class, ce7Var);
    }

    public ce7() {
        hh7 hh7Var = hh7.n;
        this.zbm = hh7Var;
        this.zbp = "";
        this.zbq = hh7Var;
    }

    public static ae7 o() {
        return (ae7) zbb.k();
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0004\u000e\u0000\u0000\u0001\u0010\u000e\u0001\u0002\u0000\u00012\u0004\u0007\u0005Ȉ\u0006Ȉ\u0007Ȉ\b\u0007\tȈ\nȈ\u000bȚ\f\u0007\rȈ\u000e\u0007\u000fȈ\u0010Ț", new Object[]{"zbd", be7.a, "zbi", "zbe", "zbf", "zbj", "zbh", "zbk", "zbl", "zbm", "zbn", "zbg", "zbo", "zbp", "zbq"});
        }
        if (i2 == 3) {
            return new ce7();
        }
        if (i2 == 4) {
            return new ae7(zbb);
        }
        if (i2 != 5) {
            return null;
        }
        return zbb;
    }
}
