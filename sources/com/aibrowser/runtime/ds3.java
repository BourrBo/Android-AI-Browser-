package com.aibrowser.runtime;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import com.google.ai.edge.litertlm.R;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ds3 {
    public static final mv0 g;
    public static final mv0 h;
    public static final /* synthetic */ int q = 0;
    public static final /* synthetic */ int r = 0;
    public static final nw a = new nw((byte) 1);
    public static final nw b = new nw((byte) 0);
    public static final mw c = new mw();
    public static final wz7 d = new wz7((byte) 9);
    public static final hq3 e = new hq3((byte) 10);
    public static final lr0 f = new lr0((byte) 10);
    public static final hq3 i = new hq3((byte) 12);
    public static final nv5 j = new nv5("REMOVED_TASK", (byte) 6);
    public static final nv5 k = new nv5("CLOSED_EMPTY", (byte) 6);
    public static final vh l = new vh((byte) 2);
    public static final es3 m = new es3((byte) 14, false);
    public static final e75 n = new e75();
    public static final zk1 o = new zk1();
    public static final mh p = new mh(1022);

    static {
        final byte b2 = 0;
        g = new mv0(636288403, false, new r82() { // from class: com.aibrowser.runtime.rv0
            @Override // com.aibrowser.runtime.r82
            public final Object K(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                byte b3 = b2;
                nm6 nm6Var = nm6.a;
                z66 z66Var = (z66) obj;
                n66 n66Var = (n66) obj2;
                z72 z72Var = (z72) obj3;
                z92 z92Var = (z92) obj4;
                Integer num = (Integer) obj5;
                switch (b3) {
                    case 0:
                        int iIntValue = num.intValue();
                        int i2 = (iIntValue & 6) == 0 ? iIntValue | ((iIntValue & 8) == 0 ? z92Var.f(z66Var) : z92Var.h(z66Var) ? 4 : 2) : iIntValue;
                        if ((iIntValue & 48) == 0) {
                            i2 |= (iIntValue & 64) == 0 ? z92Var.f(n66Var) : z92Var.h(n66Var) ? 32 : 16;
                        }
                        if ((iIntValue & 384) == 0) {
                            i2 |= z92Var.h(z72Var) ? 256 : 128;
                        }
                        if (!z92Var.N(i2 & 1, (i2 & 1171) != 1170)) {
                            z92Var.Q();
                        } else {
                            qb1.c(z66Var, n66Var, z72Var, z92Var, i2 & 1022);
                        }
                        break;
                    default:
                        int iIntValue2 = num.intValue();
                        int i3 = (iIntValue2 & 6) == 0 ? iIntValue2 | ((iIntValue2 & 8) == 0 ? z92Var.f(z66Var) : z92Var.h(z66Var) ? 4 : 2) : iIntValue2;
                        if ((iIntValue2 & 48) == 0) {
                            i3 |= (iIntValue2 & 64) == 0 ? z92Var.f(n66Var) : z92Var.h(n66Var) ? 32 : 16;
                        }
                        if ((iIntValue2 & 384) == 0) {
                            i3 |= z92Var.h(z72Var) ? 256 : 128;
                        }
                        if (!z92Var.N(i3 & 1, (i3 & 1171) != 1170)) {
                            z92Var.Q();
                        } else {
                            qb1.c(z66Var, n66Var, z72Var, z92Var, i3 & 1022);
                        }
                        break;
                }
                return nm6Var;
            }
        });
        final byte b3 = 1;
        h = new mv0(-1357803046, false, new r82() { // from class: com.aibrowser.runtime.rv0
            @Override // com.aibrowser.runtime.r82
            public final Object K(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                byte b4 = b3;
                nm6 nm6Var = nm6.a;
                z66 z66Var = (z66) obj;
                n66 n66Var = (n66) obj2;
                z72 z72Var = (z72) obj3;
                z92 z92Var = (z92) obj4;
                Integer num = (Integer) obj5;
                switch (b4) {
                    case 0:
                        int iIntValue = num.intValue();
                        int i2 = (iIntValue & 6) == 0 ? iIntValue | ((iIntValue & 8) == 0 ? z92Var.f(z66Var) : z92Var.h(z66Var) ? 4 : 2) : iIntValue;
                        if ((iIntValue & 48) == 0) {
                            i2 |= (iIntValue & 64) == 0 ? z92Var.f(n66Var) : z92Var.h(n66Var) ? 32 : 16;
                        }
                        if ((iIntValue & 384) == 0) {
                            i2 |= z92Var.h(z72Var) ? 256 : 128;
                        }
                        if (!z92Var.N(i2 & 1, (i2 & 1171) != 1170)) {
                            z92Var.Q();
                        } else {
                            qb1.c(z66Var, n66Var, z72Var, z92Var, i2 & 1022);
                        }
                        break;
                    default:
                        int iIntValue2 = num.intValue();
                        int i3 = (iIntValue2 & 6) == 0 ? iIntValue2 | ((iIntValue2 & 8) == 0 ? z92Var.f(z66Var) : z92Var.h(z66Var) ? 4 : 2) : iIntValue2;
                        if ((iIntValue2 & 48) == 0) {
                            i3 |= (iIntValue2 & 64) == 0 ? z92Var.f(n66Var) : z92Var.h(n66Var) ? 32 : 16;
                        }
                        if ((iIntValue2 & 384) == 0) {
                            i3 |= z92Var.h(z72Var) ? 256 : 128;
                        }
                        if (!z92Var.N(i3 & 1, (i3 & 1171) != 1170)) {
                            z92Var.Q();
                        } else {
                            qb1.c(z66Var, n66Var, z72Var, z92Var, i3 & 1022);
                        }
                        break;
                }
                return nm6Var;
            }
        });
    }

    public static final int A(int i2, int i3) {
        return i2 << (((i3 % 10) * 3) + 1);
    }

    public static final Bundle B(gh4... gh4VarArr) {
        Bundle bundle = new Bundle(gh4VarArr.length);
        for (gh4 gh4Var : gh4VarArr) {
            String str = (String) gh4Var.k;
            Object obj = gh4Var.l;
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                bundle.putByte(str, ((Number) obj).byteValue());
            } else if (obj instanceof Character) {
                bundle.putChar(str, ((Character) obj).charValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Number) obj).doubleValue());
            } else if (obj instanceof Float) {
                bundle.putFloat(str, ((Number) obj).floatValue());
            } else if (obj instanceof Integer) {
                bundle.putInt(str, ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Number) obj).longValue());
            } else if (obj instanceof Short) {
                bundle.putShort(str, ((Number) obj).shortValue());
            } else if (obj instanceof Bundle) {
                bundle.putBundle(str, (Bundle) obj);
            } else if (obj instanceof CharSequence) {
                bundle.putCharSequence(str, (CharSequence) obj);
            } else if (obj instanceof Parcelable) {
                bundle.putParcelable(str, (Parcelable) obj);
            } else if (obj instanceof boolean[]) {
                bundle.putBooleanArray(str, (boolean[]) obj);
            } else if (obj instanceof byte[]) {
                bundle.putByteArray(str, (byte[]) obj);
            } else if (obj instanceof char[]) {
                bundle.putCharArray(str, (char[]) obj);
            } else if (obj instanceof double[]) {
                bundle.putDoubleArray(str, (double[]) obj);
            } else if (obj instanceof float[]) {
                bundle.putFloatArray(str, (float[]) obj);
            } else if (obj instanceof int[]) {
                bundle.putIntArray(str, (int[]) obj);
            } else if (obj instanceof long[]) {
                bundle.putLongArray(str, (long[]) obj);
            } else if (obj instanceof short[]) {
                bundle.putShortArray(str, (short[]) obj);
            } else if (obj instanceof Object[]) {
                Class<?> componentType = obj.getClass().getComponentType();
                componentType.getClass();
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    bundle.putParcelableArray(str, (Parcelable[]) obj);
                } else if (String.class.isAssignableFrom(componentType)) {
                    bundle.putStringArray(str, (String[]) obj);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    bundle.putCharSequenceArray(str, (CharSequence[]) obj);
                } else {
                    if (!Serializable.class.isAssignableFrom(componentType)) {
                        lw.n(ps4.m("Illegal value array type ", componentType.getCanonicalName(), " for key \"", str, "\""));
                        return null;
                    }
                    bundle.putSerializable(str, (Serializable) obj);
                }
            } else if (obj instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) obj);
            } else if (obj instanceof IBinder) {
                bundle.putBinder(str, (IBinder) obj);
            } else if (obj instanceof Size) {
                bundle.putSize(str, (Size) obj);
            } else {
                if (!(obj instanceof SizeF)) {
                    lw.n(ps4.m("Illegal value type ", obj.getClass().getCanonicalName(), " for key \"", str, "\""));
                    return null;
                }
                bundle.putSizeF(str, (SizeF) obj);
            }
        }
        return bundle;
    }

    public static final float C(se4 se4Var, p53 p53Var) {
        return p53Var == p53.k ? se4Var.b(p53Var) : se4Var.d(p53Var);
    }

    public static final float D(se4 se4Var, p53 p53Var) {
        return p53Var == p53.k ? se4Var.d(p53Var) : se4Var.b(p53Var);
    }

    public static final void E(long j2, c74 c74Var) {
        if (c74Var == c74.k) {
            if (tz0.g(j2) != Integer.MAX_VALUE) {
                return;
            }
            ul2.c("Vertically scrollable component was measured with an infinity maximum height constraints, which is disallowed. One of the common reasons is nesting layouts like LazyColumn and Column(Modifier.verticalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyColumn scope. There could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.");
        } else {
            if (tz0.h(j2) != Integer.MAX_VALUE) {
                return;
            }
            ul2.c("Horizontally scrollable component was measured with an infinity maximum width constraints, which is disallowed. One of the common reasons is nesting layouts like LazyRow and Row(Modifier.horizontalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyRow scope. There could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.");
        }
    }

    public static final ku3 F(gt3 gt3Var, z92 z92Var, int i2) {
        Object objK = z92Var.K();
        wz7 wz7Var = dx0.a;
        if (objK == wz7Var) {
            objK = ip2.A(Boolean.FALSE);
            z92Var.g0(objK);
        }
        ku3 ku3Var = (ku3) objK;
        boolean z = (((i2 & 14) ^ 6) > 4 && z92Var.f(gt3Var)) || (i2 & 6) == 4;
        Object objK2 = z92Var.K();
        if (z || objK2 == wz7Var) {
            objK2 = new gn0(gt3Var, ku3Var, null, (byte) 4);
            z92Var.g0(objK2);
        }
        rl3.i((o82) objK2, z92Var, gt3Var);
        return ku3Var;
    }

    public static final Object G(e12 e12Var, o82 o82Var, x26 x26Var) {
        int i2 = k22.a;
        Object objF0 = y75.p(new on0(new j22((byte) 0, null, o82Var), e12Var, iq1.k, -2, kd0.k), 0).f0(i04.k, x26Var);
        nm6 nm6Var = nm6.a;
        e31 e31Var = e31.k;
        if (objF0 != e31Var) {
            objF0 = nm6Var;
        }
        return objF0 == e31Var ? objF0 : nm6Var;
    }

    public static final void H(au5 au5Var, ArrayList arrayList, int i2) {
        boolean zL = au5Var.l(i2);
        int[] iArr = au5Var.b;
        if (zL) {
            arrayList.add(au5Var.n(i2));
            return;
        }
        int i3 = iArr[(i2 * 5) + 3] + i2;
        for (int i4 = i2 + 1; i4 < i3; i4 += iArr[(i4 * 5) + 3]) {
            H(au5Var, arrayList, i4);
        }
    }

    public static final int I(long j2, long j3) {
        boolean zS = S(j2);
        if (zS != S(j3)) {
            return zS ? -1 : 1;
        }
        int iSignum = (int) Math.signum(N(j2) - N(j3));
        if (Math.min(N(j2), N(j3)) >= 0.0f && R(j2) != R(j3)) {
            return R(j2) ? -1 : 1;
        }
        return iSignum;
    }

    public static final lq3 J(lq3 lq3Var, oz1 oz1Var) {
        return lq3Var.y0(new lm6(oz1Var));
    }

    public static final boolean L(long j2, long j3) {
        return j2 == j3;
    }

    public static final int M(int i2, List list) {
        int size = list.size() - 1;
        int i3 = 0;
        while (i3 <= size) {
            int i4 = (i3 + size) >>> 1;
            int iA = qp2.A(((dq2) list.get(i4)).b, i2);
            if (iA < 0) {
                i3 = i4 + 1;
            } else {
                if (iA <= 0) {
                    return i4;
                }
                size = i4 - 1;
            }
        }
        return -(i3 + 1);
    }

    public static final float N(long j2) {
        return Float.intBitsToFloat((int) (j2 >> 32));
    }

    public static final Object O(Object obj, Object obj2, Object obj3) {
        lt2 lt2Var = obj instanceof lt2 ? (lt2) obj : null;
        if (lt2Var == null) {
            return null;
        }
        Object obj4 = lt2Var.b;
        Object obj5 = lt2Var.a;
        if (obj5.equals(obj2) && qp2.o(obj4, obj3)) {
            return obj;
        }
        Object objO = O(obj5, obj2, obj3);
        return objO == null ? O(obj4, obj2, obj3) : objO;
    }

    public static final Object P(vl3 vl3Var) {
        Object objJ = vl3Var.J();
        t53 t53Var = objJ instanceof t53 ? (t53) objJ : null;
        if (t53Var != null) {
            return t53Var.y;
        }
        return null;
    }

    public static final boolean R(long j2) {
        return (j2 & 2) != 0;
    }

    public static final boolean S(long j2) {
        return (j2 & 1) != 0;
    }

    public static final lq3 T(lq3 lq3Var, String str) {
        return lq3Var.y0(new s53(str));
    }

    public static final lq3 U(lq3 lq3Var, k82 k82Var) {
        return lq3Var.y0(new yz0(k82Var));
    }

    public static final lq3 V(lq3 lq3Var, se4 se4Var) {
        return lq3Var.y0(new te4(se4Var));
    }

    public static final lq3 W(lq3 lq3Var, float f2) {
        return lq3Var.y0(new qe4(f2, f2, f2, f2));
    }

    public static final lq3 X(lq3 lq3Var, float f2, float f3) {
        return lq3Var.y0(new qe4(f2, f3, f2, f3));
    }

    public static lq3 Y(lq3 lq3Var, float f2, float f3, int i2) {
        if ((i2 & 1) != 0) {
            f2 = 0.0f;
        }
        if ((i2 & 2) != 0) {
            f3 = 0.0f;
        }
        return X(lq3Var, f2, f3);
    }

    public static lq3 Z(lq3 lq3Var, float f2, float f3, float f4, float f5, int i2) {
        if ((i2 & 1) != 0) {
            f2 = 0.0f;
        }
        if ((i2 & 2) != 0) {
            f3 = 0.0f;
        }
        if ((i2 & 4) != 0) {
            f4 = 0.0f;
        }
        if ((i2 & 8) != 0) {
            f5 = 0.0f;
        }
        return lq3Var.y0(new qe4(f2, f3, f4, f5));
    }

    public static final void a(nj5 nj5Var, k82 k82Var, z92 z92Var, int i2) {
        z92Var.X(1024817288);
        int i3 = (z92Var.h(nj5Var) ? 4 : 2) | i2 | (z92Var.h(k82Var) ? 32 : 16);
        if (z92Var.N(i3 & 1, (i3 & 19) != 18)) {
            r(ao2.B(R.string.settings_appearance, z92Var), e0(-1462593735, new ip5(nj5Var, k82Var, (byte) 2), z92Var), z92Var, 48);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new k70((byte) 10, i2, nj5Var, k82Var);
        }
    }

    public static void a0(int i2, int[] iArr, int[] iArr2, boolean z) {
        int i3 = 0;
        int i4 = 0;
        for (int i5 : iArr) {
            i4 += i5;
        }
        float f2 = (i2 - i4) / 2.0f;
        if (!z) {
            int length = iArr.length;
            int i6 = 0;
            while (i3 < length) {
                int i7 = iArr[i3];
                iArr2[i6] = Math.round(f2);
                f2 += i7;
                i3++;
                i6++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i8 = iArr[length2];
            iArr2[length2] = Math.round(f2);
            f2 += i8;
        }
    }

    public static final void b(k10 k10Var, z72 z72Var, k82 k82Var, z92 z92Var, int i2) {
        z92Var.X(-1357305643);
        int i3 = i2 | (z92Var.d(k10Var.ordinal()) ? 4 : 2) | (z92Var.h(k82Var) ? 256 : 128);
        boolean z = false;
        if (z92Var.N(i3 & 1, (i3 & 147) != 146)) {
            Object objK = z92Var.K();
            wz7 wz7Var = dx0.a;
            if (objK == wz7Var) {
                objK = ip2.A("");
                z92Var.g0(objK);
            }
            ku3 ku3Var = (ku3) objK;
            Object objK2 = z92Var.K();
            if (objK2 == wz7Var) {
                objK2 = ip2.A("");
                z92Var.g0(objK2);
            }
            ku3 ku3Var2 = (ku3) objK2;
            boolean z2 = k10Var == k10.k;
            int length = ((String) ku3Var.getValue()).length();
            if (12 <= length && length < 257 && (!z2 || qp2.o((String) ku3Var.getValue(), (String) ku3Var2.getValue()))) {
                z = true;
            }
            ea8.a(z72Var, e0(353249887, new tw1(k82Var, z, ku3Var, z2), z92Var), null, e0(1799830753, new j8(z72Var, (byte) 9), z92Var), e0(-1771846110, new sb0((byte) 1, z2), z92Var), e0(-1048555677, new q80((byte) 4, ku3Var, ku3Var2, z2), z92Var), z92Var, 224310, 4);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new g8((byte) 29, i2, k10Var, z72Var, k82Var);
        }
    }

    public static void b0(int i2, int[] iArr, int[] iArr2, boolean z) {
        if (iArr.length == 0) {
            return;
        }
        int i3 = 0;
        int i4 = 0;
        for (int i5 : iArr) {
            i4 += i5;
        }
        float fMax = (i2 - i4) / Math.max(iArr.length - 1, 1);
        float f2 = (z && iArr.length == 1) ? fMax : 0.0f;
        if (z) {
            for (int length = iArr.length - 1; -1 < length; length--) {
                int i6 = iArr[length];
                iArr2[length] = Math.round(f2);
                f2 += i6 + fMax;
            }
            return;
        }
        int length2 = iArr.length;
        int i7 = 0;
        while (i3 < length2) {
            int i8 = iArr[i3];
            iArr2[i7] = Math.round(f2);
            f2 += i8 + fMax;
            i3++;
            i7++;
        }
    }

    public static final void c(nj5 nj5Var, k82 k82Var, z92 z92Var, int i2) {
        nj5 nj5Var2;
        k82 k82Var2;
        Object a65Var;
        z92Var.X(-1743019198);
        int i3 = (z92Var.h(nj5Var) ? 4 : 2) | i2 | (z92Var.h(k82Var) ? 32 : 16);
        byte b2 = 0;
        if (z92Var.N(i3 & 1, (i3 & 19) != 18)) {
            boolean zF = z92Var.f(nj5Var.s);
            Object objK = z92Var.K();
            if (zF || objK == dx0.a) {
                objK = ip2.A(nj5Var.s);
                z92Var.g0(objK);
            }
            ku3 ku3Var = (ku3) objK;
            try {
                a65Var = ga8.a((String) ku3Var.getValue());
            } catch (Throwable th) {
                a65Var = new a65(th);
            }
            if (a65Var instanceof a65) {
                a65Var = null;
            }
            nj5Var2 = nj5Var;
            k82Var2 = k82Var;
            r(ao2.B(R.string.settings_browser_identity, z92Var), e0(1508576049, new h24((String) a65Var, ku3Var, k82Var2, nj5Var2, (byte) 3), z92Var), z92Var, 48);
        } else {
            nj5Var2 = nj5Var;
            k82Var2 = k82Var;
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new gp5(nj5Var2, k82Var2, i2, b2);
        }
    }

    public static void c0(int i2, int[] iArr, int[] iArr2, boolean z) {
        int i3 = 0;
        int i4 = 0;
        for (int i5 : iArr) {
            i4 += i5;
        }
        float length = (i2 - i4) / (iArr.length + 1);
        if (z) {
            float f2 = length;
            for (int length2 = iArr.length - 1; -1 < length2; length2--) {
                int i6 = iArr[length2];
                iArr2[length2] = Math.round(f2);
                f2 += i6 + length;
            }
            return;
        }
        int length3 = iArr.length;
        float f3 = length;
        int i7 = 0;
        while (i3 < length3) {
            int i8 = iArr[i3];
            iArr2[i7] = Math.round(f3);
            f3 += i8 + length;
            i3++;
            i7++;
        }
    }

    public static final void d(z72 z72Var, k82 k82Var, z92 z92Var, int i2) {
        z72 z72Var2;
        z92 z92Var2;
        z92Var.X(-797819080);
        int i3 = (z92Var.h(k82Var) ? 32 : 16) | i2;
        if (z92Var.N(i3 & 1, (i3 & 19) != 18)) {
            Object objK = z92Var.K();
            if (objK == dx0.a) {
                objK = ip2.A(new cd0());
                z92Var.g0(objK);
            }
            ku3 ku3Var = (ku3) objK;
            z72Var2 = z72Var;
            z92Var2 = z92Var;
            ea8.a(z72Var2, e0(141531886, new ow3(k82Var, ku3Var, (byte) 14), z92Var), null, e0(559420588, new j8(z72Var, (byte) 10), z92Var), pj6.g, e0(977309290, new we(ku3Var, (byte) 2), z92Var), z92Var2, 224310, 4);
        } else {
            z72Var2 = z72Var;
            z92Var2 = z92Var;
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new ow3((byte) 15, i2, z72Var2, k82Var);
        }
    }

    public static final Object d0(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static final void e(rl5 rl5Var, mv0 mv0Var, z92 z92Var, int i2) {
        z92Var.X(-954926513);
        int i3 = (z92Var.h(rl5Var) ? 4 : 2) | i2;
        byte b2 = 1;
        if (z92Var.N(i3 & 1, (i3 & 19) != 18)) {
            t60.e(rl5Var, mv0Var, z92Var, i3 & 126);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new qt0(rl5Var, mv0Var, i2, b2);
        }
    }

    public static final mv0 e0(int i2, w82 w82Var, z92 z92Var) {
        Object objK = z92Var.K();
        if (objK == dx0.a) {
            objK = new mv0(i2, true, w82Var);
            z92Var.g0(objK);
        }
        mv0 mv0Var = (mv0) objK;
        if (!qp2.o(mv0Var.m, w82Var)) {
            boolean z = mv0Var.m == null;
            mv0Var.m = w82Var;
            if (!z && mv0Var.l) {
                s05 s05Var = mv0Var.n;
                if (s05Var != null) {
                    tx0 tx0Var = s05Var.a;
                    if (tx0Var != null) {
                        tx0Var.s(s05Var, null);
                    }
                    mv0Var.n = null;
                }
                ArrayList arrayList = mv0Var.o;
                if (arrayList != null) {
                    int size = arrayList.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        s05 s05Var2 = (s05) arrayList.get(i3);
                        tx0 tx0Var2 = s05Var2.a;
                        if (tx0Var2 != null) {
                            tx0Var2.s(s05Var2, null);
                        }
                    }
                    arrayList.clear();
                }
            }
        }
        return mv0Var;
    }

    public static final void f(y96 y96Var, mv0 mv0Var, z92 z92Var, int i2) {
        int i3;
        z92Var.X(2080741862);
        if ((i2 & 6) == 0) {
            i3 = (z92Var.h(y96Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= z92Var.h(mv0Var) ? 32 : 16;
        }
        byte b2 = 1;
        if (z92Var.N(i3 & 1, (i3 & 19) != 18)) {
            t60.g(y96Var, mv0Var, z92Var, i3 & 126);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new st0(y96Var, mv0Var, i2, b2);
        }
    }

    public static final ks6 f0(ks6 ks6Var, z92 z92Var) {
        Context baseContext = (Context) z92Var.j(ie.b);
        boolean zF = z92Var.f(baseContext) | z92Var.f(ks6Var);
        Object objK = z92Var.K();
        if (zF || objK == dx0.a) {
            baseContext.getClass();
            ks6Var.getClass();
            while (baseContext instanceof ContextWrapper) {
                if (baseContext instanceof zu0) {
                    u41 u41Var = (u41) ((oe2) pj6.b0((zu0) baseContext, oe2.class));
                    objK = new qe2(u41Var.a(), ks6Var, new gm2(u41Var.a, u41Var.b));
                    z92Var.g0(objK);
                } else {
                    baseContext = ((ContextWrapper) baseContext).getBaseContext();
                    baseContext.getClass();
                }
            }
            lw.o("Expected an activity context for creating a HiltViewModelFactory but instead found: ", baseContext);
            return null;
        }
        return (ks6) objK;
    }

    public static final void g(ra6 ra6Var, boolean z, mv0 mv0Var, z92 z92Var, int i2) {
        int i3;
        z92Var.X(-579239002);
        if ((i2 & 6) == 0) {
            i3 = (z92Var.h(ra6Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= z92Var.g(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= z92Var.h(mv0Var) ? 256 : 128;
        }
        if (z92Var.N(i3 & 1, (i3 & 147) != 146)) {
            t60.h(ra6Var, z, mv0Var, z92Var, i3 & 1022);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new rt0(ra6Var, z, mv0Var, i2, (byte) 1);
        }
    }

    public static final void g0(eu5 eu5Var, int i2, Object obj) {
        int iG = eu5Var.g(i2);
        Object[] objArr = eu5Var.c;
        Object obj2 = objArr[iG];
        objArr[iG] = dx0.a;
        if (obj == obj2) {
            return;
        }
        ix0.a("Slot table is out of sync (expected " + obj + ", got " + obj2 + ")");
    }

    public static final ad1 h(Context context) {
        float f2 = context.getResources().getConfiguration().fontScale;
        float f3 = context.getResources().getDisplayMetrics().density;
        f52 f52VarA = g52.a(f2);
        if (f52VarA == null) {
            f52VarA = new ne3(f2);
        }
        return new ad1(f3, f2, f52VarA);
    }

    public static final void h0(int i2, int i3, List list) {
        int iM = M(i2, list);
        if (iM < 0) {
            iM = -(iM + 1);
        }
        while (iM < list.size() && ((dq2) list.get(iM)).b < i3) {
        }
    }

    public static final void i(nj5 nj5Var, k82 k82Var, z92 z92Var, int i2) {
        k82 k82Var2;
        byte b2;
        wz7 wz7Var;
        char c2;
        z92Var.X(297618044);
        int i3 = i2 | (z92Var.h(nj5Var) ? 4 : 2) | (z92Var.h(k82Var) ? 32 : 16);
        if (z92Var.N(i3 & 1, (i3 & 19) != 18)) {
            mb6.b(ao2.B(R.string.settings_toolbar_position, z92Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var.j(bl6.a)).i, z92Var, 0, 0, 131070);
            z92 z92Var2 = z92Var;
            la5 la5VarA = ka5.a(new pw(8.0f, new lw((byte) 0)), lr0.u, z92Var2, 6);
            int iHashCode = Long.hashCode(z92Var2.T);
            zl4 zl4VarL = z92Var2.l();
            lq3 lq3VarD0 = he.d0(z92Var2, iq3.k);
            xw0.c.getClass();
            z92Var2.Z();
            if (z92Var2.S) {
                z92Var2.k(i63.c0);
            } else {
                z92Var2.j0();
            }
            qu2.M(wz7.p, z92Var2, la5VarA);
            qu2.M(wz7.o, z92Var2, zl4VarL);
            qu2.M(wz7.q, z92Var2, Integer.valueOf(iHashCode));
            qu2.F(z92Var2);
            qu2.M(wz7.n, z92Var2, lq3VarD0);
            z92Var2.W(2001380110);
            wt1 wt1VarA = ue6.a();
            wt1VarA.getClass();
            x0 x0Var = new x0(wt1VarA, (byte) 0);
            while (true) {
                boolean zHasNext = x0Var.hasNext();
                wz7Var = dx0.a;
                if (!zHasNext) {
                    break;
                }
                ue6 ue6Var = (ue6) x0Var.next();
                boolean z = nj5Var.d == ue6Var;
                boolean zH = ((i3 & 112) == 32) | z92Var2.h(nj5Var) | z92Var2.d(ue6Var.ordinal());
                Object objK = z92Var2.K();
                if (zH || objK == wz7Var) {
                    c2 = 16;
                    objK = new f30(k82Var, nj5Var, ue6Var, (byte) 16);
                    z92Var2.g0(objK);
                } else {
                    c2 = 16;
                }
                lp0.d(z, (z72) objK, e0(-634018878, new aq4(ue6Var, (byte) 14), z92Var2), null, false, null, null, null, null, z92Var, 384, 4088);
                z92Var2 = z92Var;
            }
            z92Var2.p(false);
            z92Var2.p(true);
            mb6.b(ao2.B(R.string.settings_home_widgets, z92Var2), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var2.j(bl6.a)).i, z92Var, 0, 0, 131070);
            String strB = ao2.B(R.string.settings_home_shortcuts, z92Var);
            boolean z2 = nj5Var.e;
            int i4 = i3 & 112;
            boolean zH2 = z92Var.h(nj5Var) | (i4 == 32);
            Object objK2 = z92Var.K();
            if (zH2 || objK2 == wz7Var) {
                k82Var2 = k82Var;
                b2 = 2;
                objK2 = new hp5(k82Var2, nj5Var, (byte) 2);
                z92Var.g0(objK2);
            } else {
                k82Var2 = k82Var;
                b2 = 2;
            }
            y(0, (k82) objK2, z92Var, strB, z2, false);
            String strB2 = ao2.B(R.string.settings_home_privacy_card, z92Var);
            boolean z3 = nj5Var.f;
            boolean zH3 = z92Var.h(nj5Var) | (i4 == 32);
            Object objK3 = z92Var.K();
            if (zH3 || objK3 == wz7Var) {
                objK3 = new hp5(k82Var2, nj5Var, (byte) 3);
                z92Var.g0(objK3);
            }
            y(0, (k82) objK3, z92Var, strB2, z3, false);
            String strB3 = ao2.B(R.string.settings_home_privacy_dashboard, z92Var);
            boolean z4 = nj5Var.g;
            boolean zH4 = z92Var.h(nj5Var) | (i4 == 32);
            Object objK4 = z92Var.K();
            if (zH4 || objK4 == wz7Var) {
                objK4 = new hp5(k82Var2, nj5Var, (byte) 4);
                z92Var.g0(objK4);
            }
            y(0, (k82) objK4, z92Var, strB3, z4, false);
        } else {
            k82Var2 = k82Var;
            b2 = 2;
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new gp5(nj5Var, k82Var2, i2, b2);
        }
    }

    public static final lq3 i0(lq3 lq3Var, boolean z, boolean z2, z72 z72Var) {
        if (!z || !v06.a) {
            return lq3Var;
        }
        if (z2) {
            lq3Var = lq3Var.y0(new w06(o));
        }
        return lq3Var.y0(new t06(z72Var));
    }

    public static final void j(boolean z, boolean z2, z72 z72Var, mo5 mo5Var, z92 z92Var, int i2) {
        z92Var.X(1112158295);
        int i3 = (z92Var.g(z) ? 4 : 2) | i2 | (z92Var.g(z2) ? 32 : 16) | (z92Var.h(z72Var) ? 256 : 128) | (z92Var.f(mo5Var) ? 2048 : 1024);
        if (z92Var.N(i3 & 1, (i3 & 1171) != 1170)) {
            r(ao2.B(R.string.settings_maintenance, z92Var), e0(1098763528, new sw1(z72Var, z, mo5Var, z2), z92Var), z92Var, 48);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new tw1(z, z2, z72Var, mo5Var, i2);
        }
    }

    public static final void j0(k66 k66Var, Resources resources, v66 v66Var, boolean z, k82 k82Var) {
        if (z) {
            z58.b(k66Var, v66Var.b(), resources.getString(v66Var.c()), v66Var.a(), k82Var);
        }
    }

    public static ue4 k(int i2) {
        float f2 = (i2 & 1) != 0 ? 0.0f : 8.0f;
        float f3 = (i2 & 2) == 0 ? 32.0f : 0.0f;
        return new ue4(f2, f3, f2, f3);
    }

    public static String k0(int i2) {
        if (i2 == 0) {
            return "Clear";
        }
        if (i2 == 1) {
            return "Src";
        }
        if (i2 == 2) {
            return "Dst";
        }
        if (i2 == 3) {
            return "SrcOver";
        }
        if (i2 == 4) {
            return "DstOver";
        }
        if (i2 == 5) {
            return "SrcIn";
        }
        if (i2 == 6) {
            return "DstIn";
        }
        if (i2 == 7) {
            return "SrcOut";
        }
        if (i2 == 8) {
            return "DstOut";
        }
        if (i2 == 9) {
            return "SrcAtop";
        }
        if (i2 == 10) {
            return "DstAtop";
        }
        if (i2 == 11) {
            return "Xor";
        }
        if (i2 == 12) {
            return "Plus";
        }
        if (i2 == 13) {
            return "Modulate";
        }
        if (i2 == 14) {
            return "Screen";
        }
        if (i2 == 15) {
            return "Overlay";
        }
        if (i2 == 16) {
            return "Darken";
        }
        if (i2 == 17) {
            return "Lighten";
        }
        if (i2 == 18) {
            return "ColorDodge";
        }
        if (i2 == 19) {
            return "ColorBurn";
        }
        if (i2 == 20) {
            return "HardLight";
        }
        if (i2 == 21) {
            return "Softlight";
        }
        if (i2 == 22) {
            return "Difference";
        }
        if (i2 == 23) {
            return "Exclusion";
        }
        if (i2 == 24) {
            return "Multiply";
        }
        if (i2 == 25) {
            return "Hue";
        }
        if (i2 == 26) {
            return "Saturation";
        }
        if (i2 == 27) {
            return "Color";
        }
        return i2 == 28 ? "Luminosity" : "Unknown";
    }

    public static ue4 l(float f2) {
        return new ue4(0.0f, 0.0f, 0.0f, f2);
    }

    public static String l0(long j2) {
        if (L(j2, 12884901888L)) {
            return "Rgb";
        }
        if (L(j2, 12884901889L)) {
            return "Xyz";
        }
        if (L(j2, 12884901890L)) {
            return "Lab";
        }
        return L(j2, 17179869187L) ? "Cmyk" : "Unknown";
    }

    public static final void m(nj5 nj5Var, rt4 rt4Var, k82 k82Var, z72 z72Var, z92 z92Var, int i2) {
        z92Var.X(-1676204832);
        int i3 = (z92Var.h(nj5Var) ? 4 : 2) | i2 | (z92Var.h(rt4Var) ? 32 : 16) | (z92Var.h(k82Var) ? 256 : 128) | (z92Var.h(z72Var) ? 2048 : 1024);
        if (z92Var.N(i3 & 1, (i3 & 1171) != 1170)) {
            r(ao2.B(R.string.settings_privacy, z92Var), e0(503660433, new h24(nj5Var, k82Var, rt4Var, z72Var), z92Var), z92Var, 48);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new rk1(nj5Var, rt4Var, k82Var, z72Var, i2, (byte) 12);
        }
    }

    public static final lq3 m0(lq3 lq3Var, jv6 jv6Var) {
        return lq3Var.y0(new vm2(jv6Var));
    }

    public static final void n(mp5 mp5Var, z72 z72Var, z92 z92Var, int i2) {
        z92Var.X(2041105909);
        int i3 = (z92Var.h(mp5Var) ? 4 : 2) | i2 | (z92Var.h(z72Var) ? 32 : 16);
        if (z92Var.N(i3 & 1, (i3 & 19) != 18)) {
            r(ao2.B(R.string.settings_runtime_security, z92Var), e0(-2054191772, new cc0(mp5Var, z72Var, (byte) 7), z92Var), z92Var, 48);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new ow3((byte) 16, i2, mp5Var, z72Var);
        }
    }

    public static final void o(sa5 sa5Var, z92 z92Var, int i2) {
        long j2;
        boolean z;
        z92 z92Var2 = z92Var;
        z92Var2.X(-1402887277);
        int i3 = i2 | (z92Var2.h(sa5Var) ? 4 : 2);
        boolean z2 = true;
        if (z92Var2.N(i3 & 1, (i3 & 3) != 2)) {
            boolean z3 = sa5Var.a;
            boolean z4 = sa5Var.a;
            boolean z5 = sa5Var.e;
            List list = sa5Var.c;
            if (!z3 && list.isEmpty() && z5) {
                z2 = false;
            }
            String strH = z2 ? l8.h(z92Var2, 912004583, R.string.settings_device_warning, z92Var2, false) : l8.h(z92Var2, 912081990, R.string.settings_device_verified, z92Var2, false);
            if (!z4 && list.isEmpty() && z5) {
                z92Var2.W(912268982);
                j2 = ((us0) z92Var2.j(ws0.a)).a;
                z92Var2.p(false);
            } else {
                z92Var2.W(912208408);
                j2 = ((us0) z92Var2.j(ws0.a)).w;
                z92Var2.p(false);
            }
            mb6.b(strH, null, j2, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262138);
            String str = sa5Var.d;
            mb6.b(ao2.C(R.string.settings_signer, new Object[]{str != null ? j06.J0(16, str) : "—"}, z92Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262142);
            String strH2 = sa5Var.f;
            if (strH2 == null) {
                z = false;
                strH2 = l8.h(z92Var, 445081084, R.string.settings_unknown, z92Var, false);
            } else {
                z = false;
                z92Var.W(445080247);
                z92Var.p(false);
            }
            mb6.b(ao2.C(R.string.settings_installer, new Object[]{strH2}, z92Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262142);
            mb6.b(ao2.C(R.string.settings_debugger, new Object[]{ao2.B(z4 ? R.string.settings_yes : R.string.settings_no, z92Var)}, z92Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262142);
            mb6.b(ao2.C(R.string.settings_debug_build, new Object[]{ao2.B(sa5Var.b ? R.string.settings_yes : R.string.settings_no, z92Var)}, z92Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262142);
            z92Var2 = z92Var;
            if (list.isEmpty()) {
                z92Var2.W(912964591);
                z92Var2.p(false);
            } else {
                z92Var2.W(912884828);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    mb6.b(ps4.k("• ", (String) it.next()), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262142);
                    z92Var2 = z92Var;
                }
                z92Var2.p(false);
            }
        } else {
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new aq4(sa5Var, i2, (byte) 11);
        }
    }

    public static final void p(nj5 nj5Var, k82 k82Var, mv0 mv0Var, z92 z92Var, int i2) {
        z92Var.X(971259725);
        int i3 = (z92Var.h(nj5Var) ? 4 : 2) | i2 | (z92Var.h(k82Var) ? 32 : 16) | (z92Var.h(mv0Var) ? 256 : 128);
        if (z92Var.N(i3 & 1, (i3 & 147) != 146)) {
            r(ao2.B(R.string.settings_security, z92Var), e0(983790526, new d8(nj5Var, k82Var, mv0Var, (byte) 11), z92Var), z92Var, 48);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new fp5(nj5Var, k82Var, mv0Var, i2, (byte) 0);
        }
    }

    public static final void q(String str, boolean z, k82 k82Var, z92 z92Var, int i2) {
        z92 z92Var2 = z92Var;
        z92Var2.X(-13323513);
        int i3 = i2 | (z92Var2.f(str) ? 4 : 2) | (z92Var2.g(z) ? 32 : 16);
        if (z92Var2.N(i3 & 1, (i3 & 147) != 146)) {
            lq3 lq3VarY = Y(pj6.v0(qt5.a, z, false, new l75(1), k82Var, 10), 0.0f, 6.0f, 1);
            la5 la5VarA = ka5.a(a, lr0.v, z92Var2, 48);
            int iHashCode = Long.hashCode(z92Var2.T);
            zl4 zl4VarL = z92Var2.l();
            lq3 lq3VarD0 = he.d0(z92Var2, lq3VarY);
            xw0.c.getClass();
            z92Var2.Z();
            if (z92Var2.S) {
                z92Var2.k(i63.c0);
            } else {
                z92Var2.j0();
            }
            qu2.M(wz7.p, z92Var2, la5VarA);
            qu2.M(wz7.o, z92Var2, zl4VarL);
            qu2.M(wz7.q, z92Var2, Integer.valueOf(iHashCode));
            qu2.F(z92Var2);
            qu2.M(wz7.n, z92Var2, lq3VarD0);
            rc8.a(z, null, null, false, null, z92Var2, ((i3 >> 3) & 14) | 48, 60);
            mb6.b(str, Z(iq3.k, 8.0f, 0.0f, 0.0f, 0.0f, 14), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, (i3 & 14) | 48, 0, 262140);
            z92Var2 = z92Var;
            z92Var2.p(true);
        } else {
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new q80(str, z, k82Var, i2, (byte) 5);
        }
    }

    public static final void r(String str, mv0 mv0Var, z92 z92Var, int i2) {
        z92Var.X(795452213);
        int i3 = (z92Var.f(str) ? 4 : 2) | i2;
        if (z92Var.N(i3 & 1, (i3 & 19) != 18)) {
            b91.e(Y(qt5.a, 16.0f, 0.0f, 2), null, null, null, e0(-1640209917, new ip5(str, mv0Var, (byte) 0), z92Var), z92Var, 196614, 30);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new k70((byte) 11, i2, str, mv0Var);
        }
    }

    public static final void s(mp5 mp5Var, nj5 nj5Var, z72 z72Var, z72 z72Var2, mo5 mo5Var, z92 z92Var, int i2) {
        z92Var.X(-2044036351);
        int i3 = i2 | (z92Var.h(mp5Var) ? 4 : 2) | (z92Var.h(nj5Var) ? 32 : 16) | (z92Var.h(z72Var) ? 256 : 128) | (z92Var.f(mo5Var) ? 16384 : 8192);
        if (z92Var.N(i3 & 1, (i3 & 9363) != 9362)) {
            zc2 zc2Var = new zc2();
            lq3 lq3VarN0 = he.n0(qt5.c, "settings_screen");
            ue4 ue4Var = new ue4(12.0f, 8.0f, 12.0f, 8.0f);
            pw pwVar = new pw(12.0f, new lw((byte) 0));
            pw pwVar2 = new pw(12.0f, new lw((byte) 0));
            boolean zH = ((i3 & 896) == 256) | z92Var.h(nj5Var) | ((57344 & i3) == 16384) | ((i3 & 14) == 4 || z92Var.h(mp5Var));
            Object objK = z92Var.K();
            if (zH || objK == dx0.a) {
                wo5 wo5Var = new wo5(z72Var, nj5Var, mo5Var, mp5Var, z72Var2, (byte) 0);
                z92Var.g0(wo5Var);
                objK = wo5Var;
            }
            gp8.a(zc2Var, lq3VarN0, null, ue4Var, pwVar2, pwVar, null, false, null, (k82) objK, z92Var, 1772592, 916);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new xo5(mp5Var, nj5Var, z72Var, z72Var2, mo5Var, i2, (byte) 0);
        }
    }

    public static final void t(z72 z72Var, z92 z92Var, int i2) {
        z92 z92Var2 = z92Var;
        z92Var2.X(372006879);
        int i3 = i2 | (z92Var2.h(z72Var) ? 4 : 2);
        if (z92Var2.N(i3 & 1, (i3 & 3) != 2)) {
            lq3 lq3VarX = X(qt5.a, 16.0f, 8.0f);
            la5 la5VarA = ka5.a(a, lr0.u, z92Var2, 0);
            int iHashCode = Long.hashCode(z92Var2.T);
            zl4 zl4VarL = z92Var2.l();
            lq3 lq3VarD0 = he.d0(z92Var2, lq3VarX);
            xw0.c.getClass();
            z92Var2.Z();
            if (z92Var2.S) {
                z92Var2.k(i63.c0);
            } else {
                z92Var2.j0();
            }
            qu2.M(wz7.p, z92Var2, la5VarA);
            qu2.M(wz7.o, z92Var2, zl4VarL);
            qu2.M(wz7.q, z92Var2, Integer.valueOf(iHashCode));
            qu2.F(z92Var2);
            qu2.M(wz7.n, z92Var2, lq3VarD0);
            y75.l(z72Var, null, false, null, null, null, pj6.k, z92Var2, (i3 & 14) | 805306368, 510);
            String strB = ao2.B(R.string.settings_title, z92Var2);
            lq3 lq3VarZ = Z(iq3.k, 8.0f, 0.0f, 0.0f, 0.0f, 14);
            Object objK = z92Var2.K();
            if (objK == dx0.a) {
                objK = new so5((byte) 1);
                z92Var2.g0(objK);
            }
            mb6.b(strB, jm5.a(lq3VarZ, false, (k82) objK), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var2.j(bl6.a)).e, z92Var, 0, 0, 131068);
            z92Var2 = z92Var;
            z92Var2.p(true);
        } else {
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new tf2(z72Var, i2, (byte) 3);
        }
    }

    public static final void u(mp5 mp5Var, nj5 nj5Var, z72 z72Var, z72 z72Var2, mo5 mo5Var, z92 z92Var, int i2) {
        z92Var.X(410825817);
        int i3 = i2 | (z92Var.h(mp5Var) ? 4 : 2) | (z92Var.h(nj5Var) ? 32 : 16) | (z92Var.h(z72Var) ? 256 : 128) | (z92Var.f(mo5Var) ? 16384 : 8192);
        if (z92Var.N(i3 & 1, (i3 & 9363) != 9362)) {
            lq3 lq3VarN0 = he.n0(qt5.c, "settings_screen");
            ue4 ue4VarL = l(16.0f);
            pw pwVar = new pw(12.0f, new lw((byte) 0));
            boolean zH = ((i3 & 896) == 256) | z92Var.h(nj5Var) | ((57344 & i3) == 16384) | ((i3 & 14) == 4 || z92Var.h(mp5Var));
            Object objK = z92Var.K();
            if (zH || objK == dx0.a) {
                wo5 wo5Var = new wo5(z72Var, nj5Var, mo5Var, mp5Var, z72Var2, (byte) 1);
                z92Var.g0(wo5Var);
                objK = wo5Var;
            }
            qu2.b(lq3VarN0, null, ue4VarL, pwVar, null, null, false, null, (k82) objK, z92Var, 24966, 490);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new xo5(mp5Var, nj5Var, z72Var, z72Var2, mo5Var, i2, (byte) 1);
        }
    }

    public static final void v(z72 z72Var, z72 z72Var2, up5 up5Var, z92 z92Var, int i2) {
        Object obj;
        int i3;
        up5 up5Var2;
        Object kp5Var;
        ku3 ku3Var;
        Object lf4Var;
        z72Var.getClass();
        z72Var2.getClass();
        z92Var.X(197339748);
        int i4 = i2 | (z92Var.h(z72Var) ? 4 : 2) | (z92Var.h(z72Var2) ? 32 : 16) | 128;
        if (z92Var.N(i4 & 1, (i4 & 147) != 146)) {
            z92Var.S();
            if ((i2 & 1) == 0 || z92Var.x()) {
                ns6 ns6VarA = oh3.a(z92Var);
                if (ns6VarA == null) {
                    lw.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    i3 = i4 & (-897);
                    up5Var2 = (up5) vp2.B(f35.a.b(up5.class), ns6VarA, f0(hq2.z(ns6VarA), z92Var), hq2.y(ns6VarA), z92Var);
                }
            } else {
                z92Var.Q();
                i3 = i4 & (-897);
                up5Var2 = up5Var;
            }
            z92Var.q();
            ku3 ku3VarY = qp2.y(up5Var2.n, z92Var);
            final Context context = (Context) z92Var.j(ie.b);
            Object objK = z92Var.K();
            Object obj2 = dx0.a;
            if (objK == obj2) {
                objK = new av5();
                z92Var.g0(objK);
            }
            av5 av5Var = (av5) objK;
            String strB = ao2.B(R.string.settings_browsing_data_cleared, z92Var);
            String strB2 = ao2.B(R.string.settings_operation_failed, z92Var);
            String strB3 = ao2.B(R.string.settings_filters_updated, z92Var);
            String strB4 = ao2.B(R.string.settings_backup_exported, z92Var);
            String strB5 = ao2.B(R.string.settings_backup_restored, z92Var);
            Object objK2 = z92Var.K();
            if (objK2 == obj2) {
                objK2 = ip2.A(null);
                z92Var.g0(objK2);
            }
            ku3 ku3Var2 = (ku3) objK2;
            Object objK3 = z92Var.K();
            if (objK3 == obj2) {
                objK3 = new e8(ku3Var2, (byte) 16);
                z92Var.g0(objK3);
            }
            k82 k82Var = (k82) objK3;
            Object objK4 = z92Var.K();
            if (objK4 == obj2) {
                objK4 = new e8(ku3Var2, (byte) 19);
                z92Var.g0(objK4);
            }
            final qo5 qo5VarA = ju7.a(k82Var, (k82) objK4, z92Var);
            po5 po5Var = ((mp5) ku3VarY.getValue()).f;
            boolean zF = z92Var.f(ku3VarY) | z92Var.f(strB) | z92Var.f(strB3) | z92Var.f(strB4) | z92Var.f(strB5) | z92Var.f(strB2) | z92Var.h(up5Var2);
            Object objK5 = z92Var.K();
            if (zF || objK5 == obj2) {
                ku3Var = ku3VarY;
                up5 up5Var3 = up5Var2;
                kp5Var = new kp5(strB, strB3, strB4, strB5, strB2, av5Var, up5Var3, ku3Var, null);
                up5Var2 = up5Var3;
                z92Var.g0(kp5Var);
            } else {
                kp5Var = objK5;
                ku3Var = ku3VarY;
            }
            rl3.i((o82) kp5Var, z92Var, po5Var);
            mp5 mp5Var = (mp5) ku3Var.getValue();
            boolean zH = z92Var.h(up5Var2);
            Object objK6 = z92Var.K();
            if (zH || objK6 == obj2) {
                Object fi5Var = new fi5(1, up5Var2, up5.class, "update", "update(Lcom/aibrowser/core/security/SecuritySettings;)V", 0, (byte) 18);
                z92Var.g0(fi5Var);
                objK6 = fi5Var;
            }
            k82 k82Var2 = (k82) ((zy2) objK6);
            boolean zH2 = z92Var.h(up5Var2);
            Object objK7 = z92Var.K();
            if (zH2 || objK7 == obj2) {
                objK7 = new fi5(1, up5Var2, up5.class, "clearBrowsingData", "clearBrowsingData(Lcom/aibrowser/feature/settings/BrowsingDataSelection;)V", 0, (byte) 19);
                z92Var.g0(objK7);
            }
            k82 k82Var3 = (k82) ((zy2) objK7);
            boolean zH3 = z92Var.h(up5Var2);
            Object objK8 = z92Var.K();
            if (zH3 || objK8 == obj2) {
                Object lf4Var2 = new lf4(0, up5Var2, up5.class, "reset", "reset()V", 0, (byte) 17);
                z92Var.g0(lf4Var2);
                objK8 = lf4Var2;
            }
            z72 z72Var3 = (z72) ((zy2) objK8);
            boolean zH4 = z92Var.h(up5Var2);
            Object objK9 = z92Var.K();
            if (zH4 || objK9 == obj2) {
                lf4Var = new lf4(0, up5Var2, up5.class, "refreshSecurityStatus", "refreshSecurityStatus()V", 0, (byte) 18);
                z92Var.g0(lf4Var);
            } else {
                lf4Var = objK9;
            }
            z72 z72Var4 = (z72) ((zy2) lf4Var);
            boolean zH5 = z92Var.h(qo5VarA);
            Object objK10 = z92Var.K();
            if (zH5 || objK10 == obj2) {
                final byte b2 = 0;
                objK10 = new z72() { // from class: com.aibrowser.runtime.yo5
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b3 = b2;
                        nm6 nm6Var = nm6.a;
                        qo5 qo5Var = qo5VarA;
                        switch (b3) {
                            case 0:
                                try {
                                    qo5Var.d.a(new Intent("android.settings.WIRELESS_SETTINGS"));
                                } catch (Throwable unused) {
                                }
                                break;
                            case 1:
                                try {
                                    qo5Var.a.a("ai-browser-backup.aibkp");
                                } catch (Throwable unused2) {
                                }
                                break;
                            default:
                                try {
                                    qo5Var.b.a(new String[]{"application/vnd.aibrowser.backup", "application/octet-stream"});
                                } catch (Throwable unused3) {
                                }
                                break;
                        }
                        return nm6Var;
                        return nm6Var;
                        return nm6Var;
                    }
                };
                z92Var.g0(objK10);
            }
            z72 z72Var5 = (z72) objK10;
            boolean zH6 = z92Var.h(qo5VarA) | z92Var.h(context);
            Object objK11 = z92Var.K();
            if (zH6 || objK11 == obj2) {
                final byte b3 = 0;
                objK11 = new z72() { // from class: com.aibrowser.runtime.ep5
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b4 = b3;
                        nm6 nm6Var = nm6.a;
                        Context context2 = context;
                        qo5 qo5Var = qo5VarA;
                        switch (b4) {
                            case 0:
                                try {
                                    g84 g84Var = qo5Var.d;
                                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                    Uri uri = Uri.parse("package:" + context2.getPackageName());
                                    uri.getClass();
                                    intent.setData(uri);
                                    g84Var.a(intent);
                                } catch (Throwable unused) {
                                }
                                break;
                            default:
                                try {
                                    if (Build.VERSION.SDK_INT >= 33) {
                                        qo5Var.c.a("android.permission.POST_NOTIFICATIONS");
                                    } else {
                                        g84 g84Var2 = qo5Var.d;
                                        Intent intent2 = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
                                        intent2.putExtra("android.provider.extra.APP_PACKAGE", context2.getPackageName());
                                        g84Var2.a(intent2);
                                    }
                                } catch (Throwable unused2) {
                                }
                                break;
                        }
                        return nm6Var;
                        return nm6Var;
                    }
                };
                z92Var.g0(objK11);
            }
            z72 z72Var6 = (z72) objK11;
            boolean zH7 = z92Var.h(qo5VarA) | z92Var.h(context);
            Object objK12 = z92Var.K();
            if (zH7 || objK12 == obj2) {
                final byte b4 = 1;
                objK12 = new z72() { // from class: com.aibrowser.runtime.ep5
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b5 = b4;
                        nm6 nm6Var = nm6.a;
                        Context context2 = context;
                        qo5 qo5Var = qo5VarA;
                        switch (b5) {
                            case 0:
                                try {
                                    g84 g84Var = qo5Var.d;
                                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                    Uri uri = Uri.parse("package:" + context2.getPackageName());
                                    uri.getClass();
                                    intent.setData(uri);
                                    g84Var.a(intent);
                                } catch (Throwable unused) {
                                }
                                break;
                            default:
                                try {
                                    if (Build.VERSION.SDK_INT >= 33) {
                                        qo5Var.c.a("android.permission.POST_NOTIFICATIONS");
                                    } else {
                                        g84 g84Var2 = qo5Var.d;
                                        Intent intent2 = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
                                        intent2.putExtra("android.provider.extra.APP_PACKAGE", context2.getPackageName());
                                        g84Var2.a(intent2);
                                    }
                                } catch (Throwable unused2) {
                                }
                                break;
                        }
                        return nm6Var;
                        return nm6Var;
                    }
                };
                z92Var.g0(objK12);
            }
            z72 z72Var7 = (z72) objK12;
            boolean zH8 = z92Var.h(up5Var2);
            Object objK13 = z92Var.K();
            if (zH8 || objK13 == obj2) {
                objK13 = new lf4(up5Var2);
                z92Var.g0(objK13);
            }
            z72 z72Var8 = (z72) ((zy2) objK13);
            boolean zH9 = z92Var.h(qo5VarA);
            Object objK14 = z92Var.K();
            if (zH9 || objK14 == obj2) {
                final byte b5 = 1;
                objK14 = new z72() { // from class: com.aibrowser.runtime.yo5
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b6 = b5;
                        nm6 nm6Var = nm6.a;
                        qo5 qo5Var = qo5VarA;
                        switch (b6) {
                            case 0:
                                try {
                                    qo5Var.d.a(new Intent("android.settings.WIRELESS_SETTINGS"));
                                } catch (Throwable unused) {
                                }
                                break;
                            case 1:
                                try {
                                    qo5Var.a.a("ai-browser-backup.aibkp");
                                } catch (Throwable unused2) {
                                }
                                break;
                            default:
                                try {
                                    qo5Var.b.a(new String[]{"application/vnd.aibrowser.backup", "application/octet-stream"});
                                } catch (Throwable unused3) {
                                }
                                break;
                        }
                        return nm6Var;
                        return nm6Var;
                        return nm6Var;
                    }
                };
                z92Var.g0(objK14);
            }
            z72 z72Var9 = (z72) objK14;
            boolean zH10 = z92Var.h(qo5VarA);
            Object objK15 = z92Var.K();
            if (zH10 || objK15 == obj2) {
                final byte b6 = 2;
                objK15 = new z72() { // from class: com.aibrowser.runtime.yo5
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b7 = b6;
                        nm6 nm6Var = nm6.a;
                        qo5 qo5Var = qo5VarA;
                        switch (b7) {
                            case 0:
                                try {
                                    qo5Var.d.a(new Intent("android.settings.WIRELESS_SETTINGS"));
                                } catch (Throwable unused) {
                                }
                                break;
                            case 1:
                                try {
                                    qo5Var.a.a("ai-browser-backup.aibkp");
                                } catch (Throwable unused2) {
                                }
                                break;
                            default:
                                try {
                                    qo5Var.b.a(new String[]{"application/vnd.aibrowser.backup", "application/octet-stream"});
                                } catch (Throwable unused3) {
                                }
                                break;
                        }
                        return nm6Var;
                        return nm6Var;
                        return nm6Var;
                    }
                };
                z92Var.g0(objK15);
            }
            Object obj3 = up5Var2;
            w(mp5Var, z72Var, av5Var, new mo5(k82Var2, k82Var3, z72Var3, z72Var4, z72Var5, z72Var6, z72Var7, z72Var8, z72Var9, (z72) objK15, z72Var2, e0(-695193197, new qu(up5Var2), z92Var)), z92Var, ((i3 << 3) & 112) | 392);
            sl4 sl4Var = (sl4) ku3Var2.getValue();
            if (sl4Var == null) {
                z92Var.W(-858318130);
                z92Var.p(false);
            } else {
                z92Var.W(-858318129);
                k10 k10VarA = sl4Var.a();
                Object objK16 = z92Var.K();
                if (objK16 == obj2) {
                    objK16 = new b8(ku3Var2, (byte) 25);
                    z92Var.g0(objK16);
                }
                z72 z72Var10 = (z72) objK16;
                boolean zH11 = z92Var.h(sl4Var) | z92Var.h(obj3);
                Object objK17 = z92Var.K();
                if (zH11 || objK17 == obj2) {
                    objK17 = new p6(sl4Var, obj3, ku3Var2, (byte) 29);
                    z92Var.g0(objK17);
                }
                b(k10VarA, z72Var10, (k82) objK17, z92Var, 48);
                z92Var.p(false);
            }
            obj = obj3;
        } else {
            z92Var.Q();
            obj = up5Var;
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new g8((byte) 28, i2, z72Var, z72Var2, obj);
        }
    }

    public static final void w(final mp5 mp5Var, final z72 z72Var, av5 av5Var, final mo5 mo5Var, z92 z92Var, int i2) {
        int i3;
        z92 z92Var2 = z92Var;
        z92Var2.X(-215561556);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? z92Var2.f(mp5Var) : z92Var2.h(mp5Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= z92Var2.h(z72Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= z92Var2.f(av5Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= z92Var2.f(mo5Var) ? 2048 : 1024;
        }
        int i4 = i3;
        if (z92Var2.N(i4 & 1, (i4 & 1171) != 1170)) {
            Object objK = z92Var2.K();
            wz7 wz7Var = dx0.a;
            if (objK == wz7Var) {
                objK = ip2.A(Boolean.FALSE);
                z92Var2.g0(objK);
            }
            final ku3 ku3Var = (ku3) objK;
            final nj5 nj5Var = mp5Var.a.a;
            hw2.b(null, null, null, e0(844218994, new i0(av5Var, (byte) 11), z92Var2), null, 0, 0L, 0L, null, e0(1691885499, new p82() { // from class: com.aibrowser.runtime.to5
                @Override // com.aibrowser.runtime.p82
                public final Object f(Object obj, Object obj2, Object obj3) {
                    se4 se4Var = (se4) obj;
                    z92 z92Var3 = (z92) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    se4Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= z92Var3.f(se4Var) ? 4 : 2;
                    }
                    if (z92Var3.N(iIntValue & 1, (iIntValue & 19) != 18)) {
                        lq3 lq3VarV = ds3.V(qt5.c, se4Var);
                        final mp5 mp5Var2 = mp5Var;
                        final nj5 nj5Var2 = nj5Var;
                        final z72 z72Var2 = z72Var;
                        final mo5 mo5Var2 = mo5Var;
                        final ku3 ku3Var2 = ku3Var;
                        qp2.a(lq3VarV, ds3.e0(-1032745887, new p82() { // from class: com.aibrowser.runtime.vo5
                            @Override // com.aibrowser.runtime.p82
                            public final Object f(Object obj4, Object obj5, Object obj6) {
                                y5 y5Var = (y5) obj4;
                                z92 z92Var4 = (z92) obj5;
                                int iIntValue2 = ((Integer) obj6).intValue();
                                y5Var.getClass();
                                if ((iIntValue2 & 6) == 0) {
                                    iIntValue2 |= (iIntValue2 & 8) == 0 ? z92Var4.f(y5Var) : z92Var4.h(y5Var) ? 4 : 2;
                                }
                                if (z92Var4.N(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                    x5 x5Var = y5Var.a;
                                    x5 x5Var2 = x5.m;
                                    mp5 mp5Var3 = mp5Var2;
                                    nj5 nj5Var3 = nj5Var2;
                                    z72 z72Var3 = z72Var2;
                                    mo5 mo5Var3 = mo5Var2;
                                    ku3 ku3Var3 = ku3Var2;
                                    wz7 wz7Var2 = dx0.a;
                                    if (x5Var != x5Var2 || y5Var.b) {
                                        z92Var4.W(-1681645644);
                                        Object objK2 = z92Var4.K();
                                        if (objK2 == wz7Var2) {
                                            objK2 = new b8(ku3Var3, (byte) 24);
                                            z92Var4.g0(objK2);
                                        }
                                        ds3.u(mp5Var3, nj5Var3, z72Var3, (z72) objK2, mo5Var3, z92Var4, 3080);
                                        z92Var4.p(false);
                                    } else {
                                        z92Var4.W(-1681918444);
                                        Object objK3 = z92Var4.K();
                                        if (objK3 == wz7Var2) {
                                            objK3 = new b8(ku3Var3, (byte) 23);
                                            z92Var4.g0(objK3);
                                        }
                                        ds3.s(mp5Var3, nj5Var3, z72Var3, (z72) objK3, mo5Var3, z92Var4, 3080);
                                        z92Var4.p(false);
                                    }
                                } else {
                                    z92Var4.Q();
                                }
                                return nm6.a;
                            }
                        }, z92Var3), z92Var3, 48);
                    } else {
                        z92Var3.Q();
                    }
                    return nm6.a;
                }
            }, z92Var2), z92Var, 805309440, 503);
            z92Var2 = z92Var;
            if (((Boolean) ku3Var.getValue()).booleanValue()) {
                z92Var2.W(-817185979);
                Object objK2 = z92Var2.K();
                if (objK2 == wz7Var) {
                    objK2 = new f21(ku3Var, (byte) 4);
                    z92Var2.g0(objK2);
                }
                z72 z72Var2 = (z72) objK2;
                boolean z = (i4 & 7168) == 2048;
                Object objK3 = z92Var2.K();
                if (z || objK3 == wz7Var) {
                    objK3 = new i50(mo5Var, ku3Var, (byte) 11);
                    z92Var2.g0(objK3);
                }
                d(z72Var2, (k82) objK3, z92Var2, 6);
                z92Var2.p(false);
            } else {
                z92Var2.W(-816954378);
                z92Var2.p(false);
            }
        } else {
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new hd3(mp5Var, z72Var, av5Var, mo5Var, i2, (byte) 2);
        }
    }

    public static final void x(nj5 nj5Var, k82 k82Var, z92 z92Var, int i2) {
        byte b2;
        wz7 wz7Var;
        wz7 wz7Var2;
        z92 z92Var2 = z92Var;
        tv0 tv0Var = wz7.n;
        tv0 tv0Var2 = wz7.q;
        tv0 tv0Var3 = wz7.o;
        tv0 tv0Var4 = wz7.p;
        w30 w30Var = lr0.u;
        z92Var2.X(-1523606753);
        int i3 = i2 | (z92Var2.h(nj5Var) ? 4 : 2) | (z92Var2.h(k82Var) ? 32 : 16);
        if (z92Var2.N(i3 & 1, (i3 & 19) != 18)) {
            mb6.b(ao2.B(R.string.settings_theme, z92Var2), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var2.j(bl6.a)).i, z92Var, 0, 0, 131070);
            z92 z92Var3 = z92Var;
            w30 w30Var2 = w30Var;
            la5 la5VarA = ka5.a(new pw(8.0f, new lw((byte) 0)), w30Var2, z92Var3, 6);
            int iHashCode = Long.hashCode(z92Var3.T);
            zl4 zl4VarL = z92Var3.l();
            iq3 iq3Var = iq3.k;
            lq3 lq3VarD0 = he.d0(z92Var3, iq3Var);
            xw0.c.getClass();
            z92Var3.Z();
            boolean z = z92Var3.S;
            xx0 xx0Var = i63.c0;
            if (z) {
                z92Var3.k(xx0Var);
            } else {
                z92Var3.j0();
            }
            tv0 tv0Var5 = tv0Var4;
            qu2.M(tv0Var5, z92Var3, la5VarA);
            tv0 tv0Var6 = tv0Var3;
            qu2.M(tv0Var6, z92Var3, zl4VarL);
            tv0 tv0Var7 = tv0Var2;
            qu2.M(tv0Var7, z92Var3, Integer.valueOf(iHashCode));
            qu2.F(z92Var3);
            tv0 tv0Var8 = tv0Var;
            qu2.M(tv0Var8, z92Var3, lq3VarD0);
            z92Var3.W(-504152055);
            wt1 wt1Var = vv.n;
            wt1Var.getClass();
            x0 x0Var = new x0(wt1Var, (byte) 0);
            while (true) {
                boolean zHasNext = x0Var.hasNext();
                wz7Var = dx0.a;
                if (!zHasNext) {
                    break;
                }
                vv vvVar = (vv) x0Var.next();
                tv0 tv0Var9 = tv0Var6;
                boolean z2 = nj5Var.a == vvVar;
                boolean zH = ((i3 & 112) == 32) | z92Var3.h(nj5Var) | z92Var3.d(vvVar.ordinal());
                Object objK = z92Var3.K();
                if (zH || objK == wz7Var) {
                    objK = new f30(k82Var, nj5Var, vvVar, (byte) 14);
                    z92Var3.g0(objK);
                }
                lp0.d(z2, (z72) objK, e0(401152524, new aq4(vvVar, (byte) 12), z92Var3), null, false, null, null, null, null, z92Var, 384, 4088);
                z92Var3 = z92Var;
                x0Var = x0Var;
                w30Var2 = w30Var2;
                tv0Var8 = tv0Var8;
                tv0Var7 = tv0Var7;
                tv0Var6 = tv0Var9;
                tv0Var5 = tv0Var5;
                iq3Var = iq3Var;
                xx0Var = xx0Var;
            }
            tv0 tv0Var10 = tv0Var6;
            w30 w30Var3 = w30Var2;
            tv0 tv0Var11 = tv0Var8;
            tv0 tv0Var12 = tv0Var7;
            iq3 iq3Var2 = iq3Var;
            tv0 tv0Var13 = tv0Var5;
            xx0 xx0Var2 = xx0Var;
            z92Var3.p(false);
            z92Var3.p(true);
            String strB = ao2.B(R.string.settings_dynamic_color, z92Var3);
            boolean z3 = nj5Var.b;
            int i4 = i3 & 112;
            boolean zH2 = z92Var3.h(nj5Var) | (i4 == 32);
            Object objK2 = z92Var3.K();
            if (zH2 || objK2 == wz7Var) {
                objK2 = new hp5(k82Var, nj5Var, (byte) 0);
                z92Var3.g0(objK2);
            }
            y(0, (k82) objK2, z92Var3, strB, z3, false);
            String strB2 = ao2.B(R.string.settings_high_contrast, z92Var3);
            boolean z4 = nj5Var.c;
            boolean zH3 = z92Var3.h(nj5Var) | (i4 == 32);
            Object objK3 = z92Var3.K();
            if (zH3 || objK3 == wz7Var) {
                objK3 = new hp5(k82Var, nj5Var, (byte) 1);
                z92Var3.g0(objK3);
            }
            y(0, (k82) objK3, z92Var3, strB2, z4, false);
            int i5 = i4;
            wz7 wz7Var3 = wz7Var;
            mb6.b(ao2.B(R.string.settings_language, z92Var3), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var3.j(bl6.a)).i, z92Var, 0, 0, 131070);
            z92Var2 = z92Var;
            la5 la5VarA2 = ka5.a(new pw(8.0f, new lw((byte) 0)), w30Var3, z92Var2, 6);
            int iHashCode2 = Long.hashCode(z92Var2.T);
            zl4 zl4VarL2 = z92Var2.l();
            lq3 lq3VarD1 = he.d0(z92Var2, iq3Var2);
            xw0.c.getClass();
            z92Var2.Z();
            if (z92Var2.S) {
                z92Var2.k(xx0Var2);
            } else {
                z92Var2.j0();
            }
            qu2.M(tv0Var13, z92Var2, la5VarA2);
            qu2.M(tv0Var10, z92Var2, zl4VarL2);
            qu2.M(tv0Var12, z92Var2, Integer.valueOf(iHashCode2));
            qu2.F(z92Var2);
            qu2.M(tv0Var11, z92Var2, lq3VarD1);
            z92Var2.W(1577845229);
            wt1 wt1VarA = mr.a();
            wt1VarA.getClass();
            x0 x0Var2 = new x0(wt1VarA, (byte) 0);
            while (x0Var2.hasNext()) {
                mr mrVar = (mr) x0Var2.next();
                boolean z5 = nj5Var.h == mrVar;
                int i6 = i5;
                boolean zH4 = (i6 == 32) | z92Var2.h(nj5Var) | z92Var2.d(mrVar.ordinal());
                Object objK4 = z92Var2.K();
                if (zH4) {
                    wz7Var2 = wz7Var3;
                } else {
                    wz7Var2 = wz7Var3;
                    if (objK4 == wz7Var2) {
                    }
                    wz7Var3 = wz7Var2;
                    z92 z92Var4 = z92Var2;
                    lp0.d(z5, (z72) objK4, e0(1886783604, new aq4(mrVar, (byte) 13), z92Var2), null, false, null, null, null, null, z92Var4, 384, 4088);
                    z92Var2 = z92Var4;
                    i5 = i6;
                }
                objK4 = new f30(k82Var, nj5Var, mrVar, (byte) 15);
                z92Var2.g0(objK4);
                wz7Var3 = wz7Var2;
                z92 z92Var5 = z92Var2;
                lp0.d(z5, (z72) objK4, e0(1886783604, new aq4(mrVar, (byte) 13), z92Var2), null, false, null, null, null, null, z92Var5, 384, 4088);
                z92Var2 = z92Var5;
                i5 = i6;
            }
            z92Var2.p(false);
            b2 = 1;
            z92Var2.p(true);
        } else {
            b2 = 1;
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new gp5(nj5Var, k82Var, i2, b2);
        }
    }

    public static final void y(final int i2, final k82 k82Var, z92 z92Var, final String str, final boolean z, boolean z2) {
        final boolean z3;
        z92 z92Var2 = z92Var;
        z92Var2.X(-953876537);
        int i3 = i2 | (z92Var.f(str) ? 4 : 2) | (z92Var2.g(z) ? 32 : 16) | (z92Var2.h(k82Var) ? 256 : 128) | 3072;
        if (z92Var2.N(i3 & 1, (i3 & 1171) != 1170)) {
            lq3 lq3VarY = Y(pj6.v0(qt5.a, z, true, new l75(2), k82Var, 8), 0.0f, 8.0f, 1);
            la5 la5VarA = ka5.a(f, lr0.v, z92Var2, 54);
            int iHashCode = Long.hashCode(z92Var2.T);
            zl4 zl4VarL = z92Var2.l();
            lq3 lq3VarD0 = he.d0(z92Var2, lq3VarY);
            xw0.c.getClass();
            z92Var2.Z();
            if (z92Var2.S) {
                z92Var2.k(i63.c0);
            } else {
                z92Var2.j0();
            }
            qu2.M(wz7.p, z92Var2, la5VarA);
            qu2.M(wz7.o, z92Var2, zl4VarL);
            qu2.M(wz7.q, z92Var2, Integer.valueOf(iHashCode));
            qu2.F(z92Var2);
            qu2.M(wz7.n, z92Var2, lq3VarD0);
            mb6.b(str, Z(new y63(1.0f, true), 0.0f, 0.0f, 12.0f, 0.0f, 11), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, i3 & 14, 0, 262140);
            z92Var2 = z92Var;
            j36.a(z, null, null, true, null, z92Var2, ((i3 >> 3) & 14) | 24624, 108);
            z92Var2.p(true);
            z3 = true;
        } else {
            z92Var2.Q();
            z3 = z2;
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new o82(i2, k82Var, str, z, z3) { // from class: com.aibrowser.runtime.ro5
                public final /* synthetic */ String k;
                public final /* synthetic */ boolean l;
                public final /* synthetic */ k82 m;
                public final /* synthetic */ boolean n;

                {
                    this.k = str;
                    this.l = z;
                    this.m = k82Var;
                    this.n = z3;
                }

                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ds3.y(hw2.z(1), this.m, (z92) obj, this.k, this.l, this.n);
                    return nm6.a;
                }
            };
        }
    }

    public String K() {
        return "UPDATE `search_history` SET `id` = ?,`query` = ?,`searchedAt` = ? WHERE `id` = ?";
    }

    public void Q(va5 va5Var, Object obj) {
        va5Var.getClass();
        if (obj == null) {
            return;
        }
        ab5 ab5VarD0 = va5Var.d0(K());
        try {
            z(ab5VarD0, obj);
            ab5VarD0.Y();
            a98.a(ab5VarD0, null);
            lr7.f(va5Var);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                a98.a(ab5VarD0, th);
                throw th2;
            }
        }
    }

    public void z(ab5 ab5Var, Object obj) {
        xg5 xg5Var = (xg5) obj;
        ab5Var.getClass();
        xg5Var.getClass();
        ab5Var.c(xg5Var.a(), 1);
        ab5Var.u(2, xg5Var.b());
        ab5Var.c(xg5Var.c(), 3);
        ab5Var.c(xg5Var.a(), 4);
    }
}
