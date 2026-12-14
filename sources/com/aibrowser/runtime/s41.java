package com.aibrowser.runtime;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class s41 extends ne8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Serializable c;

    public s41(m15 m15Var, k82 k82Var) {
        this.a = (byte) 1;
        this.c = m15Var;
        this.b = k82Var;
    }

    @Override // com.aibrowser.runtime.ne8
    public void a(Object obj) {
        switch (this.a) {
            case 1:
                ck0 ck0Var = (ck0) obj;
                ck0Var.getClass();
                m15 m15Var = (m15) this.c;
                if (m15Var.k == null && ((Boolean) ((k82) this.b).A(ck0Var)).booleanValue()) {
                    m15Var.k = ck0Var;
                    break;
                }
                break;
        }
    }

    @Override // com.aibrowser.runtime.ne8
    public final boolean b(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                boolean[] zArr = (boolean[]) obj3;
                if (((Boolean) ((k82) obj2).A(obj)).booleanValue()) {
                    zArr[0] = true;
                }
                return !zArr[0];
            case 1:
                ((ck0) obj).getClass();
                return ((m15) obj3).k == null;
            default:
                uq3 uq3Var = (uq3) obj;
                m15 m15Var = (m15) obj3;
                uq3Var.getClass();
                String str = (String) obj2;
                String str2 = os2.a;
                aq0 aq0VarH = os2.h(tf1.g(uq3Var).a);
                String str3 = (aq0VarH != null ? iw2.c(aq0VarH) : kf8.a(uq3Var, vj8.y)) + '.' + str;
                if (fw2.b.contains(str3)) {
                    m15Var.k = bw2.k;
                } else if (fw2.d.contains(str3)) {
                    m15Var.k = bw2.l;
                } else if (fw2.c.contains(str3)) {
                    m15Var.k = bw2.m;
                } else if (fw2.a.contains(str3)) {
                    m15Var.k = bw2.o;
                }
                return m15Var.k == null;
        }
    }

    @Override // com.aibrowser.runtime.ne8
    public final Object c() {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return Boolean.valueOf(((boolean[]) obj)[0]);
            case 1:
                return (ck0) ((m15) obj).k;
            default:
                bw2 bw2Var = (bw2) ((m15) obj).k;
                return bw2Var == null ? bw2.n : bw2Var;
        }
    }

    public /* synthetic */ s41(Object obj, Serializable serializable, byte b) {
        this.a = b;
        this.b = obj;
        this.c = serializable;
    }
}
