package com.aibrowser.runtime;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class lx4 {
    public static final lx4 c = new lx4();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final d45 a = new d45((byte) 2);

    public final ld5 a(Class cls) {
        pw1 pw1Var;
        ld5 ld5VarW;
        Class cls2;
        uo2.a("messageType", cls);
        ConcurrentHashMap concurrentHashMap = this.b;
        ld5 ld5Var = (ld5) concurrentHashMap.get(cls);
        if (ld5Var != null) {
            return ld5Var;
        }
        Class cls3 = od5.a;
        if (!ra2.class.isAssignableFrom(cls) && (cls2 = od5.a) != null && !cls2.isAssignableFrom(cls)) {
            lw.n("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        wy4 wy4VarA = ((qk3) this.a.l).a(cls);
        if ((wy4VarA.d & 2) == 2) {
            if (ra2.class.isAssignableFrom(cls)) {
                ld5VarW = mo3.j(od5.c, qw1.a, wy4VarA.a);
            } else {
                rm6 rm6Var = od5.b;
                pw1 pw1Var2 = qw1.b;
                if (pw1Var2 == null) {
                    lw.r("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                ld5VarW = mo3.j(rm6Var, pw1Var2, wy4VarA.a);
            }
        } else if (ra2.class.isAssignableFrom(cls)) {
            ld5VarW = lo3.w(wy4VarA, yy3.b, gf3.b, od5.c, ps4.x(wy4VarA.a()) != 1 ? qw1.a : null, gl3.b);
        } else {
            xy3 xy3Var = yy3.a;
            ff3 ff3Var = gf3.a;
            rm6 rm6Var2 = od5.b;
            if (ps4.x(wy4VarA.a()) != 1) {
                pw1 pw1Var3 = qw1.b;
                if (pw1Var3 == null) {
                    lw.r("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                pw1Var = pw1Var3;
            } else {
                pw1Var = null;
            }
            ld5VarW = lo3.w(wy4VarA, xy3Var, ff3Var, rm6Var2, pw1Var, gl3.a);
        }
        ld5 ld5Var2 = (ld5) concurrentHashMap.putIfAbsent(cls, ld5VarW);
        return ld5Var2 != null ? ld5Var2 : ld5VarW;
    }
}
