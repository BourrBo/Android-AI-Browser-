package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ay0 {
    public static final zn1 a = new zn1(new i5((byte) 17), (byte) 1);
    public static final zn1 b = new zn1(new i5((byte) 18), (byte) 1);
    public static final zn1 c = new zn1(new i5((byte) 24), (byte) 1);
    public static final zn1 d = new zn1(new i5((byte) 25), (byte) 1);
    public static final zn1 e = new zn1(new i5((byte) 26), (byte) 1);
    public static final zn1 f = new zn1(new i5((byte) 27), (byte) 1);
    public static final zn1 g = new zn1(new i5((byte) 29), (byte) 1);
    public static final zn1 h = new zn1(new xx0((byte) 0), (byte) 1);
    public static final zn1 i = new zn1(new xx0((byte) 1), (byte) 1);
    public static final zn1 j = new zn1(new xx0((byte) 2), (byte) 1);
    public static final zn1 k = new zn1(new i5((byte) 28), (byte) 1);
    public static final zn1 l = new zn1(new xx0((byte) 3), (byte) 1);
    public static final zn1 m = new zn1(new xx0((byte) 4), (byte) 1);
    public static final zn1 n = new zn1(new xx0((byte) 5), (byte) 1);
    public static final zn1 o = new zn1(new xx0((byte) 6), (byte) 1);
    public static final zn1 p;
    public static final zn1 q;
    public static final zn1 r;
    public static final zn1 s;
    public static final zn1 t;
    public static final zn1 u;
    public static final zn1 v;
    public static final zn1 w;
    public static final zn1 x;
    public static final zn1 y;

    static {
        new o36(new xx0((byte) 11));
        p = new zn1(new xx0((byte) 7), (byte) 1);
        q = new zn1(new xx0((byte) 8), (byte) 1);
        r = new zn1(new xx0((byte) 9), (byte) 1);
        s = new zn1(new xx0((byte) 10), (byte) 1);
        t = new zn1(new i5((byte) 19), (byte) 1);
        u = new zn1(new i5((byte) 20), (byte) 1);
        v = new zn1(new i5((byte) 21), (byte) 1);
        w = new zn1(new i5((byte) 22), (byte) 1);
        x = new zn1(new i5((byte) 23), (byte) 0);
        y = new zn1(new xx0((byte) 14), (byte) 1);
    }

    public static final void a(q84 q84Var, es3 es3Var, mv0 mv0Var, z92 z92Var, int i2) {
        z92Var.X(1925803616);
        int i3 = i2 | (z92Var.f(q84Var) ? 4 : 2) | (z92Var.f(es3Var) ? 32 : 16) | (z92Var.h(mv0Var) ? 256 : 128);
        if (z92Var.N(i3 & 1, (i3 & 147) != 146)) {
            sd sdVar = (sd) q84Var;
            rx4 rx4VarA = a.a(sdVar.getAccessibilityManager());
            rx4 rx4VarA2 = b.a(sdVar.getAutofill());
            rx4 rx4VarA3 = d.a(sdVar.getAutofillManager());
            rx4 rx4VarA4 = c.a(sdVar.getAutofillTree());
            rx4 rx4VarA5 = e.a(sdVar.getClipboardManager());
            rx4 rx4VarA6 = f.a(sdVar.getClipboard());
            rx4 rx4VarA7 = h.a(sdVar.getDensity());
            rx4 rx4VarA8 = i.a(sdVar.getFocusOwner());
            rx4 rx4VarA9 = j.a(sdVar.getFontLoader());
            rx4VarA9.g = false;
            rx4 rx4VarA10 = k.a(sdVar.getFontFamilyResolver());
            rx4VarA10.g = false;
            rx4 rx4VarA11 = l.a(sdVar.getHapticFeedBack());
            int i4 = i3 & 14;
            boolean z = i4 == 4;
            Object objK = z92Var.K();
            wz7 wz7Var = dx0.a;
            if (z || objK == wz7Var) {
                objK = new hd(sdVar, (byte) 4);
                z92Var.g0(objK);
            }
            rx4 rx4VarC = m.c((k82) objK);
            rx4 rx4VarA12 = n.a(sdVar.getLayoutDirection());
            boolean z2 = i4 == 4;
            Object objK2 = z92Var.K();
            if (z2 || objK2 == wz7Var) {
                objK2 = new hd(sdVar, (byte) 5);
                z92Var.g0(objK2);
            }
            rx4 rx4VarC2 = p.c((k82) objK2);
            boolean z3 = i4 == 4;
            Object objK3 = z92Var.K();
            if (z3 || objK3 == wz7Var) {
                objK3 = new hd(sdVar, (byte) 6);
                z92Var.g0(objK3);
            }
            rx4 rx4VarC3 = q.c((k82) objK3);
            boolean z4 = i4 == 4;
            Object objK4 = z92Var.K();
            if (z4 || objK4 == wz7Var) {
                objK4 = new hd(sdVar, (byte) 7);
                z92Var.g0(objK4);
            }
            rx4 rx4VarC4 = r.c((k82) objK4);
            rx4 rx4VarA13 = s.a(es3Var);
            rx4 rx4VarA14 = t.a(sdVar.getViewConfiguration());
            rx4 rx4VarA15 = u.a(sdVar.getWindowInfo());
            boolean z5 = i4 == 4;
            Object objK5 = z92Var.K();
            if (z5 || objK5 == wz7Var) {
                objK5 = new hd(sdVar, (byte) 8);
                z92Var.g0(objK5);
            }
            b91.g(new rx4[]{rx4VarA, rx4VarA2, rx4VarA3, rx4VarA4, rx4VarA5, rx4VarA6, rx4VarA7, rx4VarA8, rx4VarA9, rx4VarA10, rx4VarA11, rx4VarC, rx4VarA12, rx4VarC2, rx4VarC3, rx4VarC4, rx4VarA13, rx4VarA14, rx4VarA15, w.c((k82) objK5), g.a(sdVar.getGraphicsContext()), fh3.a.a(sdVar.getRetainedValuesStore()), o.a(sdVar.getLocaleList())}, mv0Var, z92Var, ((i3 >> 3) & 112) | 8);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new yx0(q84Var, es3Var, mv0Var, i2, (byte) 0);
        }
    }

    public static final void b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}
