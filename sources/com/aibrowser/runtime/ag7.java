package com.aibrowser.runtime;

import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ag7 {
    public static final ag7 c = new ag7(0);
    public final mh7 a = new mh7();
    public boolean b;

    public ag7(int i) {
        d();
        d();
    }

    public static int a(vh7 vh7Var, int i, Object obj) {
        int iC;
        int iB;
        int iB2 = wf7.b(i << 3);
        if (vh7Var == vh7.o) {
            Charset charset = rg7.a;
            iB2 += iB2;
        }
        wh7 wh7Var = wh7.k;
        int iC2 = 4;
        switch (vh7Var.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                iC2 = 8;
                return iB2 + iC2;
            case 1:
                ((Float) obj).getClass();
                return iB2 + iC2;
            case 2:
                iC2 = wf7.c(((Long) obj).longValue());
                return iB2 + iC2;
            case 3:
                iC2 = wf7.c(((Long) obj).longValue());
                return iB2 + iC2;
            case 4:
                iC2 = wf7.c(((Integer) obj).intValue());
                return iB2 + iC2;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                ((Long) obj).getClass();
                iC2 = 8;
                return iB2 + iC2;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                ((Integer) obj).getClass();
                return iB2 + iC2;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Boolean) obj).getClass();
                iC2 = 1;
                return iB2 + iC2;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                if (obj instanceof vf7) {
                    iC = ((vf7) obj).c();
                    iB = wf7.b(iC);
                    iC2 = iB + iC;
                } else {
                    iC2 = wf7.a((String) obj);
                }
                return iB2 + iC2;
            case lo8.a /* 9 */:
                iC2 = ((kg7) ((nf7) obj)).j();
                return iB2 + iC2;
            case lo8.b /* 10 */:
                iC = ((kg7) ((nf7) obj)).j();
                iB = wf7.b(iC);
                iC2 = iB + iC;
                return iB2 + iC2;
            case 11:
                if (obj instanceof vf7) {
                    iC = ((vf7) obj).c();
                    iB = wf7.b(iC);
                } else {
                    iC = ((byte[]) obj).length;
                    iB = wf7.b(iC);
                }
                iC2 = iB + iC;
                return iB2 + iC2;
            case lo8.c /* 12 */:
                iC2 = wf7.b(((Integer) obj).intValue());
                return iB2 + iC2;
            case 13:
                iC2 = wf7.c(((Integer) obj).intValue());
                return iB2 + iC2;
            case 14:
                ((Integer) obj).getClass();
                return iB2 + iC2;
            case xb8.e /* 15 */:
                ((Long) obj).getClass();
                iC2 = 8;
                return iB2 + iC2;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                iC2 = wf7.b((iIntValue >> 31) ^ (iIntValue + iIntValue));
                return iB2 + iC2;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                iC2 = wf7.c((jLongValue >> 63) ^ (jLongValue + jLongValue));
                return iB2 + iC2;
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static void e(wf7 wf7Var, vh7 vh7Var, int i, Object obj) {
        if (vh7Var == vh7.o) {
            Charset charset = rg7.a;
            wf7Var.n(i, 3);
            ((kg7) ((nf7) obj)).h(wf7Var);
            wf7Var.n(i, 4);
            return;
        }
        wf7Var.n(i, vh7Var.l);
        wh7 wh7Var = wh7.k;
        switch (vh7Var.ordinal()) {
            case 0:
                wf7Var.j(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                wf7Var.h(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                wf7Var.r(((Long) obj).longValue());
                break;
            case 3:
                wf7Var.r(((Long) obj).longValue());
                break;
            case 4:
                wf7Var.l(((Integer) obj).intValue());
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                wf7Var.j(((Long) obj).longValue());
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                wf7Var.h(((Integer) obj).intValue());
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                wf7Var.d(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                if (!(obj instanceof vf7)) {
                    wf7Var.m((String) obj);
                } else {
                    wf7Var.f((vf7) obj);
                }
                break;
            case lo8.a /* 9 */:
                ((kg7) ((nf7) obj)).h(wf7Var);
                break;
            case lo8.b /* 10 */:
                kg7 kg7Var = (kg7) ((nf7) obj);
                wf7Var.p(kg7Var.j());
                kg7Var.h(wf7Var);
                break;
            case 11:
                if (!(obj instanceof vf7)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    wf7Var.p(length);
                    wf7Var.e(length, bArr);
                } else {
                    wf7Var.f((vf7) obj);
                }
                break;
            case lo8.c /* 12 */:
                wf7Var.p(((Integer) obj).intValue());
                break;
            case 13:
                wf7Var.l(((Integer) obj).intValue());
                break;
            case 14:
                wf7Var.h(((Integer) obj).intValue());
                break;
            case xb8.e /* 15 */:
                wf7Var.j(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                wf7Var.p((iIntValue >> 31) ^ (iIntValue + iIntValue));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                wf7Var.r((jLongValue >> 63) ^ (jLongValue + jLongValue));
                break;
        }
    }

    public static boolean h(Map.Entry entry) {
        throw null;
    }

    public static final int i(Map.Entry entry) {
        entry.getValue();
        throw null;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ag7 clone() {
        ag7 ag7Var = new ag7();
        mh7 mh7Var = this.a;
        if (mh7Var.l > 0) {
            ((ig7) mh7Var.c(0).k).getClass();
            throw null;
        }
        Iterator it = mh7Var.a().iterator();
        if (!it.hasNext()) {
            return ag7Var;
        }
        Map.Entry entry = (Map.Entry) it.next();
        ig7 ig7Var = (ig7) entry.getKey();
        entry.getValue();
        ig7Var.getClass();
        throw null;
    }

    public final Iterator c() {
        mh7 mh7Var = this.a;
        return mh7Var.isEmpty() ? Collections.emptyIterator() : ((ww) mh7Var.entrySet()).iterator();
    }

    public final void d() {
        if (this.b) {
            return;
        }
        mh7 mh7Var = this.a;
        int i = mh7Var.l;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = mh7Var.c(i2).l;
            if (obj instanceof kg7) {
                kg7 kg7Var = (kg7) obj;
                kg7Var.getClass();
                gh7.c.a(kg7Var.getClass()).e(kg7Var);
                kg7Var.c();
            }
        }
        if (!mh7Var.n) {
            for (int i3 = 0; i3 < mh7Var.l; i3++) {
                ((ig7) mh7Var.c(i3).k).getClass();
            }
            Iterator it = mh7Var.a().iterator();
            while (it.hasNext()) {
                ((ig7) ((Map.Entry) it.next()).getKey()).getClass();
            }
        }
        if (!mh7Var.n) {
            mh7Var.m = mh7Var.m.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(mh7Var.m);
            mh7Var.p = mh7Var.p.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(mh7Var.p);
            mh7Var.n = true;
        }
        this.b = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ag7) {
            return this.a.equals(((ag7) obj).a);
        }
        return false;
    }

    public final boolean f() {
        mh7 mh7Var = this.a;
        int i = mh7Var.l;
        for (int i2 = 0; i2 < i; i2++) {
            if (!h(mh7Var.c(i2))) {
                return false;
            }
        }
        Iterator it = mh7Var.a().iterator();
        while (it.hasNext()) {
            if (!h((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final void g(Map.Entry entry) {
        ig7 ig7Var = (ig7) entry.getKey();
        entry.getValue();
        ig7Var.getClass();
        throw null;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public ag7() {
    }
}
