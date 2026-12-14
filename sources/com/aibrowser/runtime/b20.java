package com.aibrowser.runtime;

import java.net.ProtocolException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class b20 implements hd1 {
    public final String a;
    public final int b;
    public final long c;
    public final a20 d;
    public final boolean e;
    public final Object f;
    public final boolean g;

    public b20(String str, int i, long j, a20 a20Var, boolean z, Object obj, boolean z2) {
        this.a = str;
        this.b = i;
        this.c = j;
        this.d = a20Var;
        this.e = z;
        this.f = obj;
        this.g = z2;
        if (i < 0) {
            lw.n("Failed requirement.");
            throw null;
        }
        if (j >= 0) {
            return;
        }
        lw.n("Failed requirement.");
        throw null;
    }

    public static b20 f(b20 b20Var, long j, Object obj, int i) {
        String str = b20Var.a;
        int i2 = (i & 2) != 0 ? b20Var.b : 128;
        if ((i & 4) != 0) {
            j = b20Var.c;
        }
        long j2 = j;
        a20 a20Var = b20Var.d;
        boolean z = (i & 16) != 0 ? b20Var.e : true;
        if ((i & 32) != 0) {
            obj = b20Var.f;
        }
        Object obj2 = obj;
        boolean z2 = (i & 64) != 0 ? b20Var.g : true;
        b20Var.getClass();
        str.getClass();
        a20Var.getClass();
        return new b20(str, i2, j2, a20Var, z, obj2, z2);
    }

    public static b20 h(b20 b20Var, long j) {
        b20Var.getClass();
        return f(b20Var, j, null, 121);
    }

    @Override // com.aibrowser.runtime.hd1
    public final void c(ld1 ld1Var, Object obj) {
        ld1Var.getClass();
        if (this.g) {
            ArrayList arrayList = (ArrayList) ld1Var.d;
            arrayList.set(arrayList.size() - 1, obj);
        }
        if (this.e && qp2.o(obj, this.f)) {
            return;
        }
        ld1Var.q(this.a, this.b, this.c, new p6(this, ld1Var, obj, (byte) 4));
    }

    @Override // com.aibrowser.runtime.hd1
    public final boolean d(id1 id1Var) {
        return id1Var.a == this.b && id1Var.b == this.c;
    }

    @Override // com.aibrowser.runtime.hd1
    public final Object e(kd1 kd1Var) throws ProtocolException {
        kd1Var.getClass();
        ArrayList arrayList = kd1Var.e;
        id1 id1VarC = kd1Var.c();
        if (id1VarC == null || id1VarC.a != this.b || id1VarC.b != this.c) {
            if (this.e) {
                return this.f;
            }
            throw new ProtocolException("expected " + this + " but was " + id1VarC + " at " + kd1Var);
        }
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
        String str = this.a;
        if (str != null) {
            arrayList.add(str);
        }
        try {
            Object objB0 = this.d.b0(kd1Var);
            if (jA != -1 && kd1Var.a() > jA) {
                throw new ProtocolException("unexpected byte count at " + kd1Var);
            }
            kd1Var.g = null;
            kd1Var.c = j2;
            kd1Var.f = z;
            if (str != null) {
                arrayList.remove(arrayList.size() - 1);
            }
            if (this.g) {
                ArrayList arrayList2 = kd1Var.d;
                arrayList2.set(arrayList2.size() - 1, objB0);
            }
            return objB0;
        } catch (Throwable th) {
            kd1Var.g = null;
            kd1Var.c = j2;
            kd1Var.f = z;
            if (str != null) {
                arrayList.remove(arrayList.size() - 1);
            }
            throw th;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b20)) {
            return false;
        }
        b20 b20Var = (b20) obj;
        return qp2.o(this.a, b20Var.a) && this.b == b20Var.b && this.c == b20Var.c && qp2.o(this.d, b20Var.d) && this.e == b20Var.e && qp2.o(this.f, b20Var.f) && this.g == b20Var.g;
    }

    public final b20 g(Object obj) {
        return f(this, 0L, obj, 79);
    }

    public final int hashCode() {
        int iF = gt2.f((this.d.hashCode() + gt2.g(this.c, ps4.b(this.b, this.a.hashCode() * 31, 31), 31)) * 31, 31, this.e);
        Object obj = this.f;
        return Boolean.hashCode(this.g) + ((iF + (obj == null ? 0 : obj.hashCode())) * 31);
    }

    public final String toString() {
        return this.a + " [" + this.b + '/' + this.c + ']';
    }
}
