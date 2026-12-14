package com.aibrowser.runtime;

import java.net.ProtocolException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class s5 implements hd1 {
    public final /* synthetic */ byte a;

    @Override // com.aibrowser.runtime.hd1
    public final void c(ld1 ld1Var, Object obj) {
        switch (this.a) {
            case 0:
                bo boVar = (bo) obj;
                ld1Var.getClass();
                boVar.getClass();
                ld1Var.q("ANY", boVar.a, boVar.b, new v(ld1Var, boVar, (byte) 1));
                break;
            default:
                long jLongValue = ((Number) obj).longValue();
                ld1Var.getClass();
                if (-631152000000L <= jLongValue && jLongValue < 2524608000000L) {
                    u5.k.c(ld1Var, Long.valueOf(jLongValue));
                } else {
                    u5.l.c(ld1Var, Long.valueOf(jLongValue));
                }
                break;
        }
    }

    @Override // com.aibrowser.runtime.hd1
    public final boolean d(id1 id1Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return u5.k.d(id1Var) || u5.l.d(id1Var);
        }
    }

    @Override // com.aibrowser.runtime.hd1
    public final Object e(kd1 kd1Var) throws ProtocolException {
        long jLongValue;
        switch (this.a) {
            case 0:
                kd1Var.getClass();
                ArrayList arrayList = kd1Var.e;
                if (kd1Var.c() == null) {
                    throw new ProtocolException("expected a value");
                }
                id1 id1Var = kd1Var.g;
                id1Var.getClass();
                long j = id1Var.d;
                kd1Var.g = null;
                long j2 = kd1Var.c;
                boolean z = kd1Var.f;
                long jA = j != -1 ? kd1Var.a() + j : -1L;
                if (j2 != -1 && jA > j2) {
                    throw new ProtocolException("enclosed object too large");
                }
                kd1Var.c = jA;
                kd1Var.f = id1Var.c;
                arrayList.add("ANY");
                try {
                    return new bo(id1Var.a, id1Var.b, id1Var.c, id1Var.d, kd1Var.b.j(kd1Var.b()));
                } finally {
                    kd1Var.g = null;
                    kd1Var.c = j2;
                    kd1Var.f = z;
                    arrayList.remove(arrayList.size() - 1);
                }
            default:
                kd1Var.getClass();
                id1 id1VarC = kd1Var.c();
                if (id1VarC == null) {
                    throw new ProtocolException("expected time but was exhausted at " + kd1Var);
                }
                long j3 = id1VarC.b;
                int i = id1VarC.a;
                b20 b20Var = u5.k;
                if (i == b20Var.b && j3 == b20Var.c) {
                    jLongValue = ((Number) b20Var.e(kd1Var)).longValue();
                } else {
                    b20 b20Var2 = u5.l;
                    if (i != b20Var2.b || j3 != b20Var2.c) {
                        bv1.l("expected time but was ", id1VarC, kd1Var);
                        return null;
                    }
                    jLongValue = ((Number) b20Var2.e(kd1Var)).longValue();
                }
                return Long.valueOf(jLongValue);
        }
    }
}
