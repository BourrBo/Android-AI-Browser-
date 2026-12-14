package com.aibrowser.runtime;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fy1 {
    public static final fy1 c = new fy1(0);
    public final iu5 a = new iu5(16);
    public boolean b;

    public fy1(int i) {
        f();
    }

    public static int c(rx6 rx6Var, Object obj) {
        switch (rx6Var.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                return 8;
            case 1:
                ((Float) obj).getClass();
                return 4;
            case 2:
                return uq.j(((Long) obj).longValue());
            case 3:
                return uq.j(((Long) obj).longValue());
            case 4:
                return uq.f(((Integer) obj).intValue());
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                ((Long) obj).getClass();
                return 8;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                ((Integer) obj).getClass();
                return 4;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Boolean) obj).getClass();
                return 1;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                try {
                    byte[] bytes = ((String) obj).getBytes("UTF-8");
                    return uq.i(bytes.length) + bytes.length;
                } catch (UnsupportedEncodingException e) {
                    zu3.l("UTF-8 not supported.", e);
                    return 0;
                }
            case lo8.a /* 9 */:
                return ((d1) obj).b();
            case lo8.b /* 10 */:
                return uq.h((d1) obj);
            case 11:
                if (obj instanceof wf0) {
                    wf0 wf0Var = (wf0) obj;
                    return wf0Var.size() + uq.i(wf0Var.size());
                }
                byte[] bArr = (byte[]) obj;
                return uq.i(bArr.length) + bArr.length;
            case lo8.c /* 12 */:
                return uq.i(((Integer) obj).intValue());
            case 13:
                return obj instanceof ro2 ? uq.f(((ro2) obj).a()) : uq.f(((Integer) obj).intValue());
            case 14:
                ((Integer) obj).getClass();
                return 4;
            case xb8.e /* 15 */:
                ((Long) obj).getClass();
                return 8;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                return uq.i((iIntValue >> 31) ^ (iIntValue << 1));
            case 17:
                long jLongValue = ((Long) obj).longValue();
                return uq.j((jLongValue >> 63) ^ (jLongValue << 1));
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int d(oa2 oa2Var, Object obj) {
        rx6 rx6Var = oa2Var.l;
        short s = oa2Var.k;
        if (!oa2Var.m) {
            int iK = uq.k(s);
            if (rx6Var == rx6.o) {
                iK *= 2;
            }
            return c(rx6Var, obj) + iK;
        }
        int iC = 0;
        for (Object obj2 : (List) obj) {
            int iK2 = uq.k(s);
            if (rx6Var == rx6.o) {
                iK2 *= 2;
            }
            iC += c(rx6Var, obj2) + iK2;
        }
        return iC;
    }

    public static boolean e(Map.Entry entry) {
        oa2 oa2Var = (oa2) entry.getKey();
        if (oa2Var.l.k != tx6.t) {
            return true;
        }
        if (oa2Var.m) {
            Iterator it = ((List) entry.getValue()).iterator();
            while (it.hasNext()) {
                if (!((d1) it.next()).c()) {
                }
            }
            return true;
        }
        Object value = entry.getValue();
        if (!(value instanceof d1)) {
            lw.n("Wrong object type used with protocol message reflection.");
            return false;
        }
        if (((d1) value).c()) {
            return true;
        }
        return false;
    }

    public static Object h(yr0 yr0Var, rx6 rx6Var) {
        switch (rx6Var.ordinal()) {
            case 0:
                return Double.valueOf(Double.longBitsToDouble(yr0Var.j()));
            case 1:
                return Float.valueOf(Float.intBitsToFloat(yr0Var.i()));
            case 2:
                return Long.valueOf(yr0Var.l());
            case 3:
                return Long.valueOf(yr0Var.l());
            case 4:
                return Integer.valueOf(yr0Var.k());
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return Long.valueOf(yr0Var.j());
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return Integer.valueOf(yr0Var.i());
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return Boolean.valueOf(yr0Var.l() != 0);
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                int iK = yr0Var.k();
                int i = yr0Var.b;
                int i2 = yr0Var.d;
                if (iK > i - i2 || iK <= 0) {
                    return iK == 0 ? "" : new String(yr0Var.h(iK), "UTF-8");
                }
                String str = new String(yr0Var.a, i2, iK, "UTF-8");
                yr0Var.d += iK;
                return str;
            case lo8.a /* 9 */:
                lw.n("readPrimitiveField() cannot handle nested groups.");
                return null;
            case lo8.b /* 10 */:
                lw.n("readPrimitiveField() cannot handle embedded messages.");
                return null;
            case 11:
                return yr0Var.f();
            case lo8.c /* 12 */:
                return Integer.valueOf(yr0Var.k());
            case 13:
                lw.n("readPrimitiveField() cannot handle enums.");
                return null;
            case 14:
                return Integer.valueOf(yr0Var.i());
            case xb8.e /* 15 */:
                return Long.valueOf(yr0Var.j());
            case 16:
                int iK2 = yr0Var.k();
                return Integer.valueOf((-(iK2 & 1)) ^ (iK2 >>> 1));
            case 17:
                long jL = yr0Var.l();
                return Long.valueOf((-(jL & 1)) ^ (jL >>> 1));
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001b  */
    public static void j(rx6 rx6Var, Object obj) {
        obj.getClass();
        boolean z = true;
        boolean z2 = false;
        switch (rx6Var.k.ordinal()) {
            case 0:
                z2 = obj instanceof Integer;
                break;
            case 1:
                z2 = obj instanceof Long;
                break;
            case 2:
                z2 = obj instanceof Float;
                break;
            case 3:
                z2 = obj instanceof Double;
                break;
            case 4:
                z2 = obj instanceof Boolean;
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                z2 = obj instanceof String;
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                if (!(obj instanceof wf0) && !(obj instanceof byte[])) {
                    z = false;
                }
                z2 = z;
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                if (!(obj instanceof Integer) && !(obj instanceof ro2)) {
                    z = false;
                }
                z2 = z;
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                z2 = obj instanceof d1;
                break;
        }
        if (z2) {
            return;
        }
        lw.n("Wrong object type used with protocol message reflection.");
    }

    public static void k(uq uqVar, rx6 rx6Var, Object obj) {
        switch (rx6Var.ordinal()) {
            case 0:
                double dDoubleValue = ((Double) obj).doubleValue();
                uqVar.getClass();
                uqVar.H(Double.doubleToRawLongBits(dDoubleValue));
                break;
            case 1:
                float fFloatValue = ((Float) obj).floatValue();
                uqVar.getClass();
                uqVar.G(Float.floatToRawIntBits(fFloatValue));
                break;
            case 2:
                uqVar.J(((Long) obj).longValue());
                break;
            case 3:
                uqVar.J(((Long) obj).longValue());
                break;
            case 4:
                uqVar.A(((Integer) obj).intValue());
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                uqVar.H(((Long) obj).longValue());
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                uqVar.G(((Integer) obj).intValue());
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                uqVar.D(((Boolean) obj).booleanValue() ? 1 : 0);
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                uqVar.getClass();
                byte[] bytes = ((String) obj).getBytes("UTF-8");
                uqVar.I(bytes.length);
                uqVar.F(bytes);
                break;
            case lo8.a /* 9 */:
                uqVar.getClass();
                ((d1) obj).f(uqVar);
                break;
            case lo8.b /* 10 */:
                uqVar.C((d1) obj);
                break;
            case 11:
                if (!(obj instanceof wf0)) {
                    byte[] bArr = (byte[]) obj;
                    uqVar.getClass();
                    uqVar.I(bArr.length);
                    uqVar.F(bArr);
                } else {
                    wf0 wf0Var = (wf0) obj;
                    uqVar.getClass();
                    uqVar.I(wf0Var.size());
                    uqVar.E(wf0Var);
                }
                break;
            case lo8.c /* 12 */:
                uqVar.I(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof ro2)) {
                    uqVar.A(((Integer) obj).intValue());
                } else {
                    uqVar.A(((ro2) obj).a());
                }
                break;
            case 14:
                uqVar.G(((Integer) obj).intValue());
                break;
            case xb8.e /* 15 */:
                uqVar.H(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                uqVar.I((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                uqVar.J((jLongValue >> 63) ^ (jLongValue << 1));
                break;
        }
    }

    public final void a(oa2 oa2Var, Object obj) {
        List arrayList;
        if (!oa2Var.m) {
            lw.n("addRepeatedField() can only be called on repeated fields.");
            return;
        }
        j(oa2Var.l, obj);
        iu5 iu5Var = this.a;
        Object obj2 = iu5Var.get(oa2Var);
        if (obj2 == null) {
            arrayList = new ArrayList();
            iu5Var.put(oa2Var, arrayList);
        } else {
            arrayList = (List) obj2;
        }
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final fy1 clone() {
        iu5 iu5Var;
        fy1 fy1Var = new fy1();
        int i = 0;
        while (true) {
            iu5Var = this.a;
            if (i >= iu5Var.l.size()) {
                break;
            }
            Map.Entry entry = (Map.Entry) iu5Var.l.get(i);
            fy1Var.i((oa2) entry.getKey(), entry.getValue());
            i++;
        }
        for (Map.Entry entry2 : iu5Var.c()) {
            fy1Var.i((oa2) entry2.getKey(), entry2.getValue());
        }
        return fy1Var;
    }

    public final void f() {
        if (this.b) {
            return;
        }
        iu5 iu5Var = this.a;
        if (!iu5Var.n) {
            for (int i = 0; i < iu5Var.l.size(); i++) {
                Map.Entry entry = (Map.Entry) iu5Var.l.get(i);
                if (((oa2) entry.getKey()).m) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
            for (Map.Entry entry2 : iu5Var.c()) {
                if (((oa2) entry2.getKey()).m) {
                    entry2.setValue(Collections.unmodifiableList((List) entry2.getValue()));
                }
            }
        }
        if (!iu5Var.n) {
            iu5Var.m = iu5Var.m.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(iu5Var.m);
            iu5Var.n = true;
        }
        this.b = true;
    }

    public final void g(Map.Entry entry) {
        oa2 oa2Var = (oa2) entry.getKey();
        Object value = entry.getValue();
        boolean z = oa2Var.m;
        iu5 iu5Var = this.a;
        if (z) {
            Object arrayList = iu5Var.get(oa2Var);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            for (Object obj : (List) value) {
                List list = (List) arrayList;
                if (obj instanceof byte[]) {
                    byte[] bArr = (byte[]) obj;
                    byte[] bArr2 = new byte[bArr.length];
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    obj = bArr2;
                }
                list.add(obj);
            }
            iu5Var.put(oa2Var, arrayList);
            return;
        }
        if (oa2Var.l.k != tx6.t) {
            if (value instanceof byte[]) {
                byte[] bArr3 = (byte[]) value;
                byte[] bArr4 = new byte[bArr3.length];
                System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
                value = bArr4;
            }
            iu5Var.put(oa2Var, value);
            return;
        }
        Object obj2 = iu5Var.get(oa2Var);
        if (obj2 != null) {
            iu5Var.put(oa2Var, ((d1) obj2).e().f((qa2) ((d1) value)).d());
            return;
        }
        if (value instanceof byte[]) {
            byte[] bArr5 = (byte[]) value;
            byte[] bArr6 = new byte[bArr5.length];
            System.arraycopy(bArr5, 0, bArr6, 0, bArr5.length);
            value = bArr6;
        }
        iu5Var.put(oa2Var, value);
    }

    public final void i(oa2 oa2Var, Object obj) {
        boolean z = oa2Var.m;
        rx6 rx6Var = oa2Var.l;
        if (!z) {
            j(rx6Var, obj);
        } else {
            if (!(obj instanceof List)) {
                lw.n("Wrong object type used with protocol message reflection.");
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                j(rx6Var, it.next());
            }
            obj = arrayList;
        }
        this.a.put(oa2Var, obj);
    }

    public fy1() {
    }
}
