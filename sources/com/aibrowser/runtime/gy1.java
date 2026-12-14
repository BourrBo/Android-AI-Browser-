package com.aibrowser.runtime;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class gy1 {
    public static final /* synthetic */ int c = 0;
    public final ju5 a = ju5.f();
    public boolean b;

    static {
        new gy1(0);
    }

    public gy1(int i) {
        a();
        a();
    }

    public static void b(bs0 bs0Var, sx6 sx6Var, int i, Object obj) {
        if (sx6Var == sx6.n) {
            bs0Var.B(i, 3);
            ((e1) obj).b(bs0Var);
            bs0Var.B(i, 4);
        }
        bs0Var.B(i, sx6Var.l);
        switch (sx6Var.ordinal()) {
            case 0:
                bs0Var.u(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                bs0Var.s(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                bs0Var.F(((Long) obj).longValue());
                break;
            case 3:
                bs0Var.F(((Long) obj).longValue());
                break;
            case 4:
                bs0Var.w(((Integer) obj).intValue());
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                bs0Var.u(((Long) obj).longValue());
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                bs0Var.s(((Integer) obj).intValue());
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                bs0Var.m(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                if (!(obj instanceof uf0)) {
                    bs0Var.A((String) obj);
                } else {
                    bs0Var.q((uf0) obj);
                }
                break;
            case lo8.a /* 9 */:
                ((e1) obj).b(bs0Var);
                break;
            case lo8.b /* 10 */:
                e1 e1Var = (e1) obj;
                bs0Var.D(((ra2) e1Var).a(null));
                e1Var.b(bs0Var);
                break;
            case 11:
                if (!(obj instanceof uf0)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    bs0Var.D(length);
                    bs0Var.n(bArr, 0, length);
                } else {
                    bs0Var.q((uf0) obj);
                }
                break;
            case lo8.c /* 12 */:
                bs0Var.D(((Integer) obj).intValue());
                break;
            case 13:
                bs0Var.w(((Integer) obj).intValue());
                break;
            case 14:
                bs0Var.s(((Integer) obj).intValue());
                break;
            case xb8.e /* 15 */:
                bs0Var.u(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                bs0Var.D((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                bs0Var.F((jLongValue >> 63) ^ (jLongValue << 1));
                break;
        }
    }

    public final void a() {
        if (this.b) {
            return;
        }
        ju5 ju5Var = this.a;
        int size = ju5Var.k.size();
        for (int i = 0; i < size; i++) {
            Map.Entry entryC = ju5Var.c(i);
            if (entryC.getValue() instanceof ra2) {
                ra2 ra2Var = (ra2) entryC.getValue();
                ra2Var.getClass();
                lx4 lx4Var = lx4.c;
                lx4Var.getClass();
                lx4Var.a(ra2Var.getClass()).c(ra2Var);
                ra2Var.h();
            }
        }
        if (!ju5Var.m) {
            if (ju5Var.k.size() > 0) {
                ju5Var.c(0).getKey().getClass();
                zu3.c();
                return;
            } else {
                Iterator it = ju5Var.d().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    zu3.c();
                    return;
                }
            }
        }
        if (!ju5Var.m) {
            ju5Var.l = ju5Var.l.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(ju5Var.l);
            ju5Var.o = ju5Var.o.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(ju5Var.o);
            ju5Var.m = true;
        }
        this.b = true;
    }

    public final Object clone() {
        gy1 gy1Var = new gy1();
        ju5 ju5Var = this.a;
        if (ju5Var.k.size() > 0) {
            Map.Entry entryC = ju5Var.c(0);
            ps4.w(entryC.getKey());
            entryC.getValue();
            throw null;
        }
        Iterator it = ju5Var.d().iterator();
        if (!it.hasNext()) {
            return gy1Var;
        }
        Map.Entry entry = (Map.Entry) it.next();
        ps4.w(entry.getKey());
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof gy1) {
            return this.a.equals(((gy1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public gy1() {
    }
}
