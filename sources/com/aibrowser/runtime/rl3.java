package com.aibrowser.runtime;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import com.google.ai.edge.litertlm.R;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class rl3 {
    public static final vs0 A;
    public static final vs0 B;
    public static final vs0 C;
    public static final vs0 D;
    public static final vs0 E;
    public static final vs0 F;
    public static final vs0 G;
    public static final vs0 H;
    public static final vs0 I;
    public static final vs0 J;
    public static final vs0 K;
    public static final mr6 L;
    public static final lr0 M;
    public static final nv5 N;
    public static final nv5 O;
    public static final oz1 P;
    public static final Object[] a = new Object[0];
    public static final int[] b = new int[0];
    public static final long[] c = new long[0];
    public static final Object[] d = new Object[0];
    public static final ej1 e = new ej1();
    public static final hq3 f = new hq3((byte) 14);
    public static final pc2 g = new pc2((byte) 26);
    public static final vs0 h;
    public static final dq5 i;
    public static final vs0 j;
    public static final vs0 k;
    public static final vs0 l;
    public static final vs0 m;
    public static final vs0 n;
    public static final vs0 o;
    public static final vs0 p;
    public static final vs0 q;
    public static final vs0 r;
    public static final vs0 s;
    public static final vs0 t;
    public static final vs0 u;
    public static final vs0 v;
    public static final vs0 w;
    public static final vs0 x;
    public static final vs0 y;
    public static final vs0 z;

    static {
        vs0 vs0Var = vs0.v;
        h = vs0Var;
        i = dq5.m;
        vs0 vs0Var2 = vs0.r;
        j = vs0Var2;
        k = vs0Var2;
        l = vs0Var2;
        m = vs0Var2;
        n = vs0Var2;
        o = vs0Var2;
        vs0 vs0Var3 = vs0.k;
        p = vs0Var3;
        q = vs0Var2;
        r = vs0Var3;
        vs0 vs0Var4 = vs0.s;
        s = vs0Var4;
        t = vs0Var3;
        u = vs0Var3;
        v = vs0Var3;
        w = vs0Var2;
        x = vs0Var;
        y = vs0Var4;
        z = vs0Var;
        A = vs0Var4;
        B = vs0Var4;
        C = vs0Var2;
        D = vs0Var4;
        E = vs0Var4;
        F = vs0Var4;
        G = vs0Var4;
        H = vs0Var4;
        I = vs0.t;
        J = vs0Var4;
        K = vs0Var4;
        L = new mr6((byte) 1);
        M = new lr0((byte) 19);
        N = new nv5("NONE", (byte) 6);
        O = new nv5("PENDING", (byte) 6);
        P = new oz1(0);
    }

    public static final d31 A(z92 z92Var) {
        return new z35(z92Var.R);
    }

    public static void B(ArrayList arrayList) {
        int i2;
        HashMap map = new HashMap(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            mu0 mu0Var = (mu0) it.next();
            i41 i41Var = new i41(mu0Var);
            for (Class cls : mu0Var.a) {
                boolean z2 = mu0Var.c;
                j41 j41Var = new j41(cls, z2);
                if (!map.containsKey(j41Var)) {
                    map.put(j41Var, new HashSet());
                }
                Set set = (Set) map.get(j41Var);
                if (!set.isEmpty() && !z2) {
                    lw.v("Multiple components provide ", cls, ".");
                    return;
                }
                set.add(i41Var);
            }
        }
        Iterator it2 = map.values().iterator();
        while (true) {
            i2 = 0;
            if (!it2.hasNext()) {
                break;
            }
            for (i41 i41Var2 : (Set) it2.next()) {
                for (bd1 bd1Var : i41Var2.a.b) {
                    if (!bd1Var.c) {
                        Set<i41> set2 = (Set) map.get(new j41(bd1Var.a, bd1Var.b == 2));
                        if (set2 != null) {
                            for (i41 i41Var3 : set2) {
                                i41Var2.b.add(i41Var3);
                                i41Var3.c.add(i41Var2);
                            }
                        }
                    }
                }
            }
        }
        HashSet<i41> hashSet = new HashSet();
        Iterator it3 = map.values().iterator();
        while (it3.hasNext()) {
            hashSet.addAll((Set) it3.next());
        }
        HashSet hashSet2 = new HashSet();
        for (i41 i41Var4 : hashSet) {
            if (i41Var4.c.isEmpty()) {
                hashSet2.add(i41Var4);
            }
        }
        while (!hashSet2.isEmpty()) {
            i41 i41Var5 = (i41) hashSet2.iterator().next();
            hashSet2.remove(i41Var5);
            i2++;
            for (i41 i41Var6 : i41Var5.b) {
                i41Var6.c.remove(i41Var5);
                if (i41Var6.c.isEmpty()) {
                    hashSet2.add(i41Var6);
                }
            }
        }
        if (i2 == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (i41 i41Var7 : hashSet) {
            if (!i41Var7.c.isEmpty() && !i41Var7.b.isEmpty()) {
                arrayList2.add(i41Var7.a);
            }
        }
        throw new cd1(arrayList2);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0064  */
    /* JADX WARN: Code duplicated, block: B:28:0x0065  */
    /* JADX WARN: Code duplicated, block: B:31:0x0071 A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x002f, B:25:0x0054, B:29:0x0069, B:31:0x0071, B:20:0x0045, B:24:0x0050), top: B:50:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0088  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0083, code lost:
    
        if (r1.d(r10, r0) == r5) goto L33;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0083 -> B:14:0x0032). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object C(com.aibrowser.runtime.f12 r7, com.aibrowser.runtime.en0 r8, boolean r9, com.aibrowser.runtime.g11 r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof com.aibrowser.runtime.p12
            if (r0 == 0) goto L13
            r0 = r10
            com.aibrowser.runtime.p12 r0 = (com.aibrowser.runtime.p12) r0
            int r1 = r0.p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.p = r1
            goto L18
        L13:
            com.aibrowser.runtime.p12 r0 = new com.aibrowser.runtime.p12
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.o
            int r1 = r0.p
            r2 = 2
            r3 = 1
            r4 = 0
            com.aibrowser.runtime.e31 r5 = com.aibrowser.runtime.e31.k
            if (r1 == 0) goto L49
            if (r1 == r3) goto L3d
            if (r1 != r2) goto L37
            boolean r9 = r0.n
            com.aibrowser.runtime.md0 r7 = r0.m
            com.aibrowser.runtime.en0 r8 = r0.l
            com.aibrowser.runtime.f12 r1 = r0.k
            com.aibrowser.runtime.et2.M(r10)     // Catch: java.lang.Throwable -> L35
        L32:
            r10 = r7
            r7 = r1
            goto L54
        L35:
            r7 = move-exception
            goto L8e
        L37:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r7)
            return r4
        L3d:
            boolean r9 = r0.n
            com.aibrowser.runtime.md0 r7 = r0.m
            com.aibrowser.runtime.en0 r8 = r0.l
            com.aibrowser.runtime.f12 r1 = r0.k
            com.aibrowser.runtime.et2.M(r10)     // Catch: java.lang.Throwable -> L35
            goto L69
        L49:
            com.aibrowser.runtime.et2.M(r10)
            boolean r10 = r7 instanceof com.aibrowser.runtime.kd6
            if (r10 != 0) goto La5
            com.aibrowser.runtime.md0 r10 = r8.iterator()     // Catch: java.lang.Throwable -> L35
        L54:
            r0.k = r7     // Catch: java.lang.Throwable -> L35
            r0.l = r8     // Catch: java.lang.Throwable -> L35
            r0.m = r10     // Catch: java.lang.Throwable -> L35
            r0.n = r9     // Catch: java.lang.Throwable -> L35
            r0.p = r3     // Catch: java.lang.Throwable -> L35
            java.lang.Object r1 = r10.b(r0)     // Catch: java.lang.Throwable -> L35
            if (r1 != r5) goto L65
            goto L85
        L65:
            r6 = r1
            r1 = r7
            r7 = r10
            r10 = r6
        L69:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L35
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L35
            if (r10 == 0) goto L86
            java.lang.Object r10 = r7.c()     // Catch: java.lang.Throwable -> L35
            r0.k = r1     // Catch: java.lang.Throwable -> L35
            r0.l = r8     // Catch: java.lang.Throwable -> L35
            r0.m = r7     // Catch: java.lang.Throwable -> L35
            r0.n = r9     // Catch: java.lang.Throwable -> L35
            r0.p = r2     // Catch: java.lang.Throwable -> L35
            java.lang.Object r10 = r1.d(r10, r0)     // Catch: java.lang.Throwable -> L35
            if (r10 != r5) goto L32
        L85:
            return r5
        L86:
            if (r9 == 0) goto L8b
            r8.a(r4)
        L8b:
            com.aibrowser.runtime.nm6 r7 = com.aibrowser.runtime.nm6.a
            return r7
        L8e:
            throw r7     // Catch: java.lang.Throwable -> L8f
        L8f:
            r10 = move-exception
            if (r9 == 0) goto La4
            boolean r9 = r7 instanceof java.util.concurrent.CancellationException
            if (r9 == 0) goto L99
            r4 = r7
            java.util.concurrent.CancellationException r4 = (java.util.concurrent.CancellationException) r4
        L99:
            if (r4 != 0) goto La1
            java.lang.String r9 = "Channel was consumed, consumer had failed"
            java.util.concurrent.CancellationException r4 = com.aibrowser.runtime.lh8.a(r9, r7)
        La1:
            r8.a(r4)
        La4:
            throw r10
        La5:
            com.aibrowser.runtime.kd6 r7 = (com.aibrowser.runtime.kd6) r7
            java.lang.Throwable r7 = r7.k
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.rl3.C(com.aibrowser.runtime.f12, com.aibrowser.runtime.en0, boolean, com.aibrowser.runtime.g11):java.lang.Object");
    }

    public static final boolean D(nm5 nm5Var) {
        return !nm5Var.k().k.c(rm5.j);
    }

    public static final boolean E(char c2, char c3, boolean z2) {
        if (c2 == c3) {
            return true;
        }
        if (!z2) {
            return false;
        }
        char upperCase = Character.toUpperCase(c2);
        char upperCase2 = Character.toUpperCase(c3);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static long F(int i2, int i3, int i4, int i5) {
        int i6 = 262142;
        int iMin = Math.min(i4, 262142);
        int iMin2 = i5 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i5, 262142);
        int i7 = iMin2 == Integer.MAX_VALUE ? iMin : iMin2;
        if (i7 >= 8191) {
            if (i7 < 32767) {
                i6 = 65534;
            } else if (i7 < 65535) {
                i6 = 32766;
            } else {
                if (i7 >= 262143) {
                    uz0.l(i7);
                    lw.m();
                    return 0L;
                }
                i6 = 8190;
            }
        }
        return uz0.a(Math.min(i6, i2), i3 != Integer.MAX_VALUE ? Math.min(i6, i3) : Integer.MAX_VALUE, iMin, iMin2);
    }

    public static long G(int i2, int i3, int i4, int i5) {
        int i6 = 262142;
        int iMin = Math.min(i2, 262142);
        int iMin2 = i3 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i3, 262142);
        int i7 = iMin2 == Integer.MAX_VALUE ? iMin : iMin2;
        if (i7 >= 8191) {
            if (i7 < 32767) {
                i6 = 65534;
            } else if (i7 < 65535) {
                i6 = 32766;
            } else {
                if (i7 >= 262143) {
                    uz0.l(i7);
                    lw.m();
                    return 0L;
                }
                i6 = 8190;
            }
        }
        return uz0.a(iMin, iMin2, Math.min(i6, i4), i5 != Integer.MAX_VALUE ? Math.min(i6, i5) : Integer.MAX_VALUE);
    }

    public static final lq3 H(lq3 lq3Var, boolean z2, gt3 gt3Var) {
        return lq3Var.y0(z2 ? new z32(gt3Var) : iq3.k);
    }

    public static Set I() {
        try {
            Object objInvoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
            if (objInvoke == null) {
                return Collections.EMPTY_SET;
            }
            Set set = (Set) objInvoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.EMPTY_SET;
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.EMPTY_SET;
        }
    }

    public static final boolean J(nm5 nm5Var) {
        Object objG = nm5Var.d.k.g(rm5.L);
        if (objG == null) {
            objG = null;
        }
        ke6 ke6Var = (ke6) objG;
        du3 du3Var = nm5Var.d.k;
        Object objG2 = du3Var.g(rm5.z);
        if (objG2 == null) {
            objG2 = null;
        }
        l75 l75Var = (l75) objG2;
        boolean z2 = ke6Var != null;
        Object objG3 = du3Var.g(rm5.K);
        if (((Boolean) (objG3 != null ? objG3 : null)) == null || (l75Var != null && l75Var.a == 4)) {
            return z2;
        }
        return true;
    }

    public static final String K(nm5 nm5Var, Resources resources) {
        int iO;
        hm5 hm5Var = nm5Var.d;
        hm5 hm5Var2 = nm5Var.d;
        Object objG = hm5Var.k.g(rm5.b);
        String string = null;
        if (objG == null) {
            objG = null;
        }
        du3 du3Var = hm5Var2.k;
        Object objG2 = du3Var.g(rm5.L);
        if (objG2 == null) {
            objG2 = null;
        }
        ke6 ke6Var = (ke6) objG2;
        Object objG3 = du3Var.g(rm5.z);
        if (objG3 == null) {
            objG3 = null;
        }
        l75 l75Var = (l75) objG3;
        if (ke6Var != null) {
            int iOrdinal = ke6Var.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        lw.q();
                        return null;
                    }
                    if (objG == null) {
                        objG = resources.getString(R.string.indeterminate);
                    }
                } else if (l75Var != null && l75Var.a == 2 && objG == null) {
                    objG = resources.getString(R.string.state_off);
                }
            } else if (l75Var != null && l75Var.a == 2 && objG == null) {
                objG = resources.getString(R.string.state_on);
            }
        }
        Object objG4 = du3Var.g(rm5.K);
        if (objG4 == null) {
            objG4 = null;
        }
        Boolean bool = (Boolean) objG4;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if ((l75Var == null || l75Var.a != 4) && objG == null) {
                objG = zBooleanValue ? resources.getString(R.string.selected) : resources.getString(R.string.not_selected);
            }
        }
        Object objG5 = du3Var.g(rm5.c);
        if (objG5 == null) {
            objG5 = null;
        }
        ju4 ju4Var = (ju4) objG5;
        if (ju4Var != null) {
            if (ju4Var != ju4.c) {
                if (objG == null) {
                    float f2 = ju4Var.b.a;
                    float f3 = f2 - 0.0f == 0.0f ? 0.0f : (ju4Var.a - 0.0f) / (f2 - 0.0f);
                    if (f3 < 0.0f) {
                        f3 = 0.0f;
                    }
                    if (f3 > 1.0f) {
                        f3 = 1.0f;
                    }
                    if (f3 == 0.0f) {
                        iO = 0;
                    } else {
                        iO = f3 == 1.0f ? 100 : et2.o(Math.round(f3 * 100.0f), 1, 99);
                    }
                    objG = resources.getString(R.string.template_percent, Integer.valueOf(iO));
                }
            } else if (objG == null) {
                objG = resources.getString(R.string.in_progress);
            }
        }
        tm5 tm5Var = rm5.G;
        if (du3Var.c(tm5Var)) {
            du3 du3Var2 = new nm5(nm5Var.a, true, nm5Var.c, hm5Var2).k().k;
            Object objG6 = du3Var2.g(rm5.a);
            if (objG6 == null) {
                objG6 = null;
            }
            Collection collection = (Collection) objG6;
            if (collection == null || collection.isEmpty()) {
                Object objG7 = du3Var2.g(rm5.C);
                if (objG7 == null) {
                    objG7 = null;
                }
                Collection collection2 = (Collection) objG7;
                if (collection2 == null || collection2.isEmpty()) {
                    Object objG8 = du3Var2.g(tm5Var);
                    if (objG8 == null) {
                        objG8 = null;
                    }
                    CharSequence charSequence = (CharSequence) objG8;
                    if (charSequence == null || charSequence.length() == 0) {
                        string = resources.getString(R.string.state_empty);
                    }
                }
            }
            objG = string;
        }
        return (String) objG;
    }

    public static final an L(nm5 nm5Var) {
        Object objG = nm5Var.d.k.g(rm5.G);
        if (objG == null) {
            objG = null;
        }
        an anVar = (an) objG;
        Object objG2 = nm5Var.d.k.g(rm5.C);
        if (objG2 == null) {
            objG2 = null;
        }
        List list = (List) objG2;
        return anVar == null ? list != null ? (an) is0.F0(list) : null : anVar;
    }

    public static Object M(String str, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 34) {
            return ue0.b(str, bundle);
        }
        Parcelable parcelable = bundle.getParcelable(str);
        if (x4.class.isInstance(parcelable)) {
            return parcelable;
        }
        return null;
    }

    public static final boolean N(nm5 nm5Var, Resources resources) {
        if (b91.F(nm5Var)) {
            return false;
        }
        hm5 hm5Var = nm5Var.d;
        if (hm5Var.m) {
            return true;
        }
        Object objG = hm5Var.k.g(rm5.a);
        if (objG == null) {
            objG = null;
        }
        List list = (List) objG;
        return !((list != null ? (String) is0.F0(list) : null) == null && L(nm5Var) == null && K(nm5Var, resources) == null && !J(nm5Var)) && O(nm5Var);
    }

    public static final boolean O(nm5 nm5Var) {
        if (!nm5Var.n()) {
            List listI = nm5Var.i((4 & 1) != 0 ? !nm5Var.b : false, (4 & 2) == 0);
            int size = listI.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (fo2.x((nm5) listI.get(i2))) {
                }
            }
            i63 i63VarU = nm5Var.c.u();
            while (true) {
                if (i63VarU == null) {
                    i63VarU = null;
                    break;
                }
                hm5 hm5VarW = i63VarU.w();
                if (hm5VarW != null && hm5VarW.m) {
                    break;
                }
                i63VarU = i63VarU.u();
            }
            return !(i63VarU != null);
        }
        return false;
    }

    public static boolean P(char c2) {
        return Character.isWhitespace(c2) || Character.isSpaceChar(c2);
    }

    public static final long Q(float f2, long j2, long j3) {
        t34 t34Var = at0.x;
        long jA = ps0.a(j2, t34Var);
        long jA2 = ps0.a(j3, t34Var);
        float fC = ps0.c(jA);
        float fG = ps0.g(jA);
        float f3 = ps0.f(jA);
        float fD = ps0.d(jA);
        float fC2 = ps0.c(jA2);
        float fG2 = ps0.g(jA2);
        float f4 = ps0.f(jA2);
        float fD2 = ps0.d(jA2);
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        return ps0.a(o(qu2.x(fG, fG2, f2), qu2.x(f3, f4, f2), qu2.x(fD, fD2, f2), qu2.x(fC, fC2, f2), t34Var), ps0.e(j3));
    }

    public static final Object R(Object obj) {
        return obj instanceof ku0 ? et2.r(((ku0) obj).a) : obj;
    }

    public static final void S(jl0 jl0Var, g11 g11Var, boolean z2) {
        Object objS = jl0Var.s();
        Throwable thD = jl0Var.d(objS);
        Object a65Var = thD != null ? new a65(thD) : jl0Var.e(objS);
        if (!z2) {
            g11Var.resumeWith(a65Var);
            return;
        }
        g11Var.getClass();
        oi1 oi1Var = (oi1) g11Var;
        h11 h11Var = oi1Var.o;
        Object obj = oi1Var.q;
        u21 context = h11Var.getContext();
        Object objQ = y75.Q(context, obj);
        hm6 hm6VarU = objQ != y75.P ? b91.U(h11Var, context, objQ) : null;
        try {
            h11Var.resumeWith(a65Var);
        } finally {
            if (hm6VarU == null || hm6VarU.n0()) {
                y75.K(context, objQ);
            }
        }
    }

    public static int T(double d2) {
        if (Double.isNaN(d2)) {
            lw.n("Cannot round NaN value.");
            return 0;
        }
        if (d2 > 2.147483647E9d) {
            return Integer.MAX_VALUE;
        }
        if (d2 < -2.147483648E9d) {
            return Integer.MIN_VALUE;
        }
        return (int) Math.round(d2);
    }

    public static int U(float f2) {
        if (!Float.isNaN(f2)) {
            return Math.round(f2);
        }
        lw.n("Cannot round NaN value.");
        return 0;
    }

    public static long V(double d2) {
        if (!Double.isNaN(d2)) {
            return Math.round(d2);
        }
        lw.n("Cannot round NaN value.");
        return 0L;
    }

    public static final lq3 W(lq3 lq3Var, ve6 ve6Var, k82 k82Var, r96 r96Var, k82 k82Var2) {
        return lq3Var.y0(new b76(ve6Var, k82Var, r96Var, k82Var2));
    }

    public static final int X(long j2) {
        float[] fArr = at0.a;
        return (int) (ps0.a(j2, at0.e) >>> 32);
    }

    public static final Object[] Y(Collection collection) {
        collection.getClass();
        int size = collection.size();
        Object[] objArr = a;
        if (size == 0) {
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            return objArr;
        }
        Object[] objArrCopyOf = new Object[size];
        int i2 = 0;
        while (true) {
            int i3 = i2 + 1;
            objArrCopyOf[i2] = it.next();
            if (i3 >= objArrCopyOf.length) {
                if (!it.hasNext()) {
                    return objArrCopyOf;
                }
                int i4 = ((i3 * 3) + 1) >>> 1;
                if (i4 <= i3) {
                    i4 = 2147483645;
                    if (i3 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i4);
            } else if (!it.hasNext()) {
                return Arrays.copyOf(objArrCopyOf, i3);
            }
            i2 = i3;
        }
    }

    public static final Object[] Z(Collection collection, Object[] objArr) {
        Object[] objArrCopyOf;
        collection.getClass();
        objArr.getClass();
        int size = collection.size();
        int i2 = 0;
        if (size != 0) {
            Iterator it = collection.iterator();
            if (it.hasNext()) {
                if (size <= objArr.length) {
                    objArrCopyOf = objArr;
                } else {
                    Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), size);
                    objNewInstance.getClass();
                    objArrCopyOf = (Object[]) objNewInstance;
                }
                while (true) {
                    int i3 = i2 + 1;
                    objArrCopyOf[i2] = it.next();
                    if (i3 >= objArrCopyOf.length) {
                        if (!it.hasNext()) {
                            return objArrCopyOf;
                        }
                        int i4 = ((i3 * 3) + 1) >>> 1;
                        if (i4 <= i3) {
                            i4 = 2147483645;
                            if (i3 >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                        }
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, i4);
                    } else if (!it.hasNext()) {
                        if (objArrCopyOf != objArr) {
                            return Arrays.copyOf(objArrCopyOf, i3);
                        }
                        objArr[i3] = null;
                        return objArr;
                    }
                    i2 = i3;
                }
            } else if (objArr.length > 0) {
                objArr[0] = null;
            }
        } else if (objArr.length > 0) {
            objArr[0] = null;
            return objArr;
        }
        return objArr;
    }

    public static final void a(lq3 lq3Var, String str, z72 z72Var, xk4 xk4Var, z92 z92Var, int i2) {
        lq3 lq3Var2;
        xk4 xk4Var2;
        int i3;
        xk4 xk4Var3;
        lq3 lq3Var3;
        lw3 lw3Var;
        z92Var.X(854398754);
        int i4 = i2 | 6 | (z92Var.f(str) ? 32 : 16) | (z92Var.h(z72Var) ? 256 : 128) | 1024;
        if (z92Var.N(i4 & 1, (i4 & 1171) != 1170)) {
            z92Var.S();
            if ((i2 & 1) == 0 || z92Var.x()) {
                ns6 ns6VarA = oh3.a(z92Var);
                if (ns6VarA == null) {
                    lw.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    i3 = i4 & (-7169);
                    xk4Var3 = (xk4) vp2.B(f35.a.b(xk4.class), ns6VarA, ds3.f0(hq2.z(ns6VarA), z92Var), hq2.y(ns6VarA), z92Var);
                    lq3Var3 = iq3.k;
                }
            } else {
                z92Var.Q();
                i3 = i4 & (-7169);
                lq3Var3 = lq3Var;
                xk4Var3 = xk4Var;
            }
            z92Var.q();
            Object obj = (Context) z92Var.j(ie.b);
            Object[] objArrCopyOf = Arrays.copyOf(new px3[0], 0);
            gm2 gm2Var = new gm2(new tv0((byte) 26), new b6(obj, (byte) 17));
            boolean zH = z92Var.h(obj);
            Object objK = z92Var.K();
            Object obj2 = dx0.a;
            if (zH || objK == obj2) {
                objK = new ai(obj, (byte) 18);
                z92Var.g0(objK);
            }
            lw3 lw3Var2 = (lw3) ip2.D(objArrCopyOf, gm2Var, (z72) objK, z92Var, 0);
            boolean zH2 = z92Var.h(lw3Var2) | z92Var.h(xk4Var3);
            Object objK2 = z92Var.K();
            if (zH2 || objK2 == obj2) {
                objK2 = new h6(lw3Var2, xk4Var3, (byte) 0);
                z92Var.g0(objK2);
            }
            Object obj3 = (k82) objK2;
            boolean zH3 = ((i3 & 112) == 32) | z92Var.h(lw3Var2) | ((i3 & 896) == 256);
            Object objK3 = z92Var.K();
            if (zH3 || objK3 == obj2) {
                lw3Var = lw3Var2;
                Object q6Var = new q6(str, lw3Var, z72Var, null, (byte) 0);
                z92Var.g0(q6Var);
                objK3 = q6Var;
            } else {
                lw3Var = lw3Var2;
            }
            i((o82) objK3, z92Var, str);
            if2 if2Var = if2.INSTANCE;
            lq3 lq3VarC = su7.c(lq3Var3);
            Object objK4 = z92Var.K();
            if (objK4 == obj2) {
                objK4 = new w1((byte) 3);
                z92Var.g0(objK4);
            }
            k82 k82Var = (k82) objK4;
            Object objK5 = z92Var.K();
            if (objK5 == obj2) {
                objK5 = new w1((byte) 5);
                z92Var.g0(objK5);
            }
            k82 k82Var2 = (k82) objK5;
            Object objK6 = z92Var.K();
            if (objK6 == obj2) {
                objK6 = new w1((byte) 6);
                z92Var.g0(objK6);
            }
            k82 k82Var3 = (k82) objK6;
            Object objK7 = z92Var.K();
            if (objK7 == obj2) {
                objK7 = new w1((byte) 7);
                z92Var.g0(objK7);
            }
            k82 k82Var4 = (k82) objK7;
            boolean zH4 = z92Var.h(lw3Var) | z92Var.h(xk4Var3) | z92Var.f(obj3);
            Object objK8 = z92Var.K();
            if (zH4 || objK8 == obj2) {
                objK8 = new p6(lw3Var, xk4Var3, obj3, (byte) 0);
                z92Var.g0(objK8);
            }
            ip2.b(lw3Var, if2Var, lq3VarC, null, null, k82Var, k82Var2, k82Var3, k82Var4, null, null, (k82) objK8, z92Var, 920125488);
            lq3Var2 = lq3Var3;
            xk4Var2 = xk4Var3;
        } else {
            z92Var.Q();
            lq3Var2 = lq3Var;
            xk4Var2 = xk4Var;
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new rk1(lq3Var2, str, z72Var, xk4Var2, i2, (byte) 1);
        }
    }

    public static final c15 a0(c15 c15Var, o53 o53Var, o53 o53Var2) {
        if (!o53Var.s() || !o53Var2.s()) {
            return c15.e;
        }
        return fo2.c(o53Var2.P(fo2.n(o53Var).D(c15Var.f())), c15Var.e());
    }

    /* JADX WARN: Code duplicated, block: B:102:0x014f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0156  */
    /* JADX WARN: Code duplicated, block: B:109:0x0163 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x0165  */
    /* JADX WARN: Code duplicated, block: B:112:0x016a  */
    /* JADX WARN: Code duplicated, block: B:114:0x016e  */
    /* JADX WARN: Code duplicated, block: B:115:0x0172 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x0174 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x0176  */
    /* JADX WARN: Code duplicated, block: B:119:0x017f  */
    /* JADX WARN: Code duplicated, block: B:121:0x0184  */
    /* JADX WARN: Code duplicated, block: B:122:0x0186  */
    /* JADX WARN: Code duplicated, block: B:124:0x018c  */
    /* JADX WARN: Code duplicated, block: B:126:0x0195  */
    /* JADX WARN: Code duplicated, block: B:131:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:135:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:79:0x0102 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x0104  */
    /* JADX WARN: Code duplicated, block: B:81:0x0107  */
    /* JADX WARN: Code duplicated, block: B:83:0x010a  */
    /* JADX WARN: Code duplicated, block: B:85:0x010e  */
    /* JADX WARN: Code duplicated, block: B:86:0x0112 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x0114 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x0116  */
    /* JADX WARN: Code duplicated, block: B:90:0x011f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0125  */
    /* JADX WARN: Code duplicated, block: B:93:0x0128  */
    /* JADX WARN: Code duplicated, block: B:95:0x012e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0138  */
    public static final long b(float f2, float f3, float f4, float f5, xs0 xs0Var) {
        int i2;
        int i3;
        int i4;
        float fB;
        float fA;
        int iFloatToRawIntBits;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        float fB2;
        float fA2;
        int iFloatToRawIntBits2;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        float f6;
        if (xs0Var.c()) {
            float f7 = f5 < 0.0f ? 0.0f : f5;
            if (f7 > 1.0f) {
                f7 = 1.0f;
            }
            int i21 = ((int) ((f7 * 255.0f) + 0.5f)) << 24;
            float f8 = f2 < 0.0f ? 0.0f : f2;
            if (f8 > 1.0f) {
                f8 = 1.0f;
            }
            int i22 = i21 | (((int) ((f8 * 255.0f) + 0.5f)) << 16);
            float f9 = f3 < 0.0f ? 0.0f : f3;
            if (f9 > 1.0f) {
                f9 = 1.0f;
            }
            int i23 = i22 | (((int) ((f9 * 255.0f) + 0.5f)) << 8);
            f6 = f4 >= 0.0f ? f4 : 0.0f;
            long j2 = ((long) (i23 | ((int) (((f6 <= 1.0f ? f6 : 1.0f) * 255.0f) + 0.5f)))) << 32;
            int i24 = ps0.h;
            return j2;
        }
        int i25 = xs0Var.c;
        if (i25 == -1) {
            ql2.a("Unknown color space, please use a color space in ColorSpaces");
        }
        int i26 = 0;
        float fB3 = xs0Var.b(0);
        float fA3 = xs0Var.a(0);
        if (f2 >= fB3) {
            fB3 = f2;
        }
        if (fB3 <= fA3) {
            fA3 = fB3;
        }
        int iFloatToRawIntBits3 = Float.floatToRawIntBits(fA3);
        int i27 = iFloatToRawIntBits3 >>> 31;
        int i28 = (iFloatToRawIntBits3 >>> 23) & 255;
        int i29 = iFloatToRawIntBits3 & 8388607;
        if (i28 == 255) {
            i3 = i29 != 0 ? 512 : 0;
            i2 = 31;
        } else {
            i2 = i28 - 112;
            if (i2 >= 31) {
                i3 = 0;
                i2 = 49;
            } else {
                if (i2 > 0) {
                    int i30 = i29 >> 13;
                    if ((iFloatToRawIntBits3 & 4096) != 0) {
                        i4 = (((i2 << 10) | i30) + 1) | (i27 << 15);
                    } else {
                        i3 = i30;
                    }
                    short s2 = (short) i4;
                    fB = xs0Var.b(1);
                    fA = xs0Var.a(1);
                    if (f3 >= fB) {
                        fB = f3;
                    }
                    if (fB <= fA) {
                        fA = fB;
                    }
                    iFloatToRawIntBits = Float.floatToRawIntBits(fA);
                    i5 = iFloatToRawIntBits >>> 31;
                    i6 = (iFloatToRawIntBits >>> 23) & 255;
                    i7 = iFloatToRawIntBits & 8388607;
                    if (i6 == 255) {
                        if (i7 != 0) {
                            i10 = 512;
                        } else {
                            i10 = 0;
                        }
                        i8 = 31;
                    } else {
                        i8 = i6 - 112;
                        if (i8 >= 31) {
                            i10 = 0;
                            i8 = 49;
                        } else {
                            if (i8 <= 0) {
                                i9 = i7 >> 13;
                                if ((iFloatToRawIntBits & 4096) != 0) {
                                    i11 = (((i8 << 10) | i9) + 1) | (i5 << 15);
                                } else {
                                    i10 = i9;
                                }
                                short s3 = (short) i11;
                                fB2 = xs0Var.b(2);
                                fA2 = xs0Var.a(2);
                                if (f4 >= fB2) {
                                    fB2 = f4;
                                }
                                if (fB2 <= fA2) {
                                    fA2 = fB2;
                                }
                                iFloatToRawIntBits2 = Float.floatToRawIntBits(fA2);
                                i13 = iFloatToRawIntBits2 >>> 31;
                                i14 = (iFloatToRawIntBits2 >>> 23) & 255;
                                i15 = 8388607 & iFloatToRawIntBits2;
                                if (i14 == 255) {
                                    i18 = i15 != 0 ? 512 : 0;
                                    i26 = 31;
                                } else {
                                    i16 = i14 - 112;
                                    if (i16 >= 31) {
                                        i18 = 0;
                                        i26 = 49;
                                    } else {
                                        if (i16 <= 0) {
                                            i17 = i15 >> 13;
                                            if ((iFloatToRawIntBits2 & 4096) != 0) {
                                                i19 = (((i16 << 10) | i17) + 1) | (i13 << 15);
                                            } else {
                                                i18 = i17;
                                                i26 = i16;
                                            }
                                            short s4 = (short) i19;
                                            f6 = f5 >= 0.0f ? f5 : 0.0f;
                                            long j3 = (((long) i25) & 63) | ((((long) s2) & 65535) << 48) | ((((long) s3) & 65535) << 32) | ((65535 & ((long) s4)) << 16) | ((((long) ((int) (((f6 <= 1.0f ? f6 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
                                            int i31 = ps0.h;
                                            return j3;
                                        }
                                        if (i16 >= -10) {
                                            i20 = (i15 | 8388608) >> (1 - i16);
                                            if ((i20 & 4096) != 0) {
                                                i20 += 8192;
                                            }
                                            i18 = i20 >> 13;
                                        } else {
                                            i18 = 0;
                                        }
                                    }
                                }
                                i19 = i18 | (i13 << 15) | (i26 << 10);
                                short s5 = (short) i19;
                                if (f5 >= 0.0f) {
                                }
                                long j4 = (((long) i25) & 63) | ((((long) s2) & 65535) << 48) | ((((long) s3) & 65535) << 32) | ((65535 & ((long) s5)) << 16) | ((((long) ((int) (((f6 <= 1.0f ? f6 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
                                int i32 = ps0.h;
                                return j4;
                            }
                            if (i8 >= -10) {
                                i12 = (i7 | 8388608) >> (1 - i8);
                                if ((i12 & 4096) != 0) {
                                    i12 += 8192;
                                }
                                i10 = i12 >> 13;
                                i8 = 0;
                            } else {
                                i10 = 0;
                                i8 = 0;
                            }
                        }
                    }
                    i11 = i10 | (i5 << 15) | (i8 << 10);
                    short s6 = (short) i11;
                    fB2 = xs0Var.b(2);
                    fA2 = xs0Var.a(2);
                    if (f4 >= fB2) {
                        fB2 = f4;
                    }
                    if (fB2 <= fA2) {
                        fA2 = fB2;
                    }
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(fA2);
                    i13 = iFloatToRawIntBits2 >>> 31;
                    i14 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i15 = 8388607 & iFloatToRawIntBits2;
                    if (i14 == 255) {
                        i18 = i15 != 0 ? 512 : 0;
                        i26 = 31;
                    } else {
                        i16 = i14 - 112;
                        if (i16 >= 31) {
                            i18 = 0;
                            i26 = 49;
                        } else {
                            if (i16 <= 0) {
                                i17 = i15 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i19 = (((i16 << 10) | i17) + 1) | (i13 << 15);
                                } else {
                                    i18 = i17;
                                    i26 = i16;
                                }
                                short s7 = (short) i19;
                                if (f5 >= 0.0f) {
                                }
                                long j5 = (((long) i25) & 63) | ((((long) s2) & 65535) << 48) | ((((long) s6) & 65535) << 32) | ((65535 & ((long) s7)) << 16) | ((((long) ((int) (((f6 <= 1.0f ? f6 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
                                int i33 = ps0.h;
                                return j5;
                            }
                            if (i16 >= -10) {
                                i20 = (i15 | 8388608) >> (1 - i16);
                                if ((i20 & 4096) != 0) {
                                    i20 += 8192;
                                }
                                i18 = i20 >> 13;
                            } else {
                                i18 = 0;
                            }
                        }
                    }
                    i19 = i18 | (i13 << 15) | (i26 << 10);
                    short s8 = (short) i19;
                    if (f5 >= 0.0f) {
                    }
                    long j6 = (((long) i25) & 63) | ((((long) s2) & 65535) << 48) | ((((long) s6) & 65535) << 32) | ((65535 & ((long) s8)) << 16) | ((((long) ((int) (((f6 <= 1.0f ? f6 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
                    int i34 = ps0.h;
                    return j6;
                }
                if (i2 >= -10) {
                    int i35 = (i29 | 8388608) >> (1 - i2);
                    if ((i35 & 4096) != 0) {
                        i35 += 8192;
                    }
                    i3 = i35 >> 13;
                    i2 = 0;
                } else {
                    i3 = 0;
                    i2 = 0;
                }
            }
        }
        i4 = i3 | (i27 << 15) | (i2 << 10);
        short s9 = (short) i4;
        fB = xs0Var.b(1);
        fA = xs0Var.a(1);
        if (f3 >= fB) {
            fB = f3;
        }
        if (fB <= fA) {
            fA = fB;
        }
        iFloatToRawIntBits = Float.floatToRawIntBits(fA);
        i5 = iFloatToRawIntBits >>> 31;
        i6 = (iFloatToRawIntBits >>> 23) & 255;
        i7 = iFloatToRawIntBits & 8388607;
        if (i6 == 255) {
            if (i7 != 0) {
                i10 = 512;
            } else {
                i10 = 0;
            }
            i8 = 31;
        } else {
            i8 = i6 - 112;
            if (i8 >= 31) {
                i10 = 0;
                i8 = 49;
            } else {
                if (i8 <= 0) {
                    i9 = i7 >> 13;
                    if ((iFloatToRawIntBits & 4096) != 0) {
                        i11 = (((i8 << 10) | i9) + 1) | (i5 << 15);
                    } else {
                        i10 = i9;
                    }
                    short s10 = (short) i11;
                    fB2 = xs0Var.b(2);
                    fA2 = xs0Var.a(2);
                    if (f4 >= fB2) {
                        fB2 = f4;
                    }
                    if (fB2 <= fA2) {
                        fA2 = fB2;
                    }
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(fA2);
                    i13 = iFloatToRawIntBits2 >>> 31;
                    i14 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i15 = 8388607 & iFloatToRawIntBits2;
                    if (i14 == 255) {
                        i18 = i15 != 0 ? 512 : 0;
                        i26 = 31;
                    } else {
                        i16 = i14 - 112;
                        if (i16 >= 31) {
                            i18 = 0;
                            i26 = 49;
                        } else {
                            if (i16 <= 0) {
                                i17 = i15 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i19 = (((i16 << 10) | i17) + 1) | (i13 << 15);
                                } else {
                                    i18 = i17;
                                    i26 = i16;
                                }
                                short s11 = (short) i19;
                                if (f5 >= 0.0f) {
                                }
                                long j7 = (((long) i25) & 63) | ((((long) s9) & 65535) << 48) | ((((long) s10) & 65535) << 32) | ((65535 & ((long) s11)) << 16) | ((((long) ((int) (((f6 <= 1.0f ? f6 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
                                int i36 = ps0.h;
                                return j7;
                            }
                            if (i16 >= -10) {
                                i20 = (i15 | 8388608) >> (1 - i16);
                                if ((i20 & 4096) != 0) {
                                    i20 += 8192;
                                }
                                i18 = i20 >> 13;
                            } else {
                                i18 = 0;
                            }
                        }
                    }
                    i19 = i18 | (i13 << 15) | (i26 << 10);
                    short s12 = (short) i19;
                    if (f5 >= 0.0f) {
                    }
                    long j8 = (((long) i25) & 63) | ((((long) s9) & 65535) << 48) | ((((long) s10) & 65535) << 32) | ((65535 & ((long) s12)) << 16) | ((((long) ((int) (((f6 <= 1.0f ? f6 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
                    int i37 = ps0.h;
                    return j8;
                }
                if (i8 >= -10) {
                    i12 = (i7 | 8388608) >> (1 - i8);
                    if ((i12 & 4096) != 0) {
                        i12 += 8192;
                    }
                    i10 = i12 >> 13;
                    i8 = 0;
                } else {
                    i10 = 0;
                    i8 = 0;
                }
            }
        }
        i11 = i10 | (i5 << 15) | (i8 << 10);
        short s13 = (short) i11;
        fB2 = xs0Var.b(2);
        fA2 = xs0Var.a(2);
        if (f4 >= fB2) {
            fB2 = f4;
        }
        if (fB2 <= fA2) {
            fA2 = fB2;
        }
        iFloatToRawIntBits2 = Float.floatToRawIntBits(fA2);
        i13 = iFloatToRawIntBits2 >>> 31;
        i14 = (iFloatToRawIntBits2 >>> 23) & 255;
        i15 = 8388607 & iFloatToRawIntBits2;
        if (i14 == 255) {
            i18 = i15 != 0 ? 512 : 0;
            i26 = 31;
        } else {
            i16 = i14 - 112;
            if (i16 >= 31) {
                i18 = 0;
                i26 = 49;
            } else {
                if (i16 <= 0) {
                    i17 = i15 >> 13;
                    if ((iFloatToRawIntBits2 & 4096) != 0) {
                        i19 = (((i16 << 10) | i17) + 1) | (i13 << 15);
                    } else {
                        i18 = i17;
                        i26 = i16;
                    }
                    short s14 = (short) i19;
                    if (f5 >= 0.0f) {
                    }
                    long j9 = (((long) i25) & 63) | ((((long) s9) & 65535) << 48) | ((((long) s13) & 65535) << 32) | ((65535 & ((long) s14)) << 16) | ((((long) ((int) (((f6 <= 1.0f ? f6 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
                    int i38 = ps0.h;
                    return j9;
                }
                if (i16 >= -10) {
                    i20 = (i15 | 8388608) >> (1 - i16);
                    if ((i20 & 4096) != 0) {
                        i20 += 8192;
                    }
                    i18 = i20 >> 13;
                } else {
                    i18 = 0;
                }
            }
        }
        i19 = i18 | (i13 << 15) | (i26 << 10);
        short s15 = (short) i19;
        if (f5 >= 0.0f) {
        }
        long j10 = (((long) i25) & 63) | ((((long) s9) & 65535) << 48) | ((((long) s13) & 65535) << 32) | ((65535 & ((long) s15)) << 16) | ((((long) ((int) (((f6 <= 1.0f ? f6 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
        int i39 = ps0.h;
        return j10;
    }

    public static final void b0(int i2, int i3) {
        if (!(i2 > 0 && i3 > 0)) {
            ul2.a("both minLines " + i2 + " and maxLines " + i3 + " must be greater than zero");
        }
        if (i2 <= i3) {
            return;
        }
        ul2.a("minLines " + i2 + " must be less than or equal to maxLines " + i3);
    }

    public static final long c(int i2) {
        long j2 = ((long) i2) << 32;
        int i3 = ps0.h;
        return j2;
    }

    public static final int c0(float f2, float[] fArr, int i2) {
        float f3 = f2 >= 0.0f ? f2 : 0.0f;
        if (f3 > 1.0f) {
            f3 = 1.0f;
        }
        if (Math.abs(f3 - f2) > 1.05E-6f) {
            f3 = Float.NaN;
        }
        fArr[i2] = f3;
        return !Float.isNaN(f3) ? 1 : 0;
    }

    public static final long d(long j2) {
        long j3 = j2 << 32;
        int i2 = ps0.h;
        return j3;
    }

    public static long e(int i2, int i3, int i4) {
        return c(((i2 & 255) << 16) | (-16777216) | ((i3 & 255) << 8) | (i4 & 255));
    }

    public static final void f(Object obj, k82 k82Var, z92 z92Var) {
        boolean zF = z92Var.f(obj);
        Object objK = z92Var.K();
        if (zF || objK == dx0.a) {
            objK = new cj1(k82Var);
            z92Var.g0(objK);
        }
    }

    public static final void g(Object obj, Object obj2, k82 k82Var, z92 z92Var) {
        boolean zF = z92Var.f(obj) | z92Var.f(obj2);
        Object objK = z92Var.K();
        if (zF || objK == dx0.a) {
            objK = new cj1(k82Var);
            z92Var.g0(objK);
        }
    }

    public static final void h(Object[] objArr, k82 k82Var, z92 z92Var) {
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        boolean zD = z92Var.d(objArrCopyOf.length);
        for (Object obj : objArrCopyOf) {
            zD |= z92Var.f(obj);
        }
        Object objK = z92Var.K();
        if (zD || objK == dx0.a) {
            z92Var.g0(new cj1(k82Var));
        }
    }

    public static final void i(o82 o82Var, z92 z92Var, Object obj) {
        u21 u21Var = z92Var.R;
        boolean zF = z92Var.f(obj);
        Object objK = z92Var.K();
        if (zF || objK == dx0.a) {
            objK = new j53(u21Var, o82Var);
            z92Var.g0(objK);
        }
    }

    public static final void j(Object obj, Object obj2, o82 o82Var, z92 z92Var) {
        u21 u21Var = z92Var.R;
        boolean zF = z92Var.f(obj) | z92Var.f(obj2);
        Object objK = z92Var.K();
        if (zF || objK == dx0.a) {
            objK = new j53(u21Var, o82Var);
            z92Var.g0(objK);
        }
    }

    public static final void k(Object obj, Object obj2, Object obj3, o82 o82Var, z92 z92Var) {
        u21 u21Var = z92Var.R;
        boolean zF = z92Var.f(obj) | z92Var.f(obj2) | z92Var.f(obj3);
        Object objK = z92Var.K();
        if (zF || objK == dx0.a) {
            objK = new j53(u21Var, o82Var);
            z92Var.g0(objK);
        }
    }

    public static final void l(Object[] objArr, o82 o82Var, z92 z92Var) {
        u21 u21Var = z92Var.R;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        boolean zD = z92Var.d(objArrCopyOf.length);
        for (Object obj : objArrCopyOf) {
            zD |= z92Var.f(obj);
        }
        Object objK = z92Var.K();
        if (zD || objK == dx0.a) {
            z92Var.g0(new j53(u21Var, o82Var));
        }
    }

    public static final xy5 m(Object obj) {
        if (obj == null) {
            obj = b91.e;
        }
        return new xy5(obj);
    }

    public static final void n(z72 z72Var, z92 z92Var) {
        n64 n64Var = z92Var.M.b.s;
        n64Var.V(d64.c);
        hq2.J(n64Var, 0, z72Var);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0095  */
    /* JADX WARN: Code duplicated, block: B:32:0x0097  */
    /* JADX WARN: Code duplicated, block: B:34:0x009a  */
    /* JADX WARN: Code duplicated, block: B:36:0x009e  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:65:0x0100  */
    /* JADX WARN: Code duplicated, block: B:66:0x0102  */
    /* JADX WARN: Code duplicated, block: B:68:0x0108  */
    /* JADX WARN: Code duplicated, block: B:70:0x0112  */
    public static final long o(float f2, float f3, float f4, float f5, xs0 xs0Var) {
        int i2;
        int i3;
        int i4;
        int iFloatToRawIntBits;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int iFloatToRawIntBits2;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        if (xs0Var.c()) {
            long j2 = ((long) ((((((int) ((f5 * 255.0f) + 0.5f)) << 24) | (((int) ((f2 * 255.0f) + 0.5f)) << 16)) | (((int) ((f3 * 255.0f) + 0.5f)) << 8)) | ((int) ((255.0f * f4) + 0.5f)))) << 32;
            int i19 = ps0.h;
            return j2;
        }
        int iFloatToRawIntBits3 = Float.floatToRawIntBits(f2);
        int i20 = iFloatToRawIntBits3 >>> 31;
        int i21 = (iFloatToRawIntBits3 >>> 23) & 255;
        int i22 = iFloatToRawIntBits3 & 8388607;
        int i23 = 49;
        int i24 = 0;
        if (i21 == 255) {
            i3 = i22 != 0 ? 512 : 0;
            i2 = 31;
        } else {
            i2 = i21 - 112;
            if (i2 >= 31) {
                i2 = 49;
                i3 = 0;
            } else {
                if (i2 > 0) {
                    int i25 = i22 >> 13;
                    if ((iFloatToRawIntBits3 & 4096) != 0) {
                        i4 = (((i2 << 10) | i25) + 1) | (i20 << 15);
                    } else {
                        i3 = i25;
                    }
                    short s2 = (short) i4;
                    iFloatToRawIntBits = Float.floatToRawIntBits(f3);
                    i5 = iFloatToRawIntBits >>> 31;
                    i6 = (iFloatToRawIntBits >>> 23) & 255;
                    i7 = iFloatToRawIntBits & 8388607;
                    if (i6 == 255) {
                        if (i7 != 0) {
                            i10 = 512;
                        } else {
                            i10 = 0;
                        }
                        i8 = 31;
                    } else {
                        i8 = i6 - 112;
                        if (i8 >= 31) {
                            i8 = 49;
                            i10 = 0;
                        } else {
                            if (i8 <= 0) {
                                i9 = i7 >> 13;
                                if ((iFloatToRawIntBits & 4096) != 0) {
                                    i11 = (((i8 << 10) | i9) + 1) | (i5 << 15);
                                } else {
                                    i10 = i9;
                                }
                                short s3 = (short) i11;
                                iFloatToRawIntBits2 = Float.floatToRawIntBits(f4);
                                i13 = iFloatToRawIntBits2 >>> 31;
                                i14 = (iFloatToRawIntBits2 >>> 23) & 255;
                                i15 = 8388607 & iFloatToRawIntBits2;
                                if (i14 == 255) {
                                    i16 = i14 - 112;
                                    if (i16 < 31) {
                                        if (i16 <= 0) {
                                            i24 = i15 >> 13;
                                            if ((iFloatToRawIntBits2 & 4096) != 0) {
                                                i17 = (((i16 << 10) | i24) + 1) | (i13 << 15);
                                            } else {
                                                i23 = i16;
                                            }
                                        } else if (i16 >= -10) {
                                            i18 = (i15 | 8388608) >> (1 - i16);
                                            if ((i18 & 4096) != 0) {
                                                i18 += 8192;
                                            }
                                            i23 = 0;
                                            i24 = i18 >> 13;
                                        } else {
                                            i23 = 0;
                                        }
                                    }
                                    long jMax = ((((long) ((short) i17)) & 65535) << 16) | ((((long) s2) & 65535) << 48) | ((((long) s3) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) xs0Var.c) & 63);
                                    int i26 = ps0.h;
                                    return jMax;
                                }
                                i24 = i15 == 0 ? 0 : 512;
                                i23 = 31;
                                i17 = (i13 << 15) | (i23 << 10) | i24;
                                long jMax2 = ((((long) ((short) i17)) & 65535) << 16) | ((((long) s2) & 65535) << 48) | ((((long) s3) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) xs0Var.c) & 63);
                                int i27 = ps0.h;
                                return jMax2;
                            }
                            if (i8 >= -10) {
                                i12 = (i7 | 8388608) >> (1 - i8);
                                if ((i12 & 4096) != 0) {
                                    i12 += 8192;
                                }
                                i10 = i12 >> 13;
                                i8 = 0;
                            } else {
                                i10 = 0;
                                i8 = 0;
                            }
                        }
                    }
                    i11 = i10 | (i5 << 15) | (i8 << 10);
                    short s4 = (short) i11;
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(f4);
                    i13 = iFloatToRawIntBits2 >>> 31;
                    i14 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i15 = 8388607 & iFloatToRawIntBits2;
                    if (i14 == 255) {
                        i16 = i14 - 112;
                        if (i16 < 31) {
                            if (i16 <= 0) {
                                i24 = i15 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i17 = (((i16 << 10) | i24) + 1) | (i13 << 15);
                                } else {
                                    i23 = i16;
                                }
                            } else if (i16 >= -10) {
                                i18 = (i15 | 8388608) >> (1 - i16);
                                if ((i18 & 4096) != 0) {
                                    i18 += 8192;
                                }
                                i23 = 0;
                                i24 = i18 >> 13;
                            } else {
                                i23 = 0;
                            }
                        }
                        long jMax3 = ((((long) ((short) i17)) & 65535) << 16) | ((((long) s2) & 65535) << 48) | ((((long) s4) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) xs0Var.c) & 63);
                        int i28 = ps0.h;
                        return jMax3;
                    }
                    i24 = i15 == 0 ? 0 : 512;
                    i23 = 31;
                    i17 = (i13 << 15) | (i23 << 10) | i24;
                    long jMax4 = ((((long) ((short) i17)) & 65535) << 16) | ((((long) s2) & 65535) << 48) | ((((long) s4) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) xs0Var.c) & 63);
                    int i29 = ps0.h;
                    return jMax4;
                }
                if (i2 >= -10) {
                    int i30 = (i22 | 8388608) >> (1 - i2);
                    if ((i30 & 4096) != 0) {
                        i30 += 8192;
                    }
                    i3 = i30 >> 13;
                    i2 = 0;
                } else {
                    i3 = 0;
                    i2 = 0;
                }
            }
        }
        i4 = i3 | (i20 << 15) | (i2 << 10);
        short s5 = (short) i4;
        iFloatToRawIntBits = Float.floatToRawIntBits(f3);
        i5 = iFloatToRawIntBits >>> 31;
        i6 = (iFloatToRawIntBits >>> 23) & 255;
        i7 = iFloatToRawIntBits & 8388607;
        if (i6 == 255) {
            if (i7 != 0) {
                i10 = 512;
            } else {
                i10 = 0;
            }
            i8 = 31;
        } else {
            i8 = i6 - 112;
            if (i8 >= 31) {
                i8 = 49;
                i10 = 0;
            } else {
                if (i8 <= 0) {
                    i9 = i7 >> 13;
                    if ((iFloatToRawIntBits & 4096) != 0) {
                        i11 = (((i8 << 10) | i9) + 1) | (i5 << 15);
                    } else {
                        i10 = i9;
                    }
                    short s6 = (short) i11;
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(f4);
                    i13 = iFloatToRawIntBits2 >>> 31;
                    i14 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i15 = 8388607 & iFloatToRawIntBits2;
                    if (i14 == 255) {
                        i16 = i14 - 112;
                        if (i16 < 31) {
                            if (i16 <= 0) {
                                i24 = i15 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i17 = (((i16 << 10) | i24) + 1) | (i13 << 15);
                                } else {
                                    i23 = i16;
                                }
                            } else if (i16 >= -10) {
                                i18 = (i15 | 8388608) >> (1 - i16);
                                if ((i18 & 4096) != 0) {
                                    i18 += 8192;
                                }
                                i23 = 0;
                                i24 = i18 >> 13;
                            } else {
                                i23 = 0;
                            }
                        }
                        long jMax5 = ((((long) ((short) i17)) & 65535) << 16) | ((((long) s5) & 65535) << 48) | ((((long) s6) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) xs0Var.c) & 63);
                        int i210 = ps0.h;
                        return jMax5;
                    }
                    i24 = i15 == 0 ? 0 : 512;
                    i23 = 31;
                    i17 = (i13 << 15) | (i23 << 10) | i24;
                    long jMax6 = ((((long) ((short) i17)) & 65535) << 16) | ((((long) s5) & 65535) << 48) | ((((long) s6) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) xs0Var.c) & 63);
                    int i211 = ps0.h;
                    return jMax6;
                }
                if (i8 >= -10) {
                    i12 = (i7 | 8388608) >> (1 - i8);
                    if ((i12 & 4096) != 0) {
                        i12 += 8192;
                    }
                    i10 = i12 >> 13;
                    i8 = 0;
                } else {
                    i10 = 0;
                    i8 = 0;
                }
            }
        }
        i11 = i10 | (i5 << 15) | (i8 << 10);
        short s7 = (short) i11;
        iFloatToRawIntBits2 = Float.floatToRawIntBits(f4);
        i13 = iFloatToRawIntBits2 >>> 31;
        i14 = (iFloatToRawIntBits2 >>> 23) & 255;
        i15 = 8388607 & iFloatToRawIntBits2;
        if (i14 == 255) {
            i16 = i14 - 112;
            if (i16 < 31) {
                if (i16 <= 0) {
                    i24 = i15 >> 13;
                    if ((iFloatToRawIntBits2 & 4096) != 0) {
                        i17 = (((i16 << 10) | i24) + 1) | (i13 << 15);
                    } else {
                        i23 = i16;
                    }
                } else if (i16 >= -10) {
                    i18 = (i15 | 8388608) >> (1 - i16);
                    if ((i18 & 4096) != 0) {
                        i18 += 8192;
                    }
                    i23 = 0;
                    i24 = i18 >> 13;
                } else {
                    i23 = 0;
                }
            }
            long jMax7 = ((((long) ((short) i17)) & 65535) << 16) | ((((long) s5) & 65535) << 48) | ((((long) s7) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) xs0Var.c) & 63);
            int i212 = ps0.h;
            return jMax7;
        }
        i24 = i15 == 0 ? 0 : 512;
        i23 = 31;
        i17 = (i13 << 15) | (i23 << 10) | i24;
        long jMax8 = ((((long) ((short) i17)) & 65535) << 16) | ((((long) s5) & 65535) << 48) | ((((long) s7) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) xs0Var.c) & 63);
        int i213 = ps0.h;
        return jMax8;
    }

    public static lq3 p(lq3 lq3Var) {
        Map map = rt6.a;
        return he.p(lq3Var).y0(new lt5(b91.R(0.0f, 400.0f, new eo2(4294967297L), 1)));
    }

    public static final el2 q(gl2 gl2Var, float f2, float f3, final dl2 dl2Var, z92 z92Var) {
        final Float fValueOf = Float.valueOf(f2);
        final Float fValueOf2 = Float.valueOf(f3);
        Object objK = z92Var.K();
        wz7 wz7Var = dx0.a;
        if (objK == wz7Var) {
            objK = new el2(gl2Var, fValueOf, fValueOf2, dl2Var);
            z92Var.g0(objK);
        }
        final el2 el2Var = (el2) objK;
        boolean zH = z92Var.h(dl2Var);
        Object objK2 = z92Var.K();
        if (zH || objK2 == wz7Var) {
            objK2 = new z72() { // from class: com.aibrowser.runtime.hl2
                @Override // com.aibrowser.runtime.z72
                public final Object a() {
                    el2 el2Var2 = el2Var;
                    Float f4 = el2Var2.k;
                    Float f5 = fValueOf;
                    boolean zEquals = f5.equals(f4);
                    Float f6 = fValueOf2;
                    if (!zEquals || !f6.equals(el2Var2.l)) {
                        el2Var2.k = f5;
                        el2Var2.l = f6;
                        el2Var2.n = new h56(dl2Var, t60.M, f5, f6, null);
                        el2Var2.r.b.setValue(Boolean.TRUE);
                        el2Var2.o = false;
                        el2Var2.p = true;
                    }
                    return nm6.a;
                }
            };
            z92Var.g0(objK2);
        }
        n((z72) objK2, z92Var);
        boolean zH2 = z92Var.h(gl2Var);
        Object objK3 = z92Var.K();
        if (zH2 || objK3 == wz7Var) {
            objK3 = new i50(gl2Var, el2Var, (byte) 4);
            z92Var.g0(objK3);
        }
        f(el2Var, (k82) objK3, z92Var);
        return el2Var;
    }

    public static final int r(int i2, int i3, int[] iArr) {
        iArr.getClass();
        int i4 = i2 - 1;
        int i5 = 0;
        while (i5 <= i4) {
            int i6 = (i5 + i4) >>> 1;
            int i7 = iArr[i6];
            if (i7 < i3) {
                i5 = i6 + 1;
            } else {
                if (i7 <= i3) {
                    return i6;
                }
                i4 = i6 - 1;
            }
        }
        return ~i5;
    }

    public static final int s(long[] jArr, int i2, long j2) {
        jArr.getClass();
        int i3 = i2 - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            long j3 = jArr[i5];
            if (j3 < j2) {
                i4 = i5 + 1;
            } else {
                if (j3 <= j2) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return ~i4;
    }

    public static final w80 t(lw3 lw3Var, xk4 xk4Var) {
        return new w80(new n6(lw3Var, (byte) 1), new n6(lw3Var, (byte) 6), new n6(lw3Var, (byte) 7), new n6(lw3Var, (byte) 8), new n6(lw3Var, (byte) 9), new n6(lw3Var, (byte) 10), new n6(lw3Var, (byte) 11), new n6(lw3Var, (byte) 12), new m6(lw3Var, (byte) 2), new n6(lw3Var, (byte) 13), new n6(lw3Var, (byte) 2), new n6(lw3Var, (byte) 3), new n6(lw3Var, (byte) 4), new n6(lw3Var, (byte) 5), new h6(lw3Var, xk4Var, (byte) 1));
    }

    public static void u(int i2) {
        if (2 > i2 || i2 >= 37) {
            StringBuilder sbP = ps4.p("radix ", i2, " was not in valid range ");
            sbP.append(new yn2(2, 36, 1));
            throw new IllegalArgumentException(sbP.toString());
        }
    }

    public static final ba1 v(e12 e12Var, e12 e12Var2, e12 e12Var3, r92 r92Var, e12 e12Var4, s82 s82Var) {
        return new ba1(new e12[]{e12Var, e12Var2, e12Var3, r92Var, e12Var4}, s82Var, (byte) 17);
    }

    public static final long w(long j2, long j3) {
        float f2;
        float f3;
        long jA = ps0.a(j2, ps0.e(j3));
        float fC = ps0.c(j3);
        float fC2 = ps0.c(jA);
        float f4 = 1.0f - fC2;
        float f5 = (fC * f4) + fC2;
        float fG = ps0.g(jA);
        float fG2 = ps0.g(j3);
        float f6 = 0.0f;
        if (f5 == 0.0f) {
            f2 = 0.0f;
        } else {
            f2 = (((fG2 * fC) * f4) + (fG * fC2)) / f5;
        }
        float f7 = ps0.f(jA);
        float f8 = ps0.f(j3);
        if (f5 == 0.0f) {
            f3 = 0.0f;
        } else {
            f3 = (((f8 * fC) * f4) + (f7 * fC2)) / f5;
        }
        float fD = ps0.d(jA);
        float fD2 = ps0.d(j3);
        if (f5 != 0.0f) {
            f6 = (((fD2 * fC) * f4) + (fD * fC2)) / f5;
        }
        return o(f2, f3, f6, f5, ps0.e(j3));
    }

    public static final int x(float f2, float f3, float f4, int i2, int i3) {
        if (i2 == i3) {
            return -1;
        }
        int i4 = i2 - 2;
        if (i4 < 0) {
            i4 = 0;
        }
        int i5 = i2 - 1;
        return U((f4 * (i5 <= 1 ? i5 : 1)) + (f3 * i4) + f2);
    }

    public static final fn0 y(rd0 rd0Var) {
        return new fn0(rd0Var, true);
    }

    public static final tm z(tm tmVar) {
        tm tmVarC = tmVar.c();
        int iB = tmVarC.b();
        for (int i2 = 0; i2 < iB; i2++) {
            tmVarC.e(i2, tmVar.a(i2));
        }
        return tmVarC;
    }
}
