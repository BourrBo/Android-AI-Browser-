package com.aibrowser.runtime;

import android.content.Context;
import android.hardware.biometrics.BiometricManager;
import android.hardware.biometrics.BiometricPrompt;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.Trace;
import android.text.Editable;
import android.text.Selection;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import com.google.ai.edge.litertlm.R;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class kr implements e12, tb5, dw {
    public static volatile kr o;
    public static final Object p = new Object();
    public final /* synthetic */ byte k;
    public Object l;
    public Object m;
    public Object n;

    public kr(byte b) {
        this.k = b;
        switch (b) {
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                this.l = new d45((byte) 15);
                this.m = new d45((byte) 15);
                this.n = new d45((byte) 15);
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                this.l = new du3();
                break;
            case 14:
                long[] jArr = gd5.a;
                this.l = new du3();
                break;
            case 16:
                this.l = new AtomicReference(b91.j);
                this.m = new Object();
                break;
            case 17:
                this.l = new WeakHashMap();
                this.m = new WeakHashMap();
                this.n = new WeakHashMap();
                break;
            default:
                this.n = new lr0((byte) 21);
                break;
        }
    }

    public static boolean A(np1 np1Var, Editable editable, int i, int i2, boolean z) {
        int iMax;
        int iMin;
        if (editable != null && i >= 0 && i2 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd) {
                if (z) {
                    iMax = xg8.a(editable, selectionStart, Math.max(i, 0));
                    iMin = xg8.b(editable, selectionEnd, Math.max(i2, 0));
                    if (iMax != -1 && iMin != -1) {
                    }
                } else {
                    iMax = Math.max(selectionStart - i, 0);
                    iMin = Math.min(selectionEnd + i2, editable.length());
                }
                sk6[] sk6VarArr = (sk6[]) editable.getSpans(iMax, iMin, sk6.class);
                if (sk6VarArr != null && sk6VarArr.length > 0) {
                    for (sk6 sk6Var : sk6VarArr) {
                        int spanStart = editable.getSpanStart(sk6Var);
                        int spanEnd = editable.getSpanEnd(sk6Var);
                        iMax = Math.min(spanStart, iMax);
                        iMin = Math.max(spanEnd, iMin);
                    }
                    int iMax2 = Math.max(iMax, 0);
                    int iMin2 = Math.min(iMin, editable.length());
                    np1Var.beginBatchEdit();
                    editable.delete(iMax2, iMin2);
                    np1Var.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean h(Editable editable, KeyEvent keyEvent, boolean z) {
        sk6[] sk6VarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (sk6VarArr = (sk6[]) editable.getSpans(selectionStart, selectionEnd, sk6.class)) != null && sk6VarArr.length > 0) {
                for (sk6 sk6Var : sk6VarArr) {
                    int spanStart = editable.getSpanStart(sk6Var);
                    int spanEnd = editable.getSpanEnd(sk6Var);
                    if ((z && spanStart == selectionStart) || ((!z && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                        editable.delete(spanStart, spanEnd);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static kr y(Context context) {
        if (o == null) {
            synchronized (p) {
                try {
                    if (o == null) {
                        o = new kr(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return o;
    }

    public boolean C(CharSequence charSequence, int i, int i2, rk6 rk6Var) {
        if ((rk6Var.c & 3) == 0) {
            na1 na1Var = (na1) this.n;
            ro3 ro3VarB = rk6Var.b();
            int iA = ro3VarB.a(8);
            if (iA != 0) {
                ((ByteBuffer) ro3VarB.n).getShort(iA + ro3VarB.k);
            }
            na1Var.getClass();
            ThreadLocal threadLocal = na1.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            boolean zA = dg7.a(na1Var.a, sb.toString());
            int i3 = rk6Var.c & 4;
            rk6Var.c = zA ? i3 | 2 : i3 | 1;
        }
        return (rk6Var.c & 3) == 2;
    }

    public boolean D() {
        return !(((mw5) ((d45) this.l).l).isEmpty() && ((mw5) ((d45) this.n).l).isEmpty() && ((mw5) ((d45) this.m).l).isEmpty());
    }

    public Object E(CharSequence charSequence, int i, int i2, int i3, boolean z, rp1 rp1Var) {
        int i4;
        char c;
        up1 up1Var = new up1((to3) ((u51) this.m).m);
        int iCodePointAt = Character.codePointAt(charSequence, i);
        int i5 = 0;
        boolean zA = true;
        int iCharCount = i;
        loop0: while (true) {
            i4 = iCharCount;
            while (true) {
                if (iCharCount < i2 && i5 < i3 && zA) {
                    to3 to3Var = (to3) up1Var.c.a.get(iCodePointAt);
                    if (up1Var.a == 2) {
                        if (to3Var != null) {
                            up1Var.c = to3Var;
                            up1Var.f++;
                        } else {
                            if (iCodePointAt == 65038) {
                                up1Var.a();
                            } else if (iCodePointAt != 65039) {
                                to3 to3Var2 = up1Var.c;
                                if (to3Var2.b != null) {
                                    if (up1Var.f != 1) {
                                        up1Var.d = to3Var2;
                                        up1Var.a();
                                    } else if (up1Var.b()) {
                                        up1Var.d = up1Var.c;
                                        up1Var.a();
                                    } else {
                                        up1Var.a();
                                    }
                                    c = 3;
                                } else {
                                    up1Var.a();
                                }
                            }
                            c = 1;
                        }
                        c = 2;
                    } else if (to3Var == null) {
                        up1Var.a();
                        c = 1;
                    } else {
                        up1Var.a = (byte) 2;
                        up1Var.c = to3Var;
                        up1Var.f = 1;
                        c = 2;
                    }
                    up1Var.e = iCodePointAt;
                    if (c == 1) {
                        iCharCount = Character.charCount(Character.codePointAt(charSequence, i4)) + i4;
                        if (iCharCount >= i2) {
                            break;
                        }
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                        break;
                    }
                    if (c == 2) {
                        int iCharCount2 = Character.charCount(iCodePointAt) + iCharCount;
                        if (iCharCount2 < i2) {
                            iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
                        }
                        iCharCount = iCharCount2;
                    } else if (c == 3) {
                        if (!z && C(charSequence, i4, iCharCount, up1Var.d.b)) {
                            break;
                        }
                        zA = rp1Var.a(charSequence, i4, iCharCount, up1Var.d.b);
                        i5++;
                        break;
                    }
                } else {
                    break loop0;
                }
            }
        }
        if (up1Var.a == 2 && up1Var.c.b != null && ((up1Var.f > 1 || up1Var.b()) && i5 < i3 && zA && (z || !C(charSequence, i4, iCharCount, up1Var.c.b)))) {
            rp1Var.a(charSequence, i4, iCharCount, up1Var.c.b);
        }
        return rp1Var.c();
    }

    public void F(Object obj) {
        long jO = hq2.o();
        if (jO == gd6.a) {
            this.n = obj;
            return;
        }
        synchronized (this.m) {
            bd6 bd6Var = (bd6) ((AtomicReference) this.l).get();
            int iA = bd6Var.a(jO);
            if (iA < 0) {
                ((AtomicReference) this.l).set(bd6Var.b(jO, obj));
            } else {
                bd6Var.c[iA] = obj;
            }
        }
    }

    public void G(pl0 pl0Var) {
        ((rl0) this.n).k.c = pl0Var;
    }

    public void H(wc1 wc1Var) {
        ((rl0) this.n).k.a = wc1Var;
    }

    public void J(p53 p53Var) {
        ((rl0) this.n).k.b = p53Var;
    }

    public void K(long j) {
        ((rl0) this.n).k.d = j;
    }

    public void L() {
        synchronized (this) {
            ((AtomicInteger) this.l).decrementAndGet();
            if (((AtomicInteger) this.l).get() < 0) {
                throw new IllegalStateException("Unbalanced call to unblock() detected.");
            }
        }
    }

    public void M() {
        du3 du3Var = (du3) this.l;
        String str = (String) this.m;
        List list = (List) du3Var.l(str);
        if (list != null) {
            list.remove((z72) this.n);
        }
        if (list == null || list.isEmpty()) {
            return;
        }
        du3Var.n(str, list);
    }

    public void a(i63 i63Var, cq2 cq2Var) {
        d45 d45Var = (d45) this.l;
        d45 d45Var2 = (d45) this.m;
        d45 d45Var3 = (d45) this.n;
        int iOrdinal = cq2Var.ordinal();
        if (iOrdinal == 0) {
            d45Var.b(i63Var);
            d45Var3.b(i63Var);
            return;
        }
        if (iOrdinal == 1) {
            d45Var2.b(i63Var);
            d45Var3.b(i63Var);
            return;
        }
        if (iOrdinal == 2) {
            if (i63Var.r != null) {
                d45Var3.b(i63Var);
                return;
            } else {
                d45Var.b(i63Var);
                return;
            }
        }
        if (iOrdinal != 3) {
            lw.q();
        } else if (i63Var.r != null) {
            d45Var3.b(i63Var);
        } else {
            d45Var2.b(i63Var);
        }
    }

    public boolean b() {
        synchronized (this) {
            if (((AtomicBoolean) this.m).get()) {
                return false;
            }
            ((AtomicInteger) this.l).incrementAndGet();
            return true;
        }
    }

    public int c(int i) {
        BiometricPrompt.CryptoObject cryptoObjectB;
        BiometricManager biometricManager = (BiometricManager) this.m;
        int i2 = Build.VERSION.SDK_INT;
        int iA = 1;
        if (i2 >= 30) {
            if (biometricManager != null) {
                return j40.a(biometricManager, i);
            }
            Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
            return 1;
        }
        cw cwVar = (cw) this.l;
        if (!z88.b(i)) {
            return -2;
        }
        if (i == 0) {
            return 12;
        }
        Context context = cwVar.a;
        if (oo8.a(context) == null) {
            return 12;
        }
        int iD = 0;
        if (z88.a(i)) {
            return oo8.b(context) ? 0 : 11;
        }
        if (i2 != 29) {
            return d();
        }
        if (z88.c(i)) {
            if (biometricManager != null) {
                return i40.a(biometricManager);
            }
            Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
            return 1;
        }
        Method methodC = i40.c();
        if (methodC != null && (cryptoObjectB = ee8.b(ee8.a())) != null) {
            try {
                Object objInvoke = methodC.invoke(biometricManager, cryptoObjectB);
                if (objInvoke instanceof Integer) {
                    return ((Integer) objInvoke).intValue();
                }
                Log.w("BiometricManager", "Invalid return type for canAuthenticate(CryptoObject).");
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
                Log.w("BiometricManager", "Failed to invoke canAuthenticate(CryptoObject).", e);
            }
        }
        if (biometricManager == null) {
            Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
        } else {
            iA = i40.a(biometricManager);
        }
        String str = Build.MODEL;
        if (xf8.a(context) || iA != 0) {
            return iA;
        }
        if (!oo8.b(context)) {
            iD = d();
        } else if (d() != 0) {
            iD = -1;
        }
        return iD;
    }

    public int d() {
        qe0 qe0Var = (qe0) this.n;
        if (qe0Var == null) {
            Log.e("BiometricManager", "Failure in canAuthenticate(). FingerprintManager was null.");
            return 1;
        }
        qe0Var.getClass();
        return 12;
    }

    public void f() {
        ((ArrayList) this.m).clear();
        this.n = this.l;
        ((i63) this.l).Q();
    }

    @Override // com.aibrowser.runtime.e12
    public Object f0(f12 f12Var, g11 g11Var) {
        Object objQ = he.q(g11Var, f12Var, new j22((byte) 1, null, (p82) this.n), new e12[]{(e12) this.l, (e12) this.m});
        return objQ == e31.k ? objQ : nm6.a;
    }

    public boolean g(i63 i63Var) {
        return !(i63Var.r == null) && (((mw5) ((d45) this.l).l).contains(i63Var) || ((mw5) ((d45) this.m).l).contains(i63Var));
    }

    @Override // com.aibrowser.runtime.dw
    public Object i() {
        return this.n;
    }

    @Override // com.aibrowser.runtime.dw
    public void j(int i, Object obj) {
        ((i63) this.n).C(i, (i63) obj);
    }

    public void k(Bundle bundle) {
        HashSet hashSet = (HashSet) this.m;
        String string = ((Context) this.n).getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (ll2.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    t((Class) it.next(), hashSet2);
                }
            } catch (ClassNotFoundException e) {
                throw new lu0(e);
            }
        }
    }

    @Override // com.aibrowser.runtime.dw
    public void l(Object obj) {
        ((ArrayList) this.m).add(this.n);
        this.n = obj;
    }

    @Override // com.aibrowser.runtime.dw
    public void m() {
        e15 rectManager;
        qc qcVarM10getAutofillManager;
        e15 rectManager2;
        i63 i63Var = (i63) this.n;
        jz3 jz3Var = i63Var.P;
        if (!i63Var.I()) {
            rl2.a("onReuse is only expected on attached node");
        }
        bs6 bs6Var = i63Var.y;
        if (bs6Var != null) {
            bs6Var.m();
        }
        x63 x63Var = i63Var.R;
        if (x63Var != null) {
            x63Var.i(false);
        }
        i63Var.D = false;
        if (i63Var.a0) {
            i63Var.a0 = false;
        } else {
            kq3 kq3Var = i63Var.P.e;
            for (kq3 kq3Var2 = kq3Var; kq3Var2 != null; kq3Var2 = kq3Var2.o) {
                if (kq3Var2.x) {
                    kq3Var2.Z0();
                }
            }
            for (kq3 kq3Var3 = kq3Var; kq3Var3 != null; kq3Var3 = kq3Var3.o) {
                if (kq3Var3.x) {
                    kq3Var3.b1();
                }
            }
            while (kq3Var != null) {
                if (kq3Var.x) {
                    kq3Var.V0();
                }
                kq3Var = kq3Var.o;
            }
        }
        int i = i63Var.l;
        q84 q84Var = i63Var.x;
        if (q84Var != null && (rectManager2 = ((sd) q84Var).getRectManager()) != null) {
            rectManager2.h(i63Var);
        }
        i63Var.l = jm5.a.addAndGet(1);
        q84 q84Var2 = i63Var.x;
        if (q84Var2 != null) {
            sd sdVar = (sd) q84Var2;
            sdVar.m13getLayoutNodes().g(i);
            sdVar.m13getLayoutNodes().h(i63Var.l, i63Var);
        }
        for (kq3 kq3Var4 = jz3Var.f; kq3Var4 != null; kq3Var4 = kq3Var4.p) {
            kq3Var4.U0();
        }
        jz3Var.e();
        if (jz3Var.c(8)) {
            i63Var.G();
        }
        i63.X(i63Var);
        q84 q84Var3 = i63Var.x;
        if (q84Var3 != null && (qcVarM10getAutofillManager = ((sd) q84Var3).getAutofillManager()) != null) {
            sd sdVar2 = qcVarM10getAutofillManager.m;
            gm2 gm2Var = qcVarM10getAutofillManager.k;
            ft3 ft3Var = qcVarM10getAutofillManager.r;
            if (ft3Var.e(i)) {
                gm2Var.F(sdVar2, i, false);
            }
            hm5 hm5VarW = i63Var.w();
            if (hm5VarW != null && hm5VarW.k.b(rm5.r)) {
                ft3Var.a(i63Var.l);
                gm2Var.F(sdVar2, i63Var.l, true);
            }
        }
        q84 q84Var4 = i63Var.x;
        if (q84Var4 == null || (rectManager = ((sd) q84Var4).getRectManager()) == null) {
            return;
        }
        rectManager.g(i63Var);
    }

    @Override // com.aibrowser.runtime.dw
    public void n(int i, int i2, int i3) {
        ((i63) this.n).M(i, i2, i3);
    }

    @Override // com.aibrowser.runtime.dw
    public void o(int i, int i2) {
        ((i63) this.n).R(i, i2);
    }

    @Override // com.aibrowser.runtime.dw
    public void q() {
        ArrayList arrayList = (ArrayList) this.m;
        this.n = arrayList.remove(arrayList.size() - 1);
    }

    @Override // com.aibrowser.runtime.dw
    public void r(int i, Object obj) {
    }

    @Override // com.aibrowser.runtime.dw
    public void s() {
        q84 q84Var = ((i63) this.l).x;
        if (q84Var != null) {
            ((sd) q84Var).u();
        }
    }

    public Object t(Class cls, HashSet hashSet) {
        Object objB;
        HashMap map = (HashMap) this.l;
        if (Trace.isEnabled()) {
            try {
                et2.j(cls.getSimpleName());
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        if (map.containsKey(cls)) {
            objB = map.get(cls);
        } else {
            hashSet.add(cls);
            try {
                ll2 ll2Var = (ll2) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> listA = ll2Var.a();
                if (!listA.isEmpty()) {
                    for (Class cls2 : listA) {
                        if (!map.containsKey(cls2)) {
                            t(cls2, hashSet);
                        }
                    }
                }
                objB = ll2Var.b((Context) this.n);
                hashSet.remove(cls);
                map.put(cls, objB);
            } catch (Throwable th2) {
                throw new lu0(th2);
            }
        }
        Trace.endSection();
        return objB;
    }

    public String toString() {
        switch (this.k) {
            case lo8.c /* 12 */:
                String str = (String) this.n;
                String str2 = (String) this.m;
                StringBuilder sb = new StringBuilder("NavDeepLinkRequest{");
                Uri uri = (Uri) this.l;
                if (uri != null) {
                    sb.append(" uri=");
                    sb.append(String.valueOf(uri));
                }
                if (str2 != null) {
                    sb.append(" action=");
                    sb.append(str2);
                }
                if (str != null) {
                    sb.append(" mimetype=");
                    sb.append(str);
                }
                sb.append(" }");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public Object u() {
        long jO = hq2.o();
        if (jO == gd6.a) {
            return this.n;
        }
        bd6 bd6Var = (bd6) ((AtomicReference) this.l).get();
        int iA = bd6Var.a(jO);
        if (iA >= 0) {
            return bd6Var.c[iA];
        }
        return null;
    }

    public pl0 v() {
        return ((rl0) this.n).k.c;
    }

    public qh3 w() {
        LocaleList localeList = LocaleList.getDefault();
        synchronized (((lr0) this.n)) {
            try {
                qh3 qh3Var = (qh3) this.m;
                if (qh3Var != null && localeList == ((LocaleList) this.l)) {
                    return qh3Var;
                }
                int size = localeList.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i = 0; i < size; i++) {
                    arrayList.add(new ph3(localeList.get(i)));
                }
                qh3 qh3Var2 = new qh3(arrayList);
                this.l = localeList;
                this.m = qh3Var2;
                return qh3Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public long z() {
        return ((rl0) this.n).k.d;
    }

    public kr(t05 t05Var) {
        this.k = (byte) 13;
        this.l = new ky(0);
        this.m = new s00();
        this.n = new bl((Object) this, (Object) t05Var, (byte) 10);
    }

    public /* synthetic */ kr(Object obj, Object obj2, Object obj3, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
        this.n = obj3;
    }

    public kr(nd ndVar) {
        this.k = (byte) 4;
        this.l = new AtomicInteger(0);
        this.m = new AtomicBoolean(false);
        this.n = new AtomicBoolean(false);
    }

    public kr(View view) {
        this.k = (byte) 9;
        this.l = view;
        this.m = hw2.t(fc3.l, new ai(this, (byte) 11));
        this.n = new nv5(view);
    }

    public kr(rl0 rl0Var) {
        this.k = (byte) 3;
        this.n = rl0Var;
        this.l = new d45((Object) this, (byte) 8);
    }

    public kr(Runnable runnable) {
        this.k = (byte) 11;
        this.n = new CopyOnWriteArrayList();
        this.l = new HashMap();
        this.m = runnable;
    }

    public kr(Context context) {
        this.k = (byte) 0;
        this.n = context.getApplicationContext();
        this.m = new HashSet();
        this.l = new HashMap();
    }

    public kr(u51 u51Var, wz7 wz7Var, na1 na1Var, Set set) {
        this.k = (byte) 6;
        this.l = wz7Var;
        this.m = u51Var;
        this.n = na1Var;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            E(str, 0, str.length(), 1, true, new tp1(str));
        }
    }

    public kr(i63 i63Var) {
        this.k = (byte) 18;
        this.l = i63Var;
        this.m = new ArrayList();
        this.n = i63Var;
    }

    public kr(cw cwVar) {
        this.k = (byte) 2;
        this.l = cwVar;
        this.m = i40.b(cwVar.a);
        this.n = Build.VERSION.SDK_INT <= 29 ? qe0.o() : null;
    }
}
