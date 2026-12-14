package com.aibrowser.runtime;

import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.text.Spanned;
import android.view.View;
import android.view.ViewParent;
import com.google.ai.edge.litertlm.R;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class et2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ et2(byte b) {
        this.a = b;
    }

    public static final String A(String str, Bundle bundle) {
        str.getClass();
        String string = bundle.getString(str);
        if (string != null) {
            return string;
        }
        gs7.c(str);
        throw null;
    }

    public static final String[] B(String str, Bundle bundle) {
        str.getClass();
        String[] stringArray = bundle.getStringArray(str);
        if (stringArray != null) {
            return stringArray;
        }
        gs7.c(str);
        throw null;
    }

    public static final boolean C(Spanned spanned, Class cls) {
        return spanned.nextSpanTransition(-1, spanned.length(), cls) != spanned.length();
    }

    public static gj1 D(bt2 bt2Var, ft2 ft2Var) {
        return bt2Var instanceof kt2 ? ((kt2) bt2Var).Q(true, ft2Var) : bt2Var.L(ft2Var.m(), true, new m8(ft2Var));
    }

    public static final zz2 E(Object obj, zz2... zz2VarArr) throws IllegalAccessException, InvocationTargetException {
        Class[] clsArr;
        try {
            if (zz2VarArr.length == 0) {
                clsArr = new Class[0];
            } else {
                int length = zz2VarArr.length;
                Class[] clsArr2 = new Class[length];
                for (int i = 0; i < length; i++) {
                    clsArr2[i] = zz2.class;
                }
                clsArr = clsArr2;
            }
            Object objInvoke = obj.getClass().getDeclaredMethod("serializer", (Class[]) Arrays.copyOf(clsArr, clsArr.length)).invoke(obj, Arrays.copyOf(zz2VarArr, zz2VarArr.length));
            if (objInvoke instanceof zz2) {
                return (zz2) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause();
            if (cause == null) {
                throw e;
            }
            String message = cause.getMessage();
            if (message == null) {
                message = e.getMessage();
            }
            throw new InvocationTargetException(cause, message);
        }
    }

    public static final boolean F(u21 u21Var) {
        bt2 bt2Var = (bt2) u21Var.b0(lr0.G);
        if (bt2Var != null) {
            return bt2Var.b();
        }
        return true;
    }

    public static final boolean G(String str, Bundle bundle) {
        str.getClass();
        return bundle.containsKey(str) && bundle.get(str) == null;
    }

    public static final ArrayList H(Map map, k82 k82Var) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            nv3 nv3Var = (nv3) entry.getValue();
            Boolean boolValueOf = nv3Var != null ? Boolean.valueOf(nv3Var.b) : null;
            boolValueOf.getClass();
            if (!boolValueOf.booleanValue() && !nv3Var.c) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Set setKeySet = linkedHashMap.keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (((Boolean) k82Var.A((String) obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0080 A[Catch: all -> 0x0044, TryCatch #1 {all -> 0x0044, blocks: (B:20:0x0040, B:31:0x0078, B:33:0x0080, B:35:0x008c, B:37:0x0098, B:28:0x0060), top: B:69:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x008c A[Catch: all -> 0x0044, TryCatch #1 {all -> 0x0044, blocks: (B:20:0x0040, B:31:0x0078, B:33:0x0080, B:35:0x008c, B:37:0x0098, B:28:0x0060), top: B:69:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0098 A[Catch: all -> 0x0044, TRY_LEAVE, TryCatch #1 {all -> 0x0044, blocks: (B:20:0x0040, B:31:0x0078, B:33:0x0080, B:35:0x008c, B:37:0x0098, B:28:0x0060), top: B:69:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0101 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:13:0x002d, B:54:0x00e9, B:56:0x00f1, B:58:0x00f5, B:60:0x0101, B:62:0x010d, B:50:0x00c2), top: B:69:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x010d A[Catch: all -> 0x0032, TRY_LEAVE, TryCatch #0 {all -> 0x0032, blocks: (B:13:0x002d, B:54:0x00e9, B:56:0x00f1, B:58:0x00f5, B:60:0x0101, B:62:0x010d, B:50:0x00c2), top: B:69:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0110 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x009b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object I(d36 d36Var, sr3 sr3Var, yf yfVar, to4 to4Var, s10 s10Var) {
        el5 el5Var;
        rk5 rk5Var;
        d36 d36Var2;
        i15 i15Var;
        List list;
        int size;
        ap4 ap4Var;
        List list2;
        int size2;
        ap4 ap4Var2;
        rk5 rk5Var2 = lr0.J;
        if (s10Var instanceof el5) {
            el5Var = (el5) s10Var;
            int i = el5Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                el5Var.o = i - Integer.MIN_VALUE;
            } else {
                el5Var = new el5(s10Var);
            }
        } else {
            el5Var = new el5(s10Var);
        }
        Object objG = el5Var.n;
        int i2 = el5Var.o;
        int i3 = 0;
        try {
            try {
                if (i2 == 0) {
                    M(objG);
                    ap4 ap4Var3 = (ap4) to4Var.a.get(0);
                    int i4 = to4Var.e & 1;
                    e31 e31Var = e31.k;
                    if (i4 == 0) {
                        int iE = yfVar.e();
                        if (iE != 1) {
                            rk5Var = iE != 2 ? lr0.M : lr0.L;
                        } else {
                            rk5Var = rk5Var2;
                        }
                        if (sr3Var.b(ap4Var3.c, rk5Var, yfVar.e())) {
                            i15 i15Var2 = new i15();
                            i15Var2.k = !rk5Var.equals(rk5Var2);
                            long j = ap4Var3.a;
                            p6 p6Var = new p6(sr3Var, rk5Var, i15Var2, (byte) 28);
                            el5Var.k = d36Var;
                            el5Var.l = sr3Var;
                            el5Var.m = i15Var2;
                            el5Var.o = 2;
                            objG = cm1.g(d36Var, j, p6Var, el5Var);
                            if (objG != e31Var) {
                                d36Var2 = d36Var;
                                i15Var = i15Var2;
                                if (((Boolean) objG).booleanValue()) {
                                    list2 = d36Var2.o.C.a;
                                    size2 = list2.size();
                                    while (i3 < size2) {
                                        ap4Var2 = (ap4) list2.get(i3);
                                        if (qu2.m(ap4Var2)) {
                                            ap4Var2.a();
                                        }
                                        i3++;
                                    }
                                }
                                sr3Var.c();
                            }
                            return e31Var;
                        }
                    } else if (sr3Var.e(ap4Var3.c)) {
                        ap4Var3.a();
                        long j2 = ap4Var3.a;
                        cl5 cl5Var = new cl5(sr3Var, (byte) 0);
                        el5Var.k = d36Var;
                        el5Var.l = sr3Var;
                        el5Var.o = 1;
                        objG = cm1.g(d36Var, j2, cl5Var, el5Var);
                        if (objG == e31Var) {
                            return e31Var;
                        }
                        if (((Boolean) objG).booleanValue()) {
                            list = d36Var.o.C.a;
                            size = list.size();
                            while (i3 < size) {
                                ap4Var = (ap4) list.get(i3);
                                if (qu2.m(ap4Var)) {
                                    ap4Var.a();
                                }
                                i3++;
                            }
                        }
                        sr3Var.c();
                    }
                } else if (i2 == 1) {
                    sr3Var = el5Var.l;
                    d36Var = el5Var.k;
                    M(objG);
                    if (((Boolean) objG).booleanValue()) {
                        list = d36Var.o.C.a;
                        size = list.size();
                        while (i3 < size) {
                            ap4Var = (ap4) list.get(i3);
                            if (qu2.m(ap4Var)) {
                                ap4Var.a();
                            }
                            i3++;
                        }
                    }
                    sr3Var.c();
                } else {
                    if (i2 != 2) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i15Var = el5Var.m;
                    sr3Var = el5Var.l;
                    d36Var2 = el5Var.k;
                    M(objG);
                    if (((Boolean) objG).booleanValue() && i15Var.k) {
                        list2 = d36Var2.o.C.a;
                        size2 = list2.size();
                        while (i3 < size2) {
                            ap4Var2 = (ap4) list2.get(i3);
                            if (qu2.m(ap4Var2)) {
                                ap4Var2.a();
                            }
                            i3++;
                        }
                    }
                    sr3Var.c();
                }
                return nm6.a;
            } catch (Throwable th) {
                sr3Var.c();
                throw th;
            }
        } catch (Throwable th2) {
            sr3Var.c();
            throw th2;
        }
    }

    public static wn2 J(yn2 yn2Var, int i) {
        yn2Var.getClass();
        boolean z = i > 0;
        Integer numValueOf = Integer.valueOf(i);
        if (!z) {
            bv1.f(46, numValueOf, "Step must be positive, was: ");
            return null;
        }
        int i2 = yn2Var.k;
        int i3 = yn2Var.l;
        if (yn2Var.m <= 0) {
            i = -i;
        }
        return new wn2(i2, i3, i);
    }

    public static final long K(String str, long j, long j2, long j3) {
        String property;
        int i = w36.a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j;
        }
        Long lE0 = q06.e0(10, property);
        if (lE0 == null) {
            lw.k("System property '", str, "' has unrecognized value '", property);
            return 0L;
        }
        long jLongValue = lE0.longValue();
        if (j2 <= jLongValue && jLongValue <= j3) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j2 + ".." + j3 + ", but is '" + jLongValue + '\'').toString());
    }

    public static int L(int i, String str, int i2) {
        return (int) K(str, i, 1L, (i2 & 8) != 0 ? Integer.MAX_VALUE : 2097150);
    }

    public static final void M(Object obj) {
        if (obj instanceof a65) {
            throw ((a65) obj).k;
        }
    }

    public static final zm2 N(qm2 qm2Var) {
        return new zm2(qm2Var.a, qm2Var.b, qm2Var.c, qm2Var.d);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a0, code lost:
    
        if (r15 == r6) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object O(com.aibrowser.runtime.d36 r12, com.aibrowser.runtime.i76 r13, com.aibrowser.runtime.to4 r14, com.aibrowser.runtime.s10 r15) {
        /*
            Method dump skipped, instruction units count: 215
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.et2.O(com.aibrowser.runtime.d36, com.aibrowser.runtime.i76, com.aibrowser.runtime.to4, com.aibrowser.runtime.s10):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c1, code lost:
    
        if (r15 == r6) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object P(com.aibrowser.runtime.d36 r11, com.aibrowser.runtime.i76 r12, com.aibrowser.runtime.to4 r13, int r14, com.aibrowser.runtime.s10 r15) {
        /*
            Method dump skipped, instruction units count: 247
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.et2.P(com.aibrowser.runtime.d36, com.aibrowser.runtime.i76, com.aibrowser.runtime.to4, int, com.aibrowser.runtime.s10):java.lang.Object");
    }

    public static final double Q(long j) {
        return ((j >>> 11) * 2048.0d) + (j & 2047);
    }

    public static yn2 R(int i, int i2) {
        if (i2 > Integer.MIN_VALUE) {
            return new yn2(i, i2 - 1, 1);
        }
        yn2 yn2Var = yn2.n;
        return yn2.n;
    }

    /* JADX WARN: Code duplicated, block: B:214:0x0326  */
    /* JADX WARN: Code duplicated, block: B:216:0x0329  */
    /* JADX WARN: Code duplicated, block: B:220:0x0330  */
    /* JADX WARN: Code duplicated, block: B:222:0x0334 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:224:0x0337  */
    /* JADX WARN: Code duplicated, block: B:227:0x0353  */
    /* JADX WARN: Code duplicated, block: B:229:0x0356  */
    /* JADX WARN: Code duplicated, block: B:236:0x0384  */
    /* JADX WARN: Code duplicated, block: B:238:0x0387  */
    /* JADX WARN: Code duplicated, block: B:240:0x038a  */
    /* JADX WARN: Code duplicated, block: B:242:0x038e  */
    /* JADX WARN: Code duplicated, block: B:244:0x0392 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:245:0x0394  */
    /* JADX WARN: Code duplicated, block: B:248:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:250:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:252:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:254:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:256:0x03bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:260:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:262:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:265:0x040d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:268:0x0413  */
    /* JADX WARN: Code duplicated, block: B:271:0x043f  */
    /* JADX WARN: Code duplicated, block: B:273:0x0442  */
    /* JADX WARN: Code duplicated, block: B:277:0x0461  */
    /* JADX WARN: Code duplicated, block: B:280:0x04a1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:283:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:286:0x0503  */
    /* JADX WARN: Code duplicated, block: B:289:0x0511  */
    /* JADX WARN: Code duplicated, block: B:290:0x0527  */
    /* JADX WARN: Code duplicated, block: B:292:0x0553  */
    /* JADX WARN: Code duplicated, block: B:293:0x0556 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:294:0x0558  */
    /* JADX WARN: Code duplicated, block: B:295:0x055b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:296:0x055d  */
    /* JADX WARN: Code duplicated, block: B:297:0x0560  */
    /* JADX WARN: Code duplicated, block: B:300:0x0568  */
    /* JADX WARN: Code duplicated, block: B:303:0x057f  */
    /* JADX WARN: Code duplicated, block: B:308:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:311:0x05be  */
    /* JADX WARN: Code duplicated, block: B:314:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:315:0x05eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:316:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:317:0x05f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:318:0x05f2  */
    /* JADX WARN: Code duplicated, block: B:319:0x05f5  */
    /* JADX WARN: Code duplicated, block: B:321:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:322:0x0606  */
    /* JADX WARN: Code duplicated, block: B:324:0x061e  */
    /* JADX WARN: Code duplicated, block: B:325:0x0621 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:326:0x0623  */
    /* JADX WARN: Code duplicated, block: B:327:0x0626 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:328:0x0628  */
    /* JADX WARN: Code duplicated, block: B:329:0x062b  */
    /* JADX WARN: Code duplicated, block: B:331:0x062f  */
    /* JADX WARN: Code duplicated, block: B:332:0x063f  */
    /* JADX WARN: Code duplicated, block: B:334:0x065a  */
    /* JADX WARN: Code duplicated, block: B:335:0x065d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:336:0x065f  */
    /* JADX WARN: Code duplicated, block: B:337:0x0662 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:338:0x0664  */
    /* JADX WARN: Code duplicated, block: B:339:0x0667  */
    /* JADX WARN: Code duplicated, block: B:341:0x066b  */
    /* JADX WARN: Code duplicated, block: B:342:0x067a  */
    /* JADX WARN: Code duplicated, block: B:345:0x069f  */
    /* JADX WARN: Code duplicated, block: B:348:0x06e5  */
    /* JADX WARN: Code duplicated, block: B:349:0x06e8  */
    /* JADX WARN: Code duplicated, block: B:352:0x06f6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:353:0x06f8  */
    public static final void a(final CharSequence charSequence, final o82 o82Var, final x86 x86Var, final p82 p82Var, final o82 o82Var2, final o82 o82Var3, final o82 o82Var4, final o82 o82Var5, final boolean z, final boolean z2, final boolean z3, final gt3 gt3Var, final se4 se4Var, final m76 m76Var, final mv0 mv0Var, z92 z92Var, final int i, final int i2) {
        int i3;
        int i4;
        lm2 lm2Var;
        long j;
        float f;
        float f2;
        g83 g83Var;
        float f3;
        int iOrdinal;
        float f4;
        kg6 kg6VarF;
        qx5 qx5Var;
        mg6 mg6VarW;
        int iOrdinal2;
        float f5;
        int iOrdinal3;
        mg6 mg6VarW2;
        lm2 lm2Var2;
        int[] iArr;
        long j2;
        xs0 xs0VarE;
        boolean zF;
        Object objK;
        wz7 wz7Var;
        lm2 lm2Var3;
        long j3;
        lm2 lm2Var4;
        mg6 mg6VarW3;
        xs0 xs0VarE2;
        boolean zF2;
        Object objK2;
        mg6 mg6VarW4;
        Object objK3;
        s86 s86Var;
        jc6 jc6Var;
        jc6 jc6Var2;
        mv0 mv0Var2;
        long j4;
        Object objK4;
        mv0 mv0VarE0;
        Object objK5;
        long j5;
        mv0 mv0VarE1;
        long j6;
        mv0 mv0VarE2;
        long j7;
        mv0 mv0Var3;
        Object objK6;
        ku3 ku3Var;
        boolean z4;
        boolean zF3;
        Object objK7;
        z92 z92Var2 = z92Var;
        z92Var2.X(546805032);
        if ((i & 6) == 0) {
            i3 = i | (z92Var2.d(1) ? 4 : 2);
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= z92Var2.h(charSequence) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= z92Var2.h(o82Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= z92Var2.f(x86Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= z92Var2.h(p82Var) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= z92Var2.h(o82Var2) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= z92Var2.h(o82Var3) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= z92Var2.h(o82Var4) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= z92Var2.h(null) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= z92Var2.h(null) ? 536870912 : 268435456;
        }
        int i5 = i3;
        if ((i2 & 6) == 0) {
            i4 = i2 | (z92Var2.h(o82Var5) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= z92Var2.g(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= z92Var2.g(z2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= z92Var2.g(z3) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= z92Var2.f(gt3Var) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i4 |= z92Var2.f(se4Var) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= z92Var2.f(m76Var) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= z92Var2.h(mv0Var) ? 8388608 : 4194304;
        }
        int i6 = i4;
        if (z92Var2.N(i5 & 1, ((i5 & 306783379) == 306783378 && (i6 & 4793491) == 4793490) ? false : true)) {
            boolean zBooleanValue = ((Boolean) ds3.F(gt3Var, z92Var2, (i6 >> 12) & 14).getValue()).booleanValue();
            lm2 lm2Var5 = lm2.m;
            lm2 lm2Var6 = lm2.l;
            lm2 lm2Var7 = lm2.k;
            if (zBooleanValue) {
                lm2Var = lm2Var7;
            } else {
                lm2Var = charSequence.length() == 0 ? lm2Var6 : lm2Var5;
            }
            if (!z2) {
                j = m76Var.z;
            } else if (z3) {
                j = m76Var.A;
            } else {
                j = zBooleanValue ? m76Var.x : m76Var.y;
            }
            zk6 zk6Var = (zk6) z92Var2.j(bl6.a);
            jc6 jc6Var3 = zk6Var.j;
            jc6 jc6Var4 = zk6Var.l;
            long jB = jc6Var3.b();
            long j8 = ps0.g;
            boolean z5 = (pl6.a(jB, j8) && !pl6.a(jc6Var4.b(), j8)) || (!pl6.a(jc6Var3.b(), j8) && pl6.a(jc6Var4.b(), j8));
            long jB2 = jc6Var4.b();
            if (z5 && jB2 == 16) {
                jB2 = j;
            }
            long jB3 = jc6Var3.b();
            long j9 = (z5 && jB3 == 16) ? j : jB3;
            boolean z6 = z5;
            boolean z7 = p82Var != null;
            rg6 rg6VarQ0 = he.q0(lm2Var, "TextFieldInputState", z92Var2, 48, 0);
            hi4 hi4Var = rg6VarQ0.d;
            g83 g83Var2 = rg6VarQ0.a;
            qx5 qx5VarA = vp2.A(qr3.l, z92Var2);
            ji6 ji6Var = t60.M;
            lm2 lm2Var8 = (lm2) g83Var2.g();
            z92Var2.W(-1436405362);
            int iOrdinal4 = lm2Var8.ordinal();
            float f6 = 0.0f;
            if (iOrdinal4 == 0) {
                f = 1.0f;
            } else {
                if (iOrdinal4 != 1) {
                    if (iOrdinal4 != 2) {
                        lw.q();
                        return;
                    }
                } else if (z7) {
                    f = 0.0f;
                }
                f = 1.0f;
            }
            z92Var2.p(false);
            Float fValueOf = Float.valueOf(f);
            lm2 lm2Var9 = (lm2) hi4Var.getValue();
            z92Var2.W(-1436405362);
            int iOrdinal5 = lm2Var9.ordinal();
            if (iOrdinal5 == 0) {
                f2 = 1.0f;
            } else {
                if (iOrdinal5 != 1) {
                    if (iOrdinal5 != 2) {
                        lw.q();
                        return;
                    }
                } else if (z7) {
                    f2 = 0.0f;
                }
                f2 = 1.0f;
            }
            z92Var2.p(false);
            Float fValueOf2 = Float.valueOf(f2);
            rg6VarQ0.f();
            z92Var2.W(-709912974);
            z92Var2.p(false);
            mg6 mg6VarW5 = he.w(rg6VarQ0, fValueOf, fValueOf2, qx5VarA, ji6Var, z92Var2, 196608);
            qr3 qr3Var = qr3.n;
            qx5 qx5VarA2 = vp2.A(qr3Var, z92Var2);
            qx5 qx5VarA3 = vp2.A(qr3.o, z92Var2);
            lm2 lm2Var10 = (lm2) g83Var2.g();
            z92Var2.W(-1093194547);
            int iOrdinal6 = lm2Var10.ordinal();
            if (iOrdinal6 != 0) {
                g83Var = g83Var2;
                if (iOrdinal6 == 1) {
                    if (z7) {
                    }
                    z92Var2.p(false);
                    Float fValueOf3 = Float.valueOf(f3);
                    lm2 lm2Var11 = (lm2) hi4Var.getValue();
                    z92Var2.W(-1093194547);
                    iOrdinal = lm2Var11.ordinal();
                    if (iOrdinal == 0) {
                        f4 = 1.0f;
                    } else {
                        if (iOrdinal != 1) {
                            if (iOrdinal != 2) {
                                lw.q();
                                return;
                            }
                        } else if (!z7) {
                            f4 = 1.0f;
                        }
                        f4 = 0.0f;
                    }
                    z92Var2.p(false);
                    Float fValueOf4 = Float.valueOf(f4);
                    kg6VarF = rg6VarQ0.f();
                    z92Var2.W(-984009111);
                    if (kg6VarF.b(lm2Var7, lm2Var6) && (kg6VarF.b(lm2Var6, lm2Var7) || kg6VarF.b(lm2Var5, lm2Var6))) {
                        qx5Var = qx5VarA3;
                    } else {
                        qx5Var = qx5VarA2;
                    }
                    z92Var2.p(false);
                    mg6VarW = he.w(rg6VarQ0, fValueOf3, fValueOf4, qx5Var, ji6Var, z92Var2, 196608);
                    lm2 lm2Var12 = (lm2) g83Var.g();
                    z92Var2.W(-1258455321);
                    iOrdinal2 = lm2Var12.ordinal();
                    if (iOrdinal2 == 0) {
                        f5 = 1.0f;
                    } else {
                        if (iOrdinal2 != 1) {
                            if (iOrdinal2 != 2) {
                                lw.q();
                                return;
                            }
                        } else if (z7) {
                            f5 = 0.0f;
                        }
                        f5 = 1.0f;
                    }
                    z92Var2.p(false);
                    Float fValueOf5 = Float.valueOf(f5);
                    lm2 lm2Var13 = (lm2) hi4Var.getValue();
                    z92Var2.W(-1258455321);
                    iOrdinal3 = lm2Var13.ordinal();
                    if (iOrdinal3 == 0) {
                        f6 = 1.0f;
                    } else {
                        if (iOrdinal3 != 1) {
                            if (iOrdinal3 != 2) {
                                lw.q();
                                return;
                            }
                        } else if (!z7) {
                        }
                        f6 = 1.0f;
                    }
                    z92Var2.p(false);
                    Float fValueOf6 = Float.valueOf(f6);
                    rg6VarQ0.f();
                    z92Var2.W(2126293195);
                    z92Var2.p(false);
                    mg6VarW2 = he.w(rg6VarQ0, fValueOf5, fValueOf6, qx5VarA2, ji6Var, z92Var2, 196608);
                    qx5 qx5VarA4 = vp2.A(qr3Var, z92Var2);
                    lm2Var2 = (lm2) hi4Var.getValue();
                    z92Var2.W(-12973394);
                    iArr = t86.a;
                    if (iArr[lm2Var2.ordinal()] == 1) {
                        j2 = jB2;
                    } else {
                        j2 = j9;
                    }
                    z92Var2.p(false);
                    xs0VarE = ps0.e(j2);
                    zF = z92Var2.f(xs0VarE);
                    objK = z92Var2.K();
                    wz7Var = dx0.a;
                    if (zF || objK == wz7Var) {
                        ji6 ji6Var2 = new ji6(fl.p, new yl(xs0VarE, (byte) 2));
                        z92Var2.g0(ji6Var2);
                        objK = ji6Var2;
                    }
                    ji6 ji6Var3 = (ji6) objK;
                    lm2Var3 = (lm2) g83Var.g();
                    z92Var2.W(-12973394);
                    if (iArr[lm2Var3.ordinal()] == 1) {
                        j3 = jB2;
                    } else {
                        j3 = j9;
                    }
                    z92Var2.p(false);
                    ps0 ps0Var = new ps0(j3);
                    lm2Var4 = (lm2) hi4Var.getValue();
                    z92Var2.W(-12973394);
                    if (iArr[lm2Var4.ordinal()] != 1) {
                        jB2 = j9;
                    }
                    z92Var2.p(false);
                    ps0 ps0Var2 = new ps0(jB2);
                    rg6VarQ0.f();
                    z92Var2.W(1954111929);
                    z92Var2.p(false);
                    mg6VarW3 = he.w(rg6VarQ0, ps0Var, ps0Var2, qx5VarA4, ji6Var3, z92Var2, 196608);
                    z92Var2.W(-464752477);
                    z92Var2.p(false);
                    xs0VarE2 = ps0.e(j);
                    zF2 = z92Var2.f(xs0VarE2);
                    objK2 = z92Var2.K();
                    if (zF2 || objK2 == wz7Var) {
                        ji6 ji6Var4 = new ji6(fl.p, new yl(xs0VarE2, (byte) 2));
                        z92Var2.g0(ji6Var4);
                        objK2 = ji6Var4;
                    }
                    ji6 ji6Var5 = (ji6) objK2;
                    z92Var2.W(-464752477);
                    z92Var2.p(false);
                    ps0 ps0Var3 = new ps0(j);
                    z92Var2.W(-464752477);
                    z92Var2.p(false);
                    ps0 ps0Var4 = new ps0(j);
                    rg6VarQ0.f();
                    z92Var2.W(1190923886);
                    z92Var2.p(false);
                    mg6VarW4 = he.w(rg6VarQ0, ps0Var3, ps0Var4, qx5VarA4, ji6Var5, z92Var2, 196608);
                    objK3 = z92Var2.K();
                    if (objK3 == wz7Var) {
                        objK3 = new s86();
                        z92Var2.g0(objK3);
                    }
                    s86Var = (s86) objK3;
                    if (p82Var == null) {
                        z92Var2.W(-1891724857);
                        z92Var2.p(false);
                        mv0Var2 = null;
                        jc6Var = jc6Var3;
                        jc6Var2 = jc6Var4;
                    } else {
                        z92Var2.W(-1891724856);
                        jc6Var = jc6Var3;
                        jc6Var2 = jc6Var4;
                        mv0 mv0VarE3 = ds3.e0(-1076580032, new o86(jc6Var, jc6Var4, mg6VarW5, mg6VarW4, z6, mg6VarW3, p82Var, s86Var), z92Var2);
                        z92Var2.p(false);
                        mv0Var2 = mv0VarE3;
                    }
                    if (!z2) {
                        j4 = m76Var.D;
                    } else if (z3) {
                        j4 = m76Var.E;
                    } else if (zBooleanValue) {
                        j4 = m76Var.B;
                    } else {
                        j4 = m76Var.C;
                    }
                    objK4 = z92Var2.K();
                    if (objK4 == wz7Var) {
                        hq3 hq3Var = hq3.q;
                        jk3 jk3Var = new jk3(mg6VarW, (byte) 1);
                        kr krVar = zv5.a;
                        pd1 pd1Var = new pd1(jk3Var, hq3Var);
                        z92Var2.g0(pd1Var);
                        objK4 = pd1Var;
                    }
                    uy5 uy5Var = (uy5) objK4;
                    if (o82Var2 == null && charSequence.length() == 0 && ((Boolean) uy5Var.getValue()).booleanValue()) {
                        z92Var2.W(-1890614312);
                        mv0VarE0 = ds3.e0(1405547205, new q86(mg6VarW, j4, jc6Var, o82Var2), z92Var2);
                        z92Var2.p(false);
                    } else {
                        z92Var2.W(-1890217110);
                        z92Var2.p(false);
                        mv0VarE0 = null;
                    }
                    objK5 = z92Var2.K();
                    if (objK5 == wz7Var) {
                        hq3 hq3Var2 = hq3.q;
                        jk3 jk3Var2 = new jk3(mg6VarW2, (byte) 2);
                        kr krVar2 = zv5.a;
                        pd1 pd1Var2 = new pd1(jk3Var2, hq3Var2);
                        z92Var2.g0(pd1Var2);
                        objK5 = pd1Var2;
                    }
                    z92Var2.W(-1889500886);
                    z92Var2.p(false);
                    z92Var2.W(-1888924534);
                    z92Var2.p(false);
                    if (!z2) {
                        j5 = m76Var.r;
                    } else if (z3) {
                        j5 = m76Var.s;
                    } else if (zBooleanValue) {
                        j5 = m76Var.p;
                    } else {
                        j5 = m76Var.q;
                    }
                    if (o82Var3 == null) {
                        z92Var2.W(-1888749663);
                        z92Var2.p(false);
                        mv0VarE1 = null;
                    } else {
                        z92Var2.W(-1888749662);
                        mv0VarE1 = ds3.e0(-1736293487, new p86(j5, o82Var3, (byte) 0), z92Var2);
                        z92Var2.p(false);
                    }
                    if (!z2) {
                        j6 = m76Var.v;
                    } else if (z3) {
                        j6 = m76Var.w;
                    } else if (zBooleanValue) {
                        j6 = m76Var.t;
                    } else {
                        j6 = m76Var.u;
                    }
                    if (o82Var4 == null) {
                        z92Var2.W(-1888469888);
                        z92Var2.p(false);
                        mv0VarE2 = null;
                    } else {
                        z92Var2.W(-1888469887);
                        mv0VarE2 = ds3.e0(1334518521, new p86(j6, o82Var4, (byte) 1), z92Var2);
                        z92Var2.p(false);
                    }
                    if (!z2) {
                        j7 = m76Var.H;
                    } else if (z3) {
                        j7 = m76Var.I;
                    } else if (zBooleanValue) {
                        j7 = m76Var.F;
                    } else {
                        j7 = m76Var.G;
                    }
                    if (o82Var5 == null) {
                        z92Var2.W(-1888176380);
                        z92Var2.p(false);
                        mv0Var3 = null;
                    } else {
                        z92Var2.W(-1888176379);
                        mv0 mv0VarE4 = ds3.e0(837168720, new r86(j7, jc6Var2, o82Var5), z92Var2);
                        z92Var2.p(false);
                        mv0Var3 = mv0VarE4;
                    }
                    z92Var2.W(-1886778186);
                    objK6 = z92Var2.K();
                    if (objK6 == wz7Var) {
                        objK6 = ip2.A(new kt5(0L));
                        z92Var2.g0(objK6);
                    }
                    ku3Var = (ku3) objK6;
                    mv0 mv0VarE5 = ds3.e0(528115858, new n86(ku3Var, x86Var, se4Var, mv0Var), z92Var2);
                    mv0 mv0Var4 = mv0VarE0;
                    u86 u86Var = new u86(new bb3(mg6VarW5, uy5.class, "value", "getValue()Ljava/lang/Object;", 0, (byte) 2));
                    if ((i5 & 7168) == 2048) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    zF3 = z4 | z92Var2.f(mg6VarW5);
                    objK7 = z92Var2.K();
                    if (zF3 || objK7 == wz7Var) {
                        objK7 = new i50(x86Var, mg6VarW5, ku3Var);
                        z92Var2.g0(objK7);
                    }
                    ao2.e(o82Var, mv0Var4, mv0Var2, mv0VarE1, mv0VarE2, null, null, z, x86Var, u86Var, (k82) objK7, mv0VarE5, mv0Var3, se4Var, z92Var2, ((i5 >> 3) & 112) | 6 | ((i6 << 21) & 234881024) | ((i5 << 18) & 1879048192), (57344 & (i6 >> 3)) | 384);
                    z92Var2 = z92Var2;
                    z92Var2.p(false);
                } else if (iOrdinal6 != 2) {
                    lw.q();
                    return;
                }
                f3 = 0.0f;
                z92Var2.p(false);
                Float fValueOf7 = Float.valueOf(f3);
                lm2 lm2Var14 = (lm2) hi4Var.getValue();
                z92Var2.W(-1093194547);
                iOrdinal = lm2Var14.ordinal();
                if (iOrdinal == 0) {
                    f4 = 1.0f;
                } else {
                    if (iOrdinal != 1) {
                        if (iOrdinal != 2) {
                            lw.q();
                            return;
                        }
                    } else if (!z7) {
                        f4 = 1.0f;
                    }
                    f4 = 0.0f;
                }
                z92Var2.p(false);
                Float fValueOf8 = Float.valueOf(f4);
                kg6VarF = rg6VarQ0.f();
                z92Var2.W(-984009111);
                if (kg6VarF.b(lm2Var7, lm2Var6)) {
                    qx5Var = qx5VarA2;
                } else {
                    qx5Var = qx5VarA3;
                }
                z92Var2.p(false);
                mg6VarW = he.w(rg6VarQ0, fValueOf7, fValueOf8, qx5Var, ji6Var, z92Var2, 196608);
                lm2 lm2Var15 = (lm2) g83Var.g();
                z92Var2.W(-1258455321);
                iOrdinal2 = lm2Var15.ordinal();
                if (iOrdinal2 == 0) {
                    f5 = 1.0f;
                } else {
                    if (iOrdinal2 != 1) {
                        if (iOrdinal2 != 2) {
                            lw.q();
                            return;
                        }
                    } else if (z7) {
                        f5 = 0.0f;
                    }
                    f5 = 1.0f;
                }
                z92Var2.p(false);
                Float fValueOf9 = Float.valueOf(f5);
                lm2 lm2Var16 = (lm2) hi4Var.getValue();
                z92Var2.W(-1258455321);
                iOrdinal3 = lm2Var16.ordinal();
                if (iOrdinal3 == 0) {
                    f6 = 1.0f;
                } else {
                    if (iOrdinal3 != 1) {
                        if (iOrdinal3 != 2) {
                            lw.q();
                            return;
                        }
                    } else if (!z7) {
                    }
                    f6 = 1.0f;
                }
                z92Var2.p(false);
                Float fValueOf10 = Float.valueOf(f6);
                rg6VarQ0.f();
                z92Var2.W(2126293195);
                z92Var2.p(false);
                mg6VarW2 = he.w(rg6VarQ0, fValueOf9, fValueOf10, qx5VarA2, ji6Var, z92Var2, 196608);
                qx5 qx5VarA5 = vp2.A(qr3Var, z92Var2);
                lm2Var2 = (lm2) hi4Var.getValue();
                z92Var2.W(-12973394);
                iArr = t86.a;
                if (iArr[lm2Var2.ordinal()] == 1) {
                    j2 = jB2;
                } else {
                    j2 = j9;
                }
                z92Var2.p(false);
                xs0VarE = ps0.e(j2);
                zF = z92Var2.f(xs0VarE);
                objK = z92Var2.K();
                wz7Var = dx0.a;
                if (zF) {
                    ji6 ji6Var6 = new ji6(fl.p, new yl(xs0VarE, (byte) 2));
                    z92Var2.g0(ji6Var6);
                    objK = ji6Var6;
                } else {
                    ji6 ji6Var7 = new ji6(fl.p, new yl(xs0VarE, (byte) 2));
                    z92Var2.g0(ji6Var7);
                    objK = ji6Var7;
                }
                ji6 ji6Var8 = (ji6) objK;
                lm2Var3 = (lm2) g83Var.g();
                z92Var2.W(-12973394);
                if (iArr[lm2Var3.ordinal()] == 1) {
                    j3 = jB2;
                } else {
                    j3 = j9;
                }
                z92Var2.p(false);
                ps0 ps0Var5 = new ps0(j3);
                lm2Var4 = (lm2) hi4Var.getValue();
                z92Var2.W(-12973394);
                if (iArr[lm2Var4.ordinal()] != 1) {
                    jB2 = j9;
                }
                z92Var2.p(false);
                ps0 ps0Var6 = new ps0(jB2);
                rg6VarQ0.f();
                z92Var2.W(1954111929);
                z92Var2.p(false);
                mg6VarW3 = he.w(rg6VarQ0, ps0Var5, ps0Var6, qx5VarA5, ji6Var8, z92Var2, 196608);
                z92Var2.W(-464752477);
                z92Var2.p(false);
                xs0VarE2 = ps0.e(j);
                zF2 = z92Var2.f(xs0VarE2);
                objK2 = z92Var2.K();
                if (zF2) {
                    ji6 ji6Var9 = new ji6(fl.p, new yl(xs0VarE2, (byte) 2));
                    z92Var2.g0(ji6Var9);
                    objK2 = ji6Var9;
                } else {
                    ji6 ji6Var10 = new ji6(fl.p, new yl(xs0VarE2, (byte) 2));
                    z92Var2.g0(ji6Var10);
                    objK2 = ji6Var10;
                }
                ji6 ji6Var11 = (ji6) objK2;
                z92Var2.W(-464752477);
                z92Var2.p(false);
                ps0 ps0Var7 = new ps0(j);
                z92Var2.W(-464752477);
                z92Var2.p(false);
                ps0 ps0Var8 = new ps0(j);
                rg6VarQ0.f();
                z92Var2.W(1190923886);
                z92Var2.p(false);
                mg6VarW4 = he.w(rg6VarQ0, ps0Var7, ps0Var8, qx5VarA5, ji6Var11, z92Var2, 196608);
                objK3 = z92Var2.K();
                if (objK3 == wz7Var) {
                    objK3 = new s86();
                    z92Var2.g0(objK3);
                }
                s86Var = (s86) objK3;
                if (p82Var == null) {
                    z92Var2.W(-1891724857);
                    z92Var2.p(false);
                    mv0Var2 = null;
                    jc6Var = jc6Var3;
                    jc6Var2 = jc6Var4;
                } else {
                    z92Var2.W(-1891724856);
                    jc6Var = jc6Var3;
                    jc6Var2 = jc6Var4;
                    mv0 mv0VarE6 = ds3.e0(-1076580032, new o86(jc6Var, jc6Var4, mg6VarW5, mg6VarW4, z6, mg6VarW3, p82Var, s86Var), z92Var2);
                    z92Var2.p(false);
                    mv0Var2 = mv0VarE6;
                }
                if (!z2) {
                    j4 = m76Var.D;
                } else if (z3) {
                    j4 = m76Var.E;
                } else if (zBooleanValue) {
                    j4 = m76Var.B;
                } else {
                    j4 = m76Var.C;
                }
                objK4 = z92Var2.K();
                if (objK4 == wz7Var) {
                    hq3 hq3Var3 = hq3.q;
                    jk3 jk3Var3 = new jk3(mg6VarW, (byte) 1);
                    kr krVar3 = zv5.a;
                    pd1 pd1Var3 = new pd1(jk3Var3, hq3Var3);
                    z92Var2.g0(pd1Var3);
                    objK4 = pd1Var3;
                }
                uy5 uy5Var2 = (uy5) objK4;
                if (o82Var2 == null) {
                    z92Var2.W(-1890217110);
                    z92Var2.p(false);
                    mv0VarE0 = null;
                } else {
                    z92Var2.W(-1890217110);
                    z92Var2.p(false);
                    mv0VarE0 = null;
                }
                objK5 = z92Var2.K();
                if (objK5 == wz7Var) {
                    hq3 hq3Var4 = hq3.q;
                    jk3 jk3Var4 = new jk3(mg6VarW2, (byte) 2);
                    kr krVar4 = zv5.a;
                    pd1 pd1Var4 = new pd1(jk3Var4, hq3Var4);
                    z92Var2.g0(pd1Var4);
                    objK5 = pd1Var4;
                }
                z92Var2.W(-1889500886);
                z92Var2.p(false);
                z92Var2.W(-1888924534);
                z92Var2.p(false);
                if (!z2) {
                    j5 = m76Var.r;
                } else if (z3) {
                    j5 = m76Var.s;
                } else if (zBooleanValue) {
                    j5 = m76Var.p;
                } else {
                    j5 = m76Var.q;
                }
                if (o82Var3 == null) {
                    z92Var2.W(-1888749663);
                    z92Var2.p(false);
                    mv0VarE1 = null;
                } else {
                    z92Var2.W(-1888749662);
                    mv0VarE1 = ds3.e0(-1736293487, new p86(j5, o82Var3, (byte) 0), z92Var2);
                    z92Var2.p(false);
                }
                if (!z2) {
                    j6 = m76Var.v;
                } else if (z3) {
                    j6 = m76Var.w;
                } else if (zBooleanValue) {
                    j6 = m76Var.t;
                } else {
                    j6 = m76Var.u;
                }
                if (o82Var4 == null) {
                    z92Var2.W(-1888469888);
                    z92Var2.p(false);
                    mv0VarE2 = null;
                } else {
                    z92Var2.W(-1888469887);
                    mv0VarE2 = ds3.e0(1334518521, new p86(j6, o82Var4, (byte) 1), z92Var2);
                    z92Var2.p(false);
                }
                if (!z2) {
                    j7 = m76Var.H;
                } else if (z3) {
                    j7 = m76Var.I;
                } else if (zBooleanValue) {
                    j7 = m76Var.F;
                } else {
                    j7 = m76Var.G;
                }
                if (o82Var5 == null) {
                    z92Var2.W(-1888176380);
                    z92Var2.p(false);
                    mv0Var3 = null;
                } else {
                    z92Var2.W(-1888176379);
                    mv0 mv0VarE7 = ds3.e0(837168720, new r86(j7, jc6Var2, o82Var5), z92Var2);
                    z92Var2.p(false);
                    mv0Var3 = mv0VarE7;
                }
                z92Var2.W(-1886778186);
                objK6 = z92Var2.K();
                if (objK6 == wz7Var) {
                    objK6 = ip2.A(new kt5(0L));
                    z92Var2.g0(objK6);
                }
                ku3Var = (ku3) objK6;
                mv0 mv0VarE8 = ds3.e0(528115858, new n86(ku3Var, x86Var, se4Var, mv0Var), z92Var2);
                mv0 mv0Var5 = mv0VarE0;
                u86 u86Var2 = new u86(new bb3(mg6VarW5, uy5.class, "value", "getValue()Ljava/lang/Object;", 0, (byte) 2));
                if ((i5 & 7168) == 2048) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                zF3 = z4 | z92Var2.f(mg6VarW5);
                objK7 = z92Var2.K();
                if (zF3) {
                    objK7 = new i50(x86Var, mg6VarW5, ku3Var);
                    z92Var2.g0(objK7);
                } else {
                    objK7 = new i50(x86Var, mg6VarW5, ku3Var);
                    z92Var2.g0(objK7);
                }
                ao2.e(o82Var, mv0Var5, mv0Var2, mv0VarE1, mv0VarE2, null, null, z, x86Var, u86Var2, (k82) objK7, mv0VarE8, mv0Var3, se4Var, z92Var2, ((i5 >> 3) & 112) | 6 | ((i6 << 21) & 234881024) | ((i5 << 18) & 1879048192), (57344 & (i6 >> 3)) | 384);
                z92Var2 = z92Var2;
                z92Var2.p(false);
            } else {
                g83Var = g83Var2;
            }
            f3 = 1.0f;
            z92Var2.p(false);
            Float fValueOf11 = Float.valueOf(f3);
            lm2 lm2Var17 = (lm2) hi4Var.getValue();
            z92Var2.W(-1093194547);
            iOrdinal = lm2Var17.ordinal();
            if (iOrdinal == 0) {
                f4 = 1.0f;
            } else {
                if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        lw.q();
                        return;
                    }
                } else if (!z7) {
                    f4 = 1.0f;
                }
                f4 = 0.0f;
            }
            z92Var2.p(false);
            Float fValueOf12 = Float.valueOf(f4);
            kg6VarF = rg6VarQ0.f();
            z92Var2.W(-984009111);
            if (kg6VarF.b(lm2Var7, lm2Var6)) {
                qx5Var = qx5VarA2;
            } else {
                qx5Var = qx5VarA3;
            }
            z92Var2.p(false);
            mg6VarW = he.w(rg6VarQ0, fValueOf11, fValueOf12, qx5Var, ji6Var, z92Var2, 196608);
            lm2 lm2Var18 = (lm2) g83Var.g();
            z92Var2.W(-1258455321);
            iOrdinal2 = lm2Var18.ordinal();
            if (iOrdinal2 == 0) {
                f5 = 1.0f;
            } else {
                if (iOrdinal2 != 1) {
                    if (iOrdinal2 != 2) {
                        lw.q();
                        return;
                    }
                } else if (z7) {
                    f5 = 0.0f;
                }
                f5 = 1.0f;
            }
            z92Var2.p(false);
            Float fValueOf13 = Float.valueOf(f5);
            lm2 lm2Var19 = (lm2) hi4Var.getValue();
            z92Var2.W(-1258455321);
            iOrdinal3 = lm2Var19.ordinal();
            if (iOrdinal3 == 0) {
                f6 = 1.0f;
            } else {
                if (iOrdinal3 != 1) {
                    if (iOrdinal3 != 2) {
                        lw.q();
                        return;
                    }
                } else if (!z7) {
                }
                f6 = 1.0f;
            }
            z92Var2.p(false);
            Float fValueOf14 = Float.valueOf(f6);
            rg6VarQ0.f();
            z92Var2.W(2126293195);
            z92Var2.p(false);
            mg6VarW2 = he.w(rg6VarQ0, fValueOf13, fValueOf14, qx5VarA2, ji6Var, z92Var2, 196608);
            qx5 qx5VarA6 = vp2.A(qr3Var, z92Var2);
            lm2Var2 = (lm2) hi4Var.getValue();
            z92Var2.W(-12973394);
            iArr = t86.a;
            if (iArr[lm2Var2.ordinal()] == 1) {
                j2 = jB2;
            } else {
                j2 = j9;
            }
            z92Var2.p(false);
            xs0VarE = ps0.e(j2);
            zF = z92Var2.f(xs0VarE);
            objK = z92Var2.K();
            wz7Var = dx0.a;
            if (zF) {
                ji6 ji6Var12 = new ji6(fl.p, new yl(xs0VarE, (byte) 2));
                z92Var2.g0(ji6Var12);
                objK = ji6Var12;
            } else {
                ji6 ji6Var13 = new ji6(fl.p, new yl(xs0VarE, (byte) 2));
                z92Var2.g0(ji6Var13);
                objK = ji6Var13;
            }
            ji6 ji6Var14 = (ji6) objK;
            lm2Var3 = (lm2) g83Var.g();
            z92Var2.W(-12973394);
            if (iArr[lm2Var3.ordinal()] == 1) {
                j3 = jB2;
            } else {
                j3 = j9;
            }
            z92Var2.p(false);
            ps0 ps0Var9 = new ps0(j3);
            lm2Var4 = (lm2) hi4Var.getValue();
            z92Var2.W(-12973394);
            if (iArr[lm2Var4.ordinal()] != 1) {
                jB2 = j9;
            }
            z92Var2.p(false);
            ps0 ps0Var10 = new ps0(jB2);
            rg6VarQ0.f();
            z92Var2.W(1954111929);
            z92Var2.p(false);
            mg6VarW3 = he.w(rg6VarQ0, ps0Var9, ps0Var10, qx5VarA6, ji6Var14, z92Var2, 196608);
            z92Var2.W(-464752477);
            z92Var2.p(false);
            xs0VarE2 = ps0.e(j);
            zF2 = z92Var2.f(xs0VarE2);
            objK2 = z92Var2.K();
            if (zF2) {
                ji6 ji6Var15 = new ji6(fl.p, new yl(xs0VarE2, (byte) 2));
                z92Var2.g0(ji6Var15);
                objK2 = ji6Var15;
            } else {
                ji6 ji6Var16 = new ji6(fl.p, new yl(xs0VarE2, (byte) 2));
                z92Var2.g0(ji6Var16);
                objK2 = ji6Var16;
            }
            ji6 ji6Var17 = (ji6) objK2;
            z92Var2.W(-464752477);
            z92Var2.p(false);
            ps0 ps0Var11 = new ps0(j);
            z92Var2.W(-464752477);
            z92Var2.p(false);
            ps0 ps0Var12 = new ps0(j);
            rg6VarQ0.f();
            z92Var2.W(1190923886);
            z92Var2.p(false);
            mg6VarW4 = he.w(rg6VarQ0, ps0Var11, ps0Var12, qx5VarA6, ji6Var17, z92Var2, 196608);
            objK3 = z92Var2.K();
            if (objK3 == wz7Var) {
                objK3 = new s86();
                z92Var2.g0(objK3);
            }
            s86Var = (s86) objK3;
            if (p82Var == null) {
                z92Var2.W(-1891724857);
                z92Var2.p(false);
                mv0Var2 = null;
                jc6Var = jc6Var3;
                jc6Var2 = jc6Var4;
            } else {
                z92Var2.W(-1891724856);
                jc6Var = jc6Var3;
                jc6Var2 = jc6Var4;
                mv0 mv0VarE9 = ds3.e0(-1076580032, new o86(jc6Var, jc6Var4, mg6VarW5, mg6VarW4, z6, mg6VarW3, p82Var, s86Var), z92Var2);
                z92Var2.p(false);
                mv0Var2 = mv0VarE9;
            }
            if (!z2) {
                j4 = m76Var.D;
            } else if (z3) {
                j4 = m76Var.E;
            } else if (zBooleanValue) {
                j4 = m76Var.B;
            } else {
                j4 = m76Var.C;
            }
            objK4 = z92Var2.K();
            if (objK4 == wz7Var) {
                hq3 hq3Var5 = hq3.q;
                jk3 jk3Var5 = new jk3(mg6VarW, (byte) 1);
                kr krVar5 = zv5.a;
                pd1 pd1Var5 = new pd1(jk3Var5, hq3Var5);
                z92Var2.g0(pd1Var5);
                objK4 = pd1Var5;
            }
            uy5 uy5Var3 = (uy5) objK4;
            if (o82Var2 == null) {
                z92Var2.W(-1890217110);
                z92Var2.p(false);
                mv0VarE0 = null;
            } else {
                z92Var2.W(-1890217110);
                z92Var2.p(false);
                mv0VarE0 = null;
            }
            objK5 = z92Var2.K();
            if (objK5 == wz7Var) {
                hq3 hq3Var6 = hq3.q;
                jk3 jk3Var6 = new jk3(mg6VarW2, (byte) 2);
                kr krVar6 = zv5.a;
                pd1 pd1Var6 = new pd1(jk3Var6, hq3Var6);
                z92Var2.g0(pd1Var6);
                objK5 = pd1Var6;
            }
            z92Var2.W(-1889500886);
            z92Var2.p(false);
            z92Var2.W(-1888924534);
            z92Var2.p(false);
            if (!z2) {
                j5 = m76Var.r;
            } else if (z3) {
                j5 = m76Var.s;
            } else if (zBooleanValue) {
                j5 = m76Var.p;
            } else {
                j5 = m76Var.q;
            }
            if (o82Var3 == null) {
                z92Var2.W(-1888749663);
                z92Var2.p(false);
                mv0VarE1 = null;
            } else {
                z92Var2.W(-1888749662);
                mv0VarE1 = ds3.e0(-1736293487, new p86(j5, o82Var3, (byte) 0), z92Var2);
                z92Var2.p(false);
            }
            if (!z2) {
                j6 = m76Var.v;
            } else if (z3) {
                j6 = m76Var.w;
            } else if (zBooleanValue) {
                j6 = m76Var.t;
            } else {
                j6 = m76Var.u;
            }
            if (o82Var4 == null) {
                z92Var2.W(-1888469888);
                z92Var2.p(false);
                mv0VarE2 = null;
            } else {
                z92Var2.W(-1888469887);
                mv0VarE2 = ds3.e0(1334518521, new p86(j6, o82Var4, (byte) 1), z92Var2);
                z92Var2.p(false);
            }
            if (!z2) {
                j7 = m76Var.H;
            } else if (z3) {
                j7 = m76Var.I;
            } else if (zBooleanValue) {
                j7 = m76Var.F;
            } else {
                j7 = m76Var.G;
            }
            if (o82Var5 == null) {
                z92Var2.W(-1888176380);
                z92Var2.p(false);
                mv0Var3 = null;
            } else {
                z92Var2.W(-1888176379);
                mv0 mv0VarE10 = ds3.e0(837168720, new r86(j7, jc6Var2, o82Var5), z92Var2);
                z92Var2.p(false);
                mv0Var3 = mv0VarE10;
            }
            z92Var2.W(-1886778186);
            objK6 = z92Var2.K();
            if (objK6 == wz7Var) {
                objK6 = ip2.A(new kt5(0L));
                z92Var2.g0(objK6);
            }
            ku3Var = (ku3) objK6;
            mv0 mv0VarE11 = ds3.e0(528115858, new n86(ku3Var, x86Var, se4Var, mv0Var), z92Var2);
            mv0 mv0Var6 = mv0VarE0;
            u86 u86Var3 = new u86(new bb3(mg6VarW5, uy5.class, "value", "getValue()Ljava/lang/Object;", 0, (byte) 2));
            if ((i5 & 7168) == 2048) {
                z4 = true;
            } else {
                z4 = false;
            }
            zF3 = z4 | z92Var2.f(mg6VarW5);
            objK7 = z92Var2.K();
            if (zF3) {
                objK7 = new i50(x86Var, mg6VarW5, ku3Var);
                z92Var2.g0(objK7);
            } else {
                objK7 = new i50(x86Var, mg6VarW5, ku3Var);
                z92Var2.g0(objK7);
            }
            ao2.e(o82Var, mv0Var6, mv0Var2, mv0VarE1, mv0VarE2, null, null, z, x86Var, u86Var3, (k82) objK7, mv0VarE11, mv0Var3, se4Var, z92Var2, ((i5 >> 3) & 112) | 6 | ((i6 << 21) & 234881024) | ((i5 << 18) & 1879048192), (57344 & (i6 >> 3)) | 384);
            z92Var2 = z92Var2;
            z92Var2.p(false);
        } else {
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.k86
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = hw2.z(i | 1);
                    int iZ2 = hw2.z(i2);
                    et2.a(charSequence, o82Var, x86Var, p82Var, o82Var2, o82Var3, o82Var4, o82Var5, z, z2, z3, gt3Var, se4Var, m76Var, mv0Var, (z92) obj, iZ, iZ2);
                    return nm6.a;
                }
            };
        }
    }

    public static final void b(long j, jc6 jc6Var, o82 o82Var, z92 z92Var, final int i) {
        z92 z92Var2;
        final o82 o82Var2;
        final jc6 jc6Var2;
        final long j2;
        z92Var.X(396611577);
        int i2 = (z92Var.e(j) ? 4 : 2) | i | (z92Var.f(jc6Var) ? 32 : 16);
        if ((i & 384) == 0) {
            i2 |= z92Var.h(o82Var) ? 256 : 128;
        }
        if (z92Var.N(i2 & 1, (i2 & 147) != 146)) {
            z92Var2 = z92Var;
            hq2.d(j, jc6Var, o82Var, z92Var2, i2 & 1022);
            j2 = j;
            jc6Var2 = jc6Var;
            o82Var2 = o82Var;
        } else {
            z92Var2 = z92Var;
            o82Var2 = o82Var;
            jc6Var2 = jc6Var;
            j2 = j;
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.l86
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    et2.b(j2, jc6Var2, o82Var2, (z92) obj, hw2.z(i | 1));
                    return nm6.a;
                }
            };
        }
    }

    public static final void c(long j, o82 o82Var, z92 z92Var, int i) {
        z92Var.X(590397809);
        int i2 = (z92Var.e(j) ? 4 : 2) | i | (z92Var.h(o82Var) ? 32 : 16);
        if (z92Var.N(i2 & 1, (i2 & 19) != 18)) {
            b91.f(e01.a.a(new ps0(j)), o82Var, z92Var, (i2 & 112) | 8);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new qe(j, o82Var, i);
        }
    }

    public static final void d(xu5 xu5Var, lq3 lq3Var, z92 z92Var, int i) {
        Object obj;
        Object obj2 = cw0.a;
        z92Var.X(-977568115);
        int i2 = (i & 6) == 0 ? (z92Var.f(xu5Var) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= z92Var.f(lq3Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= z92Var.h(obj2) ? 256 : 128;
        }
        if (z92Var.N(i2 & 1, (i2 & 147) != 146)) {
            String strS = ip2.s(R.string.m3c_snackbar_pane_title, z92Var);
            Object objK = z92Var.K();
            if (objK == dx0.a) {
                obj = objK;
                fx1 fx1Var = new fx1();
                fx1Var.a = new Object();
                fx1Var.b = new ArrayList();
                z92Var.g0(fx1Var);
                obj = fx1Var;
            }
            obj = objK;
            fx1 fx1Var2 = (fx1) obj;
            Object obj3 = fx1Var2.a;
            ArrayList arrayList = fx1Var2.b;
            if (qp2.o(xu5Var, obj3)) {
                z92Var.W(1443908949);
                z92Var.p(false);
            } else {
                z92Var.W(1154891761);
                fx1Var2.a = xu5Var;
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    arrayList2.add((xu5) ((ex1) arrayList.get(i3)).c());
                }
                ArrayList arrayList3 = new ArrayList(arrayList2);
                if (!arrayList3.contains(xu5Var)) {
                    arrayList3.add(xu5Var);
                }
                arrayList.clear();
                ArrayList arrayList4 = new ArrayList(arrayList3.size());
                int size2 = arrayList3.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    Object obj4 = arrayList3.get(i4);
                    if (obj4 != null) {
                        arrayList4.add(obj4);
                    }
                }
                int size3 = arrayList4.size();
                for (int i5 = 0; i5 < size3; i5++) {
                    xu5 xu5Var2 = (xu5) arrayList4.get(i5);
                    arrayList.add(new ex1(xu5Var2, ds3.e0(-1952400805, new uu5(xu5Var2, xu5Var, fx1Var2, strS), z92Var)));
                }
                z92Var.p(false);
            }
            am3 am3VarC = g70.c(lr0.l, false);
            int iB = y75.B(z92Var);
            zl4 zl4VarL = z92Var.l();
            lq3 lq3VarD0 = he.d0(z92Var, lq3Var);
            xw0.c.getClass();
            z92Var.Z();
            if (z92Var.S) {
                z92Var.k(i63.c0);
            } else {
                z92Var.j0();
            }
            qu2.M(wz7.p, z92Var, am3VarC);
            qu2.M(wz7.o, z92Var, zl4VarL);
            tv0 tv0Var = wz7.q;
            if (z92Var.S || !qp2.o(z92Var.K(), Integer.valueOf(iB))) {
                ps4.s(iB, z92Var, iB, tv0Var);
            }
            qu2.M(wz7.n, z92Var, lq3VarD0);
            s05 s05VarW = z92Var.w();
            if (s05VarW == null) {
                lw.r("no recompose scope found");
                return;
            }
            s05VarW.b |= 1;
            fx1Var2.c = s05VarW;
            z92Var.W(-1888182177);
            int size4 = arrayList.size();
            for (int i6 = 0; i6 < size4; i6++) {
                ex1 ex1Var = (ex1) arrayList.get(i6);
                xu5 xu5Var3 = (xu5) ex1Var.a();
                p82 p82VarB = ex1Var.b();
                z92Var.U(1325010085, xu5Var3);
                ((mv0) p82VarB).f(ds3.e0(-1893791890, new vu5(xu5Var3, (byte) 0), z92Var), z92Var, 6);
                z92Var.p(false);
            }
            z92Var.p(false);
            z92Var.p(true);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new kv0(xu5Var, lq3Var, i);
        }
    }

    public static dt2 e() {
        return new dt2(null);
    }

    public static final void f(final Object obj, final int i, final ha3 ha3Var, final mv0 mv0Var, z92 z92Var, final int i2) {
        int i3;
        z92Var.X(872548579);
        if ((i2 & 6) == 0) {
            i3 = (z92Var.h(obj) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= z92Var.d(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= z92Var.h(ha3Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= z92Var.h(mv0Var) ? 2048 : 1024;
        }
        if (z92Var.N(i3 & 1, (i3 & 1171) != 1170)) {
            boolean zF = z92Var.f(obj) | z92Var.f(ha3Var);
            Object objK = z92Var.K();
            Object obj2 = dx0.a;
            if (zF || objK == obj2) {
                objK = new fa3(obj, ha3Var);
                z92Var.g0(objK);
            }
            fa3 fa3Var = (fa3) objK;
            fa3Var.c = i;
            hi4 hi4Var = fa3Var.g;
            ox4 ox4Var = sm4.a;
            fa3 fa3Var2 = (fa3) z92Var.j(ox4Var);
            jv5 jv5VarS = qu2.s();
            k82 k82VarE = jv5VarS != null ? jv5VarS.e() : null;
            jv5 jv5VarZ = qu2.z(jv5VarS);
            try {
                if (fa3Var2 != ((fa3) hi4Var.getValue())) {
                    hi4Var.setValue(fa3Var2);
                    if (fa3Var.d > 0) {
                        fa3 fa3Var3 = fa3Var.e;
                        if (fa3Var3 != null) {
                            fa3Var3.b();
                        }
                        if (fa3Var2 != null) {
                            fa3Var2.a();
                        } else {
                            fa3Var2 = null;
                        }
                        fa3Var.e = fa3Var2;
                    }
                }
                qu2.G(jv5VarS, jv5VarZ, k82VarE);
                boolean zF2 = z92Var.f(fa3Var);
                Object objK2 = z92Var.K();
                if (zF2 || objK2 == obj2) {
                    objK2 = new b6(fa3Var, (byte) 13);
                    z92Var.g0(objK2);
                }
                rl3.f(fa3Var, (k82) objK2, z92Var);
                b91.f(ox4Var.a(fa3Var), mv0Var, z92Var, ((i3 >> 6) & 112) | 8);
            } catch (Throwable th) {
                qu2.G(jv5VarS, jv5VarZ, k82VarE);
                throw th;
            }
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.ga3
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    et2.f(obj, i, ha3Var, mv0Var, (z92) obj3, hw2.z(i2 | 1));
                    return nm6.a;
                }
            };
        }
    }

    public static final void g(av5 av5Var, lq3 lq3Var, p82 p82Var, z92 z92Var, int i) {
        lq3 lq3Var2;
        z92Var.X(-1077081618);
        int i2 = (z92Var.f(av5Var) ? 4 : 2) | i | 432;
        if (z92Var.N(i2 & 1, (i2 & 147) != 146)) {
            p82Var = cw0.a;
            xu5 xu5Var = (xu5) av5Var.b.getValue();
            z2 z2Var = (z2) z92Var.j(ay0.a);
            boolean zF = z92Var.f(xu5Var) | z92Var.h(z2Var);
            Object objK = z92Var.K();
            if (zF || objK == dx0.a) {
                objK = new gn0(xu5Var, z2Var, null, (byte) 8);
                z92Var.g0(objK);
            }
            rl3.i((o82) objK, z92Var, xu5Var);
            xu5 xu5Var2 = (xu5) av5Var.b.getValue();
            iq3 iq3Var = iq3.k;
            d(xu5Var2, iq3Var, z92Var, 432);
            lq3Var2 = iq3Var;
        } else {
            z92Var.Q();
            lq3Var2 = lq3Var;
        }
        p82 p82Var2 = p82Var;
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new yx0(av5Var, lq3Var2, p82Var2, i, (byte) 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x004b  */
    /* JADX WARN: Code duplicated, block: B:23:0x0058 A[LOOP:0: B:19:0x0049->B:23:0x0058, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x0031 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003d -> B:18:0x0040). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object h(com.aibrowser.runtime.d36 r6, com.aibrowser.runtime.s10 r7) {
        /*
            boolean r0 = r7 instanceof com.aibrowser.runtime.dl5
            if (r0 == 0) goto L13
            r0 = r7
            com.aibrowser.runtime.dl5 r0 = (com.aibrowser.runtime.dl5) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            com.aibrowser.runtime.dl5 r0 = new com.aibrowser.runtime.dl5
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.l
            int r1 = r0.m
            r2 = 1
            if (r1 == 0) goto L2e
            if (r1 != r2) goto L27
            com.aibrowser.runtime.d36 r6 = r0.k
            M(r7)
            goto L40
        L27:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r6)
            r6 = 0
            return r6
        L2e:
            M(r7)
        L31:
            r0.k = r6
            r0.m = r2
            com.aibrowser.runtime.uo4 r7 = com.aibrowser.runtime.uo4.l
            java.lang.Object r7 = r6.b(r7, r0)
            com.aibrowser.runtime.e31 r1 = com.aibrowser.runtime.e31.k
            if (r7 != r1) goto L40
            return r1
        L40:
            com.aibrowser.runtime.to4 r7 = (com.aibrowser.runtime.to4) r7
            java.util.List r1 = r7.a
            int r3 = r1.size()
            r4 = 0
        L49:
            if (r4 >= r3) goto L5b
            java.lang.Object r5 = r1.get(r4)
            com.aibrowser.runtime.ap4 r5 = (com.aibrowser.runtime.ap4) r5
            boolean r5 = com.aibrowser.runtime.qu2.k(r5)
            if (r5 != 0) goto L58
            goto L31
        L58:
            int r4 = r4 + 1
            goto L49
        L5b:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.et2.h(com.aibrowser.runtime.d36, com.aibrowser.runtime.s10):java.lang.Object");
    }

    public static final Object i(fp4 fp4Var, sr3 sr3Var, i76 i76Var, g11 g11Var) {
        f36 f36Var = (f36) fp4Var;
        f36Var.getClass();
        Object objJ = he.j(fp4Var, new vs4(new yf(t60.Q(f36Var).K), sr3Var, i76Var, null), g11Var);
        return objJ == e31.k ? objJ : nm6.a;
    }

    public static final void j(String str) {
        if (str.length() > 127) {
            str = str.substring(0, 127);
        }
        Trace.beginSection(str);
    }

    public static final void k(u21 u21Var, CancellationException cancellationException) {
        bt2 bt2Var = (bt2) u21Var.b0(lr0.G);
        if (bt2Var != null) {
            bt2Var.a(cancellationException);
        }
    }

    public static void l(String str, Object obj) {
        if (obj != null) {
            return;
        }
        zu3.f(str);
    }

    public static double m(double d, double d2, double d3) {
        if (d2 <= d3) {
            if (d < d2) {
                return d2;
            }
            return d > d3 ? d3 : d;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d3 + " is less than minimum " + d2 + '.');
    }

    public static float n(float f, float f2, float f3) {
        if (f2 <= f3) {
            if (f < f2) {
                return f2;
            }
            return f > f3 ? f3 : f;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f3 + " is less than minimum " + f2 + '.');
    }

    public static int o(int i, int i2, int i3) {
        if (i2 <= i3) {
            if (i < i2) {
                return i2;
            }
            return i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + '.');
    }

    public static long p(long j, long j2, long j3) {
        if (j2 <= j3) {
            if (j < j2) {
                return j2;
            }
            return j > j3 ? j3 : j;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j3 + " is less than minimum " + j2 + '.');
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bc  */
    public static final zz2 q(gy2 gy2Var, zz2... zz2VarArr) {
        Object obj;
        zz2 zz2Var;
        Field field;
        Object obj2;
        zz2 zz2VarE;
        Field field2;
        gy2Var.getClass();
        Class clsM = hw2.m(gy2Var);
        zz2[] zz2VarArr2 = (zz2[]) Arrays.copyOf(zz2VarArr, zz2VarArr.length);
        if (clsM.isEnum() && clsM.getAnnotation(tn5.class) == null && clsM.getAnnotation(kp4.class) == null) {
            Object[] enumConstants = clsM.getEnumConstants();
            String canonicalName = clsM.getCanonicalName();
            canonicalName.getClass();
            enumConstants.getClass();
            return new au1(canonicalName, (Enum[]) enumConstants);
        }
        zz2[] zz2VarArr3 = (zz2[]) Arrays.copyOf(zz2VarArr2, zz2VarArr2.length);
        np4 np4Var = null;
        try {
            Field declaredField = clsM.getDeclaredField("Companion");
            declaredField.setAccessible(true);
            obj = declaredField.get(null);
        } catch (Throwable unused) {
            obj = null;
        }
        zz2 zz2VarE2 = obj == null ? null : E(obj, (zz2[]) Arrays.copyOf(zz2VarArr3, zz2VarArr3.length));
        if (zz2VarE2 != null) {
            return zz2VarE2;
        }
        String canonicalName2 = clsM.getCanonicalName();
        if (canonicalName2 == null || q06.c0(canonicalName2, "java.", false) || q06.c0(canonicalName2, "kotlin.", false)) {
            zz2Var = null;
        } else {
            Field[] declaredFields = clsM.getDeclaredFields();
            declaredFields.getClass();
            int length = declaredFields.length;
            Field field3 = null;
            int i = 0;
            boolean z = false;
            while (true) {
                if (i >= length) {
                    if (!z) {
                        break;
                    }
                    break;
                }
                Field field4 = declaredFields[i];
                if (qp2.o(field4.getName(), "INSTANCE") && qp2.o(field4.getType(), clsM) && Modifier.isStatic(field4.getModifiers())) {
                    if (!z) {
                        z = true;
                        field3 = field4;
                    }
                }
                i++;
                field3 = null;
                break;
            }
            if (field3 == null) {
                zz2Var = null;
            } else {
                Object obj3 = field3.get(null);
                Method[] methods = clsM.getMethods();
                methods.getClass();
                int length2 = methods.length;
                Method method = null;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    if (i2 >= length2) {
                        if (!z2) {
                            break;
                        }
                        break;
                    }
                    Method method2 = methods[i2];
                    if (qp2.o(method2.getName(), "serializer")) {
                        Class<?>[] parameterTypes = method2.getParameterTypes();
                        parameterTypes.getClass();
                        if (parameterTypes.length == 0 && qp2.o(method2.getReturnType(), zz2.class)) {
                            if (!z2) {
                                z2 = true;
                                method = method2;
                            }
                        }
                    }
                    i2++;
                    method = null;
                    break;
                }
                if (method == null) {
                    zz2Var = null;
                } else {
                    Object objInvoke = method.invoke(obj3, null);
                    if (objInvoke instanceof zz2) {
                        zz2Var = (zz2) objInvoke;
                    } else {
                        zz2Var = null;
                    }
                }
            }
        }
        if (zz2Var != null) {
            return zz2Var;
        }
        zz2[] zz2VarArr4 = (zz2[]) Arrays.copyOf(zz2VarArr2, zz2VarArr2.length);
        Field[] declaredFields2 = clsM.getDeclaredFields();
        declaredFields2.getClass();
        int length3 = declaredFields2.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length3) {
                field = null;
                break;
            }
            field = declaredFields2[i3];
            if (Modifier.isStatic(field.getModifiers()) && field.getType().getAnnotation(hv3.class) != null) {
                break;
            }
            i3++;
        }
        if (field == null) {
            obj2 = null;
        } else {
            try {
                field.setAccessible(true);
                obj2 = field.get(null);
            } catch (Throwable unused2) {
                obj2 = null;
            }
        }
        if (obj2 == null || (zz2VarE = E(obj2, (zz2[]) Arrays.copyOf(zz2VarArr4, zz2VarArr4.length))) == null) {
            try {
                Class<?>[] declaredClasses = clsM.getDeclaredClasses();
                declaredClasses.getClass();
                int length4 = declaredClasses.length;
                Class<?> cls = null;
                int i4 = 0;
                boolean z3 = false;
                while (true) {
                    if (i4 < length4) {
                        Class<?> cls2 = declaredClasses[i4];
                        if (cls2.getSimpleName().equals("$serializer")) {
                            if (!z3) {
                                z3 = true;
                                cls = cls2;
                            }
                        }
                        i4++;
                    } else if (!z3) {
                    }
                    cls = null;
                    break;
                }
                Object obj4 = (cls == null || (field2 = cls.getField("INSTANCE")) == null) ? null : field2.get(null);
                zz2VarE = obj4 instanceof zz2 ? (zz2) obj4 : null;
            } catch (NoSuchFieldException unused3) {
            }
        }
        zz2 zz2Var2 = zz2VarE;
        if (zz2Var2 != null) {
            return zz2Var2;
        }
        if (clsM.getAnnotation(kp4.class) == null) {
            tn5 tn5Var = (tn5) clsM.getAnnotation(tn5.class);
            if (tn5Var != null) {
                Class clsWith = tn5Var.with();
                g35 g35Var = f35.a;
                if (g35Var.b(clsWith).equals(g35Var.b(np4.class))) {
                    np4Var = new np4(f35.a.b(clsM));
                }
            }
        } else {
            np4Var = new np4(f35.a.b(clsM));
        }
        return np4Var;
    }

    public static final a65 r(Throwable th) {
        th.getClass();
        return new a65(th);
    }

    public static final void s(u21 u21Var) {
        bt2 bt2Var = (bt2) u21Var.b0(lr0.G);
        if (bt2Var != null && !bt2Var.b()) {
            throw bt2Var.t();
        }
    }

    public static final long t(long j, boolean z, int i, float f) {
        int iH = ((z || i == 2 || i == 4 || i == 5) && tz0.d(j)) ? tz0.h(j) : Integer.MAX_VALUE;
        if (tz0.j(j) != iH) {
            iH = o(fo2.i(f), tz0.j(j), iH);
        }
        return rl3.G(0, iH, 0, tz0.g(j));
    }

    public static final int u(String str, Bundle bundle) {
        str.getClass();
        int i = bundle.getInt(str, Integer.MIN_VALUE);
        if (i != Integer.MIN_VALUE || bundle.getInt(str, Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i;
        }
        gs7.c(str);
        throw null;
    }

    public static final bt2 v(u21 u21Var) {
        bt2 bt2Var = (bt2) u21Var.b0(lr0.G);
        if (bt2Var != null) {
            return bt2Var;
        }
        lw.i("Current context doesn't contain Job in it: ", u21Var);
        return null;
    }

    public static final ab w(x86 x86Var) {
        if (x86Var instanceof x86) {
            return lr0.x;
        }
        zu3.v("Unknown position: ", x86Var);
        return null;
    }

    public static final ViewParent x(View view) {
        view.getClass();
        ViewParent parent = view.getParent();
        if (parent != null) {
            return parent;
        }
        Object tag = view.getTag(R.id.view_tree_disjoint_parent);
        if (tag instanceof ViewParent) {
            return (ViewParent) tag;
        }
        return null;
    }

    public static final Bundle y(String str, Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(str);
        if (bundle2 != null) {
            return bundle2;
        }
        gs7.c(str);
        throw null;
    }

    public static final ArrayList z(String str, Bundle bundle) {
        ArrayList arrayListC = Build.VERSION.SDK_INT >= 34 ? ue0.c(bundle, str, hw2.m(f35.a.b(Bundle.class))) : bundle.getParcelableArrayList(str);
        if (arrayListC != null) {
            return arrayListC;
        }
        gs7.c(str);
        throw null;
    }

    public int hashCode() {
        switch (this.a) {
            case 13:
                return toString().hashCode();
            default:
                return super.hashCode();
        }
    }

    public String toString() {
        switch (this.a) {
            case 13:
                String strC = f35.a.b(getClass()).C();
                strC.getClass();
                return strC;
            default:
                return super.toString();
        }
    }
}
