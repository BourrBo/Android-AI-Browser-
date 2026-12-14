package com.aibrowser.runtime;

import android.content.Context;
import android.database.SQLException;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.view.View;
import android.view.autofill.AutofillManager;
import android.view.inputmethod.InputMethodManager;
import java.io.IOException;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.time.Clock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class gm2 implements rp1, e12, h16, kl0, nc5 {
    public Object k;
    public Object l;

    public gm2(byte b) {
        switch (b) {
            case lo8.c /* 12 */:
                this.k = new du3();
                this.l = new du3();
                break;
            case 13:
                this.k = new nu3(0, new i63[16]);
                break;
            case 17:
                this.k = new LinkedHashMap();
                this.l = new LinkedHashMap();
                break;
            case 22:
                this.k = new lr0((byte) 21);
                this.l = new rj3(16);
                break;
            case 24:
                this.k = new nu3(0, new Reference[16]);
                this.l = new ReferenceQueue();
                break;
            default:
                ji6 ji6Var = t60.M;
                Float fValueOf = Float.valueOf(0.0f);
                this.l = new om(ji6Var, fValueOf, (tm) ji6Var.a.A(fValueOf), Long.MIN_VALUE, Long.MIN_VALUE, false);
                break;
        }
    }

    public static void g(SQLException sQLException) {
        String message = sQLException.getMessage();
        if (message == null) {
            throw sQLException;
        }
        if (!j06.f0(message, "unique", true) && !j06.f0(message, "2067", false) && !j06.f0(message, "1555", false)) {
            throw sQLException;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v5 */
    public static void l(i63 i63Var) {
        if (i63Var.Z > 0) {
            if (i63Var.Q.d == e63.o && !i63Var.p() && !i63Var.q() && !i63Var.a0 && i63Var.J()) {
                kq3 kq3Var = i63Var.P.f;
                if ((kq3Var.n & 256) != 0) {
                    while (kq3Var != null) {
                        if ((kq3Var.m & 256) != 0) {
                            ?? M = kq3Var;
                            ?? nu3Var = 0;
                            while (M != 0) {
                                if (M instanceof ib2) {
                                    ib2 ib2Var = (ib2) M;
                                    ib2Var.d(t60.O(ib2Var, 256));
                                } else if ((M.m & 256) != 0 && (M instanceof ic1)) {
                                    kq3 kq3Var2 = ((ic1) M).z;
                                    int i = 0;
                                    M = M;
                                    nu3Var = nu3Var;
                                    while (kq3Var2 != null) {
                                        if ((kq3Var2.m & 256) != 0) {
                                            i++;
                                            if (i == 1) {
                                                nu3Var = nu3Var;
                                                M = kq3Var2;
                                            } else {
                                                if (nu3Var == 0) {
                                                    nu3Var = new nu3(0, new kq3[16]);
                                                }
                                                if (M != 0) {
                                                    nu3Var.b(M);
                                                    M = 0;
                                                }
                                                nu3Var.b(kq3Var2);
                                            }
                                        }
                                        kq3Var2 = kq3Var2.p;
                                        M = M;
                                        nu3Var = nu3Var;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                M = t60.M(nu3Var);
                            }
                        }
                        if ((kq3Var.n & 256) == 0) {
                            break;
                        } else {
                            kq3Var = kq3Var.p;
                        }
                    }
                }
            }
            i63Var.Y = false;
            nu3 nu3VarA = i63Var.A();
            Object[] objArr = nu3VarA.k;
            int i2 = nu3VarA.m;
            for (int i3 = 0; i3 < i2; i3++) {
                l((i63) objArr[i3]);
            }
        }
    }

    public InputMethodManager A() {
        return (InputMethodManager) ((b73) this.l).getValue();
    }

    public am3 C() {
        return (am3) ((hi4) this.l).getValue();
    }

    public AutofillManager D() {
        AutofillManager autofillManager = (AutofillManager) this.l;
        if (autofillManager != null) {
            return autofillManager;
        }
        AutofillManager autofillManager2 = (AutofillManager) ((Context) this.k).getSystemService(AutofillManager.class);
        if (autofillManager2 != null) {
            this.l = autofillManager2;
            return autofillManager2;
        }
        lw.r("Could not locate AutofillManager from context");
        return null;
    }

    public hc5 E(String str) {
        hc5 hc5Var;
        ic5 ic5Var = (ic5) this.k;
        synchronized (ic5Var.c) {
            hc5Var = (hc5) ic5Var.d.g(str);
        }
        return hc5Var;
    }

    public void F(View view, int i, boolean z) {
        D().notifyViewVisibilityChanged(view, i, z);
    }

    public void G(Bundle bundle) {
        ic5 ic5Var = (ic5) this.k;
        jc5 jc5Var = ic5Var.a;
        if (!ic5Var.e) {
            ic5Var.a();
        }
        if (jc5Var.m().i.compareTo(cd3.n) >= 0) {
            zu3.g("performRestore cannot be called when owner is ", jc5Var.m().i);
            return;
        }
        if (ic5Var.g) {
            lw.r("SavedStateRegistry was already restored.");
            return;
        }
        Bundle bundle2 = null;
        if (bundle != null && bundle.containsKey("androidx.lifecycle.BundlableSavedStateRegistry.key")) {
            Bundle bundle3 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
            if (bundle3 == null) {
                gs7.c("androidx.lifecycle.BundlableSavedStateRegistry.key");
                throw null;
            }
            bundle2 = bundle3;
        }
        ic5Var.f = bundle2;
        ic5Var.g = true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0073 A[LOOP:0: B:10:0x002b->B:23:0x0073, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x0076 A[EDGE_INSN: B:34:0x0076->B:24:0x0076 BREAK  A[LOOP:0: B:10:0x002b->B:23:0x0073], SYNTHETIC] */
    public void H(Bundle bundle) {
        ic5 ic5Var = (ic5) this.k;
        Bundle bundleB = ds3.B((gh4[]) Arrays.copyOf(new gh4[0], 0));
        Bundle bundle2 = ic5Var.f;
        if (bundle2 != null) {
            bundleB.putAll(bundle2);
        }
        synchronized (ic5Var.c) {
            du3 du3Var = ic5Var.d;
            Object[] objArr = du3Var.b;
            Object[] objArr2 = du3Var.c;
            long[] jArr = du3Var.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i != length) {
                            break;
                            break;
                        }
                        i++;
                    } else {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                int i4 = (i << 3) + i3;
                                String str = (String) objArr[i4];
                                Bundle bundleA = ((hc5) objArr2[i4]).a();
                                str.getClass();
                                bundleA.getClass();
                                bundleB.putBundle(str, bundleA);
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        } else if (i != length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
        }
        if (bundleB.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundleB);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    public Object J(String str, h11 h11Var) {
        c95 c95Var;
        String strJ0;
        wg5 wg5Var = (wg5) this.k;
        x75 x75Var = wg5Var.a;
        if (h11Var instanceof c95) {
            c95Var = (c95) h11Var;
            int i = c95Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                c95Var.n = i - Integer.MIN_VALUE;
            } else {
                c95Var = new c95(this, h11Var);
            }
        } else {
            c95Var = new c95(this, h11Var);
        }
        Object objB = c95Var.l;
        int i2 = c95Var.n;
        nm6 nm6Var = nm6.a;
        e31 e31Var = e31.k;
        if (i2 == 0) {
            et2.M(objB);
            strJ0 = j06.J0(500, j06.K0(str).toString());
            if (!j06.o0(strJ0)) {
                c95Var.k = strJ0;
                c95Var.n = 1;
                objB = ke8.b(c95Var, new h30(strJ0, (byte) 15), x75Var, true, false);
                if (objB != e31Var) {
                }
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                et2.M(objB);
                return nm6Var;
            }
            lw.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        strJ0 = c95Var.k;
        et2.M(objB);
        xg5 xg5Var = (xg5) objB;
        xg5 xg5Var2 = new xg5(xg5Var != null ? xg5Var.a() : 0L, ((Clock) this.l).millis(), strJ0);
        c95Var.k = null;
        c95Var.n = 2;
        Object objB2 = ke8.b(c95Var, new gl1(wg5Var, xg5Var2, (byte) 28), x75Var, false, true);
        if (objB2 != e31Var) {
            objB2 = nm6Var;
        }
        return objB2 == e31Var ? e31Var : nm6Var;
    }

    public void K(String str, hc5 hc5Var) {
        ic5 ic5Var = (ic5) this.k;
        synchronized (ic5Var.c) {
            if (ic5Var.d.b(str)) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            ic5Var.d.n(str, hc5Var);
        }
    }

    public void L() {
        if (!((ic5) this.k).h) {
            lw.r("Can not perform this action after onSaveInstanceState");
            return;
        }
        yo yoVar = (yo) this.l;
        if (yoVar == null) {
            yoVar = new yo(this);
        }
        this.l = yoVar;
        try {
            rc3.class.getDeclaredConstructor(null);
            yo yoVar2 = (yo) this.l;
            if (yoVar2 != null) {
                yoVar2.b(rc3.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + rc3.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    public void M() {
        vx5 vx5Var = (vx5) this.k;
        if (vx5Var != null) {
            vx5Var.a(null);
        }
        this.l = new om(t60.M, Float.valueOf(0.0f), null, 60);
    }

    public void N() {
        ((xu0) this.k).e((String) this.l);
    }

    public void O(float f, wc1 wc1Var, d31 d31Var) {
        if (f <= wc1Var.m0(1.0f)) {
            return;
        }
        jv5 jv5VarS = qu2.s();
        k82 k82VarE = jv5VarS != null ? jv5VarS.e() : null;
        jv5 jv5VarZ = qu2.z(jv5VarS);
        try {
            float fFloatValue = ((Number) ((om) this.l).l.getValue()).floatValue();
            vx5 vx5Var = (vx5) this.k;
            if (vx5Var != null) {
                vx5Var.a(null);
            }
            om omVar = (om) this.l;
            if (omVar.p) {
                this.l = qp2.D(omVar, fFloatValue - f);
            } else {
                this.l = new om(t60.M, Float.valueOf(-f), null, 60);
            }
            this.k = qp2.U(d31Var, null, null, new sc((byte) 8, null, this), 3);
        } finally {
            qu2.G(jv5VarS, jv5VarZ, k82VarE);
        }
    }

    public void P(va5 va5Var, Object obj) {
        va5Var.getClass();
        try {
            ((y75) this.k).H(va5Var, obj);
        } catch (SQLException e) {
            g(e);
            ((ds3) this.l).Q(va5Var, obj);
        }
    }

    public void Q(va5 va5Var, ArrayList arrayList) {
        for (Object obj : arrayList) {
            try {
                ((y75) this.k).H(va5Var, obj);
            } catch (SQLException e) {
                g(e);
                ((ds3) this.l).Q(va5Var, obj);
            }
        }
    }

    @Override // com.aibrowser.runtime.rp1
    public boolean a(CharSequence charSequence, int i, int i2, rk6 rk6Var) {
        if ((rk6Var.c & 4) > 0) {
            return true;
        }
        if (((ym6) this.k) == null) {
            this.k = new ym6(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((wz7) this.l).getClass();
        ((ym6) this.k).setSpan(new sk6(rk6Var), i, i2, 33);
        return true;
    }

    @Override // com.aibrowser.runtime.nc5
    public Object b(Object obj) {
        return ((k82) this.l).A(obj);
    }

    @Override // com.aibrowser.runtime.rp1
    public Object c() {
        return (ym6) this.k;
    }

    @Override // com.aibrowser.runtime.kl0
    public void cancel() {
        if (((ky) this.l).compareAndSet(1, 1)) {
            return;
        }
        ((q00) this.k).a();
    }

    @Override // com.aibrowser.runtime.nc5
    public Object d(qb5 qb5Var, Object obj) {
        return ((o82) this.k).invoke(qb5Var, obj);
    }

    public bb6 f(List list) throws IOException {
        vo1 vo1Var = null;
        try {
            int size = list.size();
            int i = 0;
            vo1 vo1Var2 = null;
            while (i < size) {
                try {
                    vo1 vo1Var3 = (vo1) list.get(i);
                    try {
                        vo1Var3.a((wo1) this.l);
                        i++;
                        vo1Var2 = vo1Var3;
                    } catch (Exception e) {
                        e = e;
                        vo1Var = vo1Var3;
                        StringBuilder sb = new StringBuilder();
                        int iA = ((wo1) this.l).a.a();
                        zb6 zb6VarC = ((wo1) this.l).c();
                        wo1 wo1Var = (wo1) this.l;
                        sb.append("Error while applying EditCommand batch to buffer (length=" + iA + ", composition=" + zb6VarC + ", selection=" + zb6.i(fo2.d(wo1Var.b, wo1Var.c)) + "):");
                        sb.append('\n');
                        is0.K0(list, sb, "\n", null, null, new rm1(vo1Var, this, (byte) 1), 60);
                        throw new RuntimeException(sb.toString(), e);
                    }
                } catch (Exception e2) {
                    e = e2;
                    vo1Var = vo1Var2;
                }
            }
            wo1 wo1Var2 = (wo1) this.l;
            wo1Var2.getClass();
            an anVar = new an(wo1Var2.a.toString());
            wo1 wo1Var3 = (wo1) this.l;
            long jD = fo2.d(wo1Var3.b, wo1Var3.c);
            zb6 zb6Var = zb6.h(((bb6) this.k).b) ? null : new zb6(jD);
            bb6 bb6Var = new bb6(anVar, zb6Var != null ? zb6Var.a : fo2.d(zb6.f(jD), zb6.g(jD)), ((wo1) this.l).c());
            this.k = bb6Var;
            return bb6Var;
        } catch (Exception e3) {
            e = e3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.aibrowser.runtime.e12
    public Object f0(f12 f12Var, g11 g11Var) {
        zr1 zr1Var;
        if (g11Var instanceof zr1) {
            zr1Var = (zr1) g11Var;
            int i = zr1Var.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                zr1Var.l = i - Integer.MIN_VALUE;
            } else {
                zr1Var = new zr1(this, g11Var);
            }
        } else {
            zr1Var = new zr1(this, g11Var);
        }
        Object obj = zr1Var.k;
        int i2 = zr1Var.l;
        if (i2 == 0) {
            et2.M(obj);
            e12 e12Var = (e12) this.k;
            bs1 bs1Var = new bs1(f12Var, (hs1) this.l, (byte) 0);
            zr1Var.l = 1;
            Object objF0 = e12Var.f0(bs1Var, zr1Var);
            e31 e31Var = e31.k;
            if (objF0 == e31Var) {
                return e31Var;
            }
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            et2.M(obj);
        }
        return nm6.a;
    }

    @Override // com.aibrowser.runtime.h16
    public void h(g16 g16Var) {
        pt3 pt3Var = (pt3) this.l;
        pt3Var.a();
        ut3 ut3Var = g16Var.k;
        Object[] objArr = ut3Var.b;
        long[] jArr = ut3Var.c;
        int i = ut3Var.e;
        while (i != Integer.MAX_VALUE) {
            int i2 = (int) ((jArr[i] >> 31) & 2147483647L);
            Object obj = objArr[i];
            Object objB = ((x93) this.k).b(obj);
            int iD = pt3Var.d(objB);
            int i3 = iD >= 0 ? pt3Var.c[iD] : 0;
            if (i3 == 7) {
                g16Var.remove(obj);
            } else {
                pt3Var.g(i3 + 1, objB);
            }
            i = i2;
        }
    }

    @Override // com.aibrowser.runtime.h16
    public boolean i(Object obj, Object obj2) {
        x93 x93Var = (x93) this.k;
        return qp2.o(x93Var.b(obj), x93Var.b(obj2));
    }

    public Bundle j(String str) {
        Bundle bundle;
        ic5 ic5Var = (ic5) this.k;
        if (!ic5Var.g) {
            lw.r("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
            return null;
        }
        Bundle bundle2 = ic5Var.f;
        if (bundle2 == null) {
            return null;
        }
        if (bundle2.containsKey(str)) {
            bundle = bundle2.getBundle(str);
            if (bundle == null) {
                gs7.c(str);
                throw null;
            }
        } else {
            bundle = null;
        }
        bundle2.remove(str);
        if (bundle2.isEmpty()) {
            ic5Var.f = null;
        }
        return bundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void k() {
        Object[] objArr;
        nu3 nu3Var = (nu3) this.k;
        Arrays.sort(nu3Var.k, 0, nu3Var.m, s44.b);
        int i = nu3Var.m;
        i63[] i63VarArr = (i63[]) this.l;
        if (i63VarArr == null || i63VarArr.length < i) {
            objArr = i63VarArr;
            objArr = new i63[Math.max(16, i)];
        }
        objArr = i63VarArr;
        this.l = null;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = nu3Var.k[i2];
        }
        nu3Var.g();
        while (true) {
            i--;
            if (-1 >= i) {
                this.l = objArr;
                return;
            }
            i63 i63Var = objArr[i];
            i63Var.getClass();
            if (i63Var.Y) {
                l(i63Var);
            }
            objArr[i] = 0;
        }
    }

    public void m(l62 l62Var, boolean z) {
        l62 l62Var2 = ((a72) this.k).y;
        if (l62Var2 != null) {
            l62Var2.r().o.m(l62Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.l).iterator();
        it.getClass();
        if (it.hasNext()) {
            ps4.w(it.next());
            if (!z) {
                throw null;
            }
            throw null;
        }
    }

    public void n(l62 l62Var, boolean z) {
        a72 a72Var = (a72) this.k;
        Context context = a72Var.w.Z;
        l62 l62Var2 = a72Var.y;
        if (l62Var2 != null) {
            l62Var2.r().o.n(l62Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.l).iterator();
        it.getClass();
        if (it.hasNext()) {
            ps4.w(it.next());
            if (!z) {
                throw null;
            }
            throw null;
        }
    }

    public void o(l62 l62Var, boolean z) {
        l62 l62Var2 = ((a72) this.k).y;
        if (l62Var2 != null) {
            l62Var2.r().o.o(l62Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.l).iterator();
        it.getClass();
        if (it.hasNext()) {
            ps4.w(it.next());
            if (!z) {
                throw null;
            }
            throw null;
        }
    }

    public void p(l62 l62Var, boolean z) {
        l62 l62Var2 = ((a72) this.k).y;
        if (l62Var2 != null) {
            l62Var2.r().o.p(l62Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.l).iterator();
        it.getClass();
        if (it.hasNext()) {
            ps4.w(it.next());
            if (!z) {
                throw null;
            }
            throw null;
        }
    }

    public void q(l62 l62Var, boolean z) {
        l62 l62Var2 = ((a72) this.k).y;
        if (l62Var2 != null) {
            l62Var2.r().o.q(l62Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.l).iterator();
        it.getClass();
        if (it.hasNext()) {
            ps4.w(it.next());
            if (!z) {
                throw null;
            }
            throw null;
        }
    }

    public void r(l62 l62Var, boolean z) {
        l62 l62Var2 = ((a72) this.k).y;
        if (l62Var2 != null) {
            l62Var2.r().o.r(l62Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.l).iterator();
        it.getClass();
        if (it.hasNext()) {
            ps4.w(it.next());
            if (!z) {
                throw null;
            }
            throw null;
        }
    }

    public void s(l62 l62Var, boolean z) {
        a72 a72Var = (a72) this.k;
        Context context = a72Var.w.Z;
        l62 l62Var2 = a72Var.y;
        if (l62Var2 != null) {
            l62Var2.r().o.s(l62Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.l).iterator();
        it.getClass();
        if (it.hasNext()) {
            ps4.w(it.next());
            if (!z) {
                throw null;
            }
            throw null;
        }
    }

    public void t(l62 l62Var, boolean z) {
        l62 l62Var2 = ((a72) this.k).y;
        if (l62Var2 != null) {
            l62Var2.r().o.t(l62Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.l).iterator();
        it.getClass();
        if (it.hasNext()) {
            ps4.w(it.next());
            if (!z) {
                throw null;
            }
            throw null;
        }
    }

    public void u(l62 l62Var, boolean z) {
        l62 l62Var2 = ((a72) this.k).y;
        if (l62Var2 != null) {
            l62Var2.r().o.u(l62Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.l).iterator();
        it.getClass();
        if (it.hasNext()) {
            ps4.w(it.next());
            if (!z) {
                throw null;
            }
            throw null;
        }
    }

    public void v(l62 l62Var, Bundle bundle, boolean z) {
        l62 l62Var2 = ((a72) this.k).y;
        if (l62Var2 != null) {
            l62Var2.r().o.v(l62Var, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.l).iterator();
        it.getClass();
        if (it.hasNext()) {
            ps4.w(it.next());
            if (!z) {
                throw null;
            }
            throw null;
        }
    }

    public void w(l62 l62Var, boolean z) {
        l62 l62Var2 = ((a72) this.k).y;
        if (l62Var2 != null) {
            l62Var2.r().o.w(l62Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.l).iterator();
        it.getClass();
        if (it.hasNext()) {
            ps4.w(it.next());
            if (!z) {
                throw null;
            }
            throw null;
        }
    }

    public void y(l62 l62Var, boolean z) {
        l62 l62Var2 = ((a72) this.k).y;
        if (l62Var2 != null) {
            l62Var2.r().o.y(l62Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.l).iterator();
        it.getClass();
        if (it.hasNext()) {
            ps4.w(it.next());
            if (!z) {
                throw null;
            }
            throw null;
        }
    }

    public void z(l62 l62Var, boolean z) {
        l62 l62Var2 = ((a72) this.k).y;
        if (l62Var2 != null) {
            l62Var2.r().o.z(l62Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.l).iterator();
        it.getClass();
        if (it.hasNext()) {
            ps4.w(it.next());
            if (!z) {
                throw null;
            }
            throw null;
        }
    }

    public /* synthetic */ gm2(Object obj, Object obj2) {
        this.k = obj;
        this.l = obj2;
    }

    public gm2(ic5 ic5Var) {
        this.k = ic5Var;
        this.l = new gm2((Object) ic5Var);
    }

    public /* synthetic */ gm2(Object obj) {
        this.k = obj;
    }

    public gm2(View view) {
        this.k = view;
        this.l = hw2.t(fc3.l, new s6(this, (byte) 27));
    }
}
