package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@tn5
public final class qr {
    public static final pr Companion = new pr();
    public static final b73[] h;
    public final int a;
    public final bt b;
    public final ts c;
    public final boolean d;
    public final xu e;
    public final int f;
    public final long g;

    static {
        t6 t6Var = new t6((byte) 10);
        fc3 fc3Var = fc3.k;
        h = new b73[]{null, hw2.t(fc3Var, t6Var), null, null, hw2.t(fc3Var, new t6((byte) 11)), null, null};
    }

    public /* synthetic */ qr(int i, int i2, bt btVar, ts tsVar, boolean z, xu xuVar, int i3, long j) {
        this.a = (i & 1) == 0 ? 1 : i2;
        if ((i & 2) == 0) {
            this.b = bt.l;
        } else {
            this.b = btVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = tsVar;
        }
        if ((i & 8) == 0) {
            this.d = false;
        } else {
            this.d = z;
        }
        if ((i & 16) == 0) {
            this.e = xu.n;
        } else {
            this.e = xuVar;
        }
        if ((i & 32) == 0) {
            this.f = 0;
        } else {
            this.f = i3;
        }
        if ((i & 64) == 0) {
            this.g = 0L;
        } else {
            this.g = j;
        }
    }

    public static qr a(qr qrVar, ts tsVar, boolean z, xu xuVar, int i, long j, int i2) {
        bt btVar = bt.m;
        int i3 = qrVar.a;
        if ((i2 & 2) != 0) {
            btVar = qrVar.b;
        }
        bt btVar2 = btVar;
        if ((i2 & 4) != 0) {
            tsVar = qrVar.c;
        }
        ts tsVar2 = tsVar;
        if ((i2 & 8) != 0) {
            z = qrVar.d;
        }
        boolean z2 = z;
        if ((i2 & 16) != 0) {
            xuVar = qrVar.e;
        }
        xu xuVar2 = xuVar;
        if ((i2 & 32) != 0) {
            i = qrVar.f;
        }
        int i4 = i;
        long j2 = (i2 & 64) != 0 ? qrVar.g : j;
        qrVar.getClass();
        btVar2.getClass();
        xuVar2.getClass();
        return new qr(i3, btVar2, tsVar2, z2, xuVar2, i4, j2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qr)) {
            return false;
        }
        qr qrVar = (qr) obj;
        return this.a == qrVar.a && this.b == qrVar.b && qp2.o(this.c, qrVar.c) && this.d == qrVar.d && this.e == qrVar.e && this.f == qrVar.f && this.g == qrVar.g;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31;
        ts tsVar = this.c;
        return Long.hashCode(this.g) + ps4.b(this.f, (this.e.hashCode() + gt2.f((iHashCode + (tsVar == null ? 0 : tsVar.hashCode())) * 31, 31, this.d)) * 31, 31);
    }

    public final String toString() {
        return "AppLockAggregate(schemaVersion=" + this.a + ", mode=" + this.b + ", credential=" + this.c + ", quickUnlockEnabled=" + this.d + ", timeout=" + this.e + ", failedPasswordAttempts=" + this.f + ", cooldownUntilEpochMillis=" + this.g + ")";
    }

    public qr(int i, bt btVar, ts tsVar, boolean z, xu xuVar, int i2, long j) {
        btVar.getClass();
        xuVar.getClass();
        this.a = i;
        this.b = btVar;
        this.c = tsVar;
        this.d = z;
        this.e = xuVar;
        this.f = i2;
        this.g = j;
    }

    public /* synthetic */ qr(bt btVar, ts tsVar, boolean z, xu xuVar, int i) {
        this(1, (i & 2) != 0 ? bt.l : btVar, (i & 4) != 0 ? null : tsVar, (i & 8) != 0 ? false : z, (i & 16) != 0 ? xu.n : xuVar, 0, 0L);
    }
}
