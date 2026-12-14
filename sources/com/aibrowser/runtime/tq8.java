package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class tq8 {
    /* JADX WARN: Code duplicated, block: B:34:0x00a4  */
    /* JADX WARN: Multi-variable type inference failed */
    public static String a(e92 e92Var, int i) {
        String strB;
        zk0 zk0Var = zk0.m;
        boolean z = (i & 1) != 0;
        boolean z2 = (i & 2) != 0;
        e92Var.getClass();
        StringBuilder sb = new StringBuilder();
        if (z2) {
            if (e92Var instanceof xz0) {
                strB = "<init>";
            } else {
                strB = ((g91) e92Var).getName().b();
                strB.getClass();
            }
            sb.append(strB);
        }
        sb.append("(");
        e73 e73VarU = e92Var.U();
        if (e73VarU != null) {
            s43 type = e73VarU.getType();
            type.getClass();
            sb.append((zx2) kf8.b(type, rj6.i, zk0Var));
        }
        Iterator it = e92Var.K().iterator();
        while (it.hasNext()) {
            s43 type2 = ((up6) it.next()).getType();
            type2.getClass();
            sb.append((zx2) kf8.b(type2, rj6.i, zk0Var));
        }
        sb.append(")");
        if (z) {
            if (e92Var instanceof xz0) {
                sb.append("V");
            } else {
                s43 s43VarK = e92Var.k();
                s43VarK.getClass();
                cv3 cv3Var = y23.e;
                if (y23.E(s43VarK, dy5.d)) {
                    s43 s43VarK2 = e92Var.k();
                    s43VarK2.getClass();
                    if (!lk6.e(s43VarK2) && !(e92Var instanceof vu4)) {
                        sb.append("V");
                    }
                }
                s43 s43VarK3 = e92Var.k();
                s43VarK3.getClass();
                sb.append((zx2) kf8.b(s43VarK3, rj6.i, zk0Var));
            }
        }
        return sb.toString();
    }

    public static final String b(ak0 ak0Var) {
        if (!rf1.m(ak0Var)) {
            f91 f91VarQ = ak0Var.q();
            uq3 uq3Var = f91VarQ instanceof uq3 ? (uq3) f91VarQ : null;
            if (uq3Var != null && !uq3Var.getName().l) {
                ak0 ak0VarS0 = ak0Var.s0();
                ur5 ur5Var = ak0VarS0 instanceof ur5 ? (ur5) ak0VarS0 : null;
                if (ur5Var != null) {
                    String strA = a(ur5Var, 3);
                    String str = os2.a;
                    aq0 aq0VarH = os2.h(tf1.g(uq3Var).a);
                    return (aq0VarH != null ? iw2.c(aq0VarH) : kf8.a(uq3Var, vj8.y)) + '.' + strA;
                }
            }
        }
        return null;
    }
}
