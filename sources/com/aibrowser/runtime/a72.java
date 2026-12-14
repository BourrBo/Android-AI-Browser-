package com.aibrowser.runtime;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.google.ai.edge.litertlm.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class a72 {
    public final u62 A;
    public final es3 B;
    public gm2 C;
    public gm2 D;
    public gm2 E;
    public ArrayDeque F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public ArrayList L;
    public ArrayList M;
    public ArrayList N;
    public d72 O;
    public final pd P;
    public boolean b;
    public ArrayList e;
    public f44 g;
    public final ArrayList n;
    public final gm2 o;
    public final CopyOnWriteArrayList p;
    public final r62 q;
    public final r62 r;
    public final r62 s;
    public final r62 t;
    public final t62 u;
    public int v;
    public n62 w;
    public t60 x;
    public l62 y;
    public l62 z;
    public final ArrayList a = new ArrayList();
    public final u51 c = new u51();
    public ArrayList d = new ArrayList();
    public final q62 f = new q62(this);
    public e10 h = null;
    public boolean i = false;
    public final v00 j = new v00(this, 1);
    public final AtomicInteger k = new AtomicInteger();
    public final Map l = Collections.synchronizedMap(new HashMap());
    public final Map m = Collections.synchronizedMap(new HashMap());

    /* JADX WARN: Type inference failed for: r0v16, types: [com.aibrowser.runtime.r62] */
    /* JADX WARN: Type inference failed for: r0v17, types: [com.aibrowser.runtime.r62] */
    /* JADX WARN: Type inference failed for: r0v18, types: [com.aibrowser.runtime.r62] */
    /* JADX WARN: Type inference failed for: r0v19, types: [com.aibrowser.runtime.r62] */
    public a72() {
        Collections.synchronizedMap(new HashMap());
        this.n = new ArrayList();
        gm2 gm2Var = new gm2();
        gm2Var.k = this;
        gm2Var.l = new CopyOnWriteArrayList();
        this.o = gm2Var;
        this.p = new CopyOnWriteArrayList();
        final byte b = 0;
        this.q = new a01(this) { // from class: com.aibrowser.runtime.r62
            public final /* synthetic */ a72 b;

            {
                this.b = this;
            }

            @Override // com.aibrowser.runtime.a01
            public final void accept(Object obj) {
                byte b2 = b;
                a72 a72Var = this.b;
                switch (b2) {
                    case 0:
                        if (a72Var.L()) {
                            a72Var.j(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (a72Var.L() && num.intValue() == 80) {
                            a72Var.n(false);
                            break;
                        }
                        break;
                    case 2:
                        rs3 rs3Var = (rs3) obj;
                        if (a72Var.L()) {
                            rs3Var.getClass();
                            a72Var.o(false);
                        }
                        break;
                    default:
                        qm4 qm4Var = (qm4) obj;
                        if (a72Var.L()) {
                            qm4Var.getClass();
                            a72Var.t(false);
                        }
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.r = new a01(this) { // from class: com.aibrowser.runtime.r62
            public final /* synthetic */ a72 b;

            {
                this.b = this;
            }

            @Override // com.aibrowser.runtime.a01
            public final void accept(Object obj) {
                byte b3 = b2;
                a72 a72Var = this.b;
                switch (b3) {
                    case 0:
                        if (a72Var.L()) {
                            a72Var.j(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (a72Var.L() && num.intValue() == 80) {
                            a72Var.n(false);
                            break;
                        }
                        break;
                    case 2:
                        rs3 rs3Var = (rs3) obj;
                        if (a72Var.L()) {
                            rs3Var.getClass();
                            a72Var.o(false);
                        }
                        break;
                    default:
                        qm4 qm4Var = (qm4) obj;
                        if (a72Var.L()) {
                            qm4Var.getClass();
                            a72Var.t(false);
                        }
                        break;
                }
            }
        };
        final byte b3 = 2;
        this.s = new a01(this) { // from class: com.aibrowser.runtime.r62
            public final /* synthetic */ a72 b;

            {
                this.b = this;
            }

            @Override // com.aibrowser.runtime.a01
            public final void accept(Object obj) {
                byte b4 = b3;
                a72 a72Var = this.b;
                switch (b4) {
                    case 0:
                        if (a72Var.L()) {
                            a72Var.j(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (a72Var.L() && num.intValue() == 80) {
                            a72Var.n(false);
                            break;
                        }
                        break;
                    case 2:
                        rs3 rs3Var = (rs3) obj;
                        if (a72Var.L()) {
                            rs3Var.getClass();
                            a72Var.o(false);
                        }
                        break;
                    default:
                        qm4 qm4Var = (qm4) obj;
                        if (a72Var.L()) {
                            qm4Var.getClass();
                            a72Var.t(false);
                        }
                        break;
                }
            }
        };
        final byte b4 = 3;
        this.t = new a01(this) { // from class: com.aibrowser.runtime.r62
            public final /* synthetic */ a72 b;

            {
                this.b = this;
            }

            @Override // com.aibrowser.runtime.a01
            public final void accept(Object obj) {
                byte b5 = b4;
                a72 a72Var = this.b;
                switch (b5) {
                    case 0:
                        if (a72Var.L()) {
                            a72Var.j(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (a72Var.L() && num.intValue() == 80) {
                            a72Var.n(false);
                            break;
                        }
                        break;
                    case 2:
                        rs3 rs3Var = (rs3) obj;
                        if (a72Var.L()) {
                            rs3Var.getClass();
                            a72Var.o(false);
                        }
                        break;
                    default:
                        qm4 qm4Var = (qm4) obj;
                        if (a72Var.L()) {
                            qm4Var.getClass();
                            a72Var.t(false);
                        }
                        break;
                }
            }
        };
        this.u = new t62(this);
        this.v = -1;
        this.A = new u62(this);
        this.B = new es3((byte) 13, false);
        this.F = new ArrayDeque();
        this.P = new pd(this, (byte) 1);
    }

    public static HashSet E(e10 e10Var) {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < e10Var.a.size(); i++) {
            l62 l62Var = ((k72) e10Var.a.get(i)).b;
            if (l62Var != null && e10Var.g) {
                hashSet.add(l62Var);
            }
        }
        return hashSet;
    }

    public static boolean J(int i) {
        return Log.isLoggable("FragmentManager", i);
    }

    public static boolean K(l62 l62Var) {
        boolean zK = false;
        for (l62 l62Var2 : l62Var.F.c.r()) {
            if (l62Var2 != null) {
                zK = K(l62Var2);
            }
            if (zK) {
                return true;
            }
        }
        return false;
    }

    public static boolean M(l62 l62Var) {
        if (l62Var == null) {
            return true;
        }
        a72 a72Var = l62Var.D;
        return l62Var.equals(a72Var.z) && M(a72Var.y);
    }

    public static void c0(l62 l62Var) {
        if (J(2)) {
            Log.v("FragmentManager", "show: " + l62Var);
        }
        if (l62Var.K) {
            l62Var.K = false;
            l62Var.T = !l62Var.T;
        }
    }

    public final boolean A(boolean z) {
        boolean zA;
        ArrayList arrayList;
        e10 e10Var;
        z(z);
        if (!this.i && (e10Var = this.h) != null) {
            e10Var.r = false;
            e10Var.e();
            if (J(3)) {
                Log.d("FragmentManager", "Reversing mTransitioningOp " + this.h + " as part of execPendingActions for actions " + this.a);
            }
            this.h.g(false, false);
            this.a.add(0, this.h);
            Iterator it = this.h.a.iterator();
            while (it.hasNext()) {
                l62 l62Var = ((k72) it.next()).b;
                if (l62Var != null) {
                    l62Var.w = false;
                }
            }
            this.h = null;
        }
        boolean z2 = false;
        while (true) {
            ArrayList arrayList2 = this.L;
            ArrayList arrayList3 = this.M;
            synchronized (this.a) {
                if (this.a.isEmpty()) {
                    zA = false;
                } else {
                    try {
                        int size = this.a.size();
                        int i = 0;
                        zA = false;
                        while (true) {
                            arrayList = this.a;
                            if (i >= size) {
                                break;
                            }
                            zA |= ((x62) arrayList.get(i)).a(arrayList2, arrayList3);
                            i++;
                            throw th;
                        }
                        arrayList.clear();
                        this.w.a0.removeCallbacks(this.P);
                    } catch (Throwable th) {
                        this.a.clear();
                        this.w.a0.removeCallbacks(this.P);
                        throw th;
                    }
                }
            }
            if (!zA) {
                break;
            }
            z2 = true;
            this.b = true;
            try {
                U(this.L, this.M);
                e();
            } catch (Throwable th2) {
                e();
                throw th2;
            }
        }
        f0();
        if (this.K) {
            this.K = false;
            d0();
        }
        ((HashMap) this.c.l).values().removeAll(Collections.singleton(null));
        return z2;
    }

    public final void B(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        boolean z = ((e10) arrayList.get(i)).o;
        ArrayList arrayList3 = this.N;
        if (arrayList3 == null) {
            this.N = new ArrayList();
        } else {
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.N;
        u51 u51Var = this.c;
        arrayList4.addAll(u51Var.s());
        l62 l62VarN = this.z;
        boolean z2 = false;
        for (int i3 = i; i3 < i2; i3++) {
            e10 e10Var = (e10) arrayList.get(i3);
            boolean zBooleanValue = ((Boolean) arrayList2.get(i3)).booleanValue();
            ArrayList arrayList5 = this.N;
            l62VarN = !zBooleanValue ? e10Var.n(arrayList5, l62VarN) : e10Var.s(arrayList5, l62VarN);
            z2 = z2 || e10Var.g;
        }
        this.N.clear();
        if (!z && this.v >= 1) {
            for (int i4 = i; i4 < i2; i4++) {
                Iterator it = ((e10) arrayList.get(i4)).a.iterator();
                while (it.hasNext()) {
                    l62 l62Var = ((k72) it.next()).b;
                    if (l62Var != null && l62Var.D != null) {
                        u51Var.u(h(l62Var));
                    }
                }
            }
        }
        for (int i5 = i; i5 < i2; i5++) {
            e10 e10Var2 = (e10) arrayList.get(i5);
            if (((Boolean) arrayList2.get(i5)).booleanValue()) {
                e10Var2.d(-1);
                e10Var2.m();
            } else {
                e10Var2.d(1);
                e10Var2.l();
            }
        }
        boolean zBooleanValue2 = ((Boolean) arrayList2.get(i2 - 1)).booleanValue();
        ArrayList arrayList6 = this.n;
        if (z2 && !arrayList6.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                linkedHashSet.addAll(E((e10) it2.next()));
            }
            if (this.h == null) {
                Iterator it3 = arrayList6.iterator();
                while (it3.hasNext()) {
                    ps4.w(it3.next());
                    Iterator it4 = linkedHashSet.iterator();
                    if (it4.hasNext()) {
                        throw null;
                    }
                }
                Iterator it5 = arrayList6.iterator();
                while (it5.hasNext()) {
                    ps4.w(it5.next());
                    Iterator it6 = linkedHashSet.iterator();
                    if (it6.hasNext()) {
                        throw null;
                    }
                }
            }
        }
        for (int i6 = i; i6 < i2; i6++) {
            e10 e10Var3 = (e10) arrayList.get(i6);
            if (zBooleanValue2) {
                for (int size = e10Var3.a.size() - 1; size >= 0; size--) {
                    l62 l62Var2 = ((k72) e10Var3.a.get(size)).b;
                    if (l62Var2 != null) {
                        h(l62Var2).k();
                    }
                }
            } else {
                Iterator it7 = e10Var3.a.iterator();
                while (it7.hasNext()) {
                    l62 l62Var3 = ((k72) it7.next()).b;
                    if (l62Var3 != null) {
                        h(l62Var3).k();
                    }
                }
            }
        }
        O(this.v, true);
        for (lb1 lb1Var : g(arrayList, i, i2)) {
            lb1Var.l(zBooleanValue2);
            lb1Var.h();
            lb1Var.c();
        }
        while (i < i2) {
            e10 e10Var4 = (e10) arrayList.get(i);
            if (((Boolean) arrayList2.get(i)).booleanValue() && e10Var4.s >= 0) {
                e10Var4.s = -1;
            }
            e10Var4.q();
            i++;
        }
        if (!z2 || arrayList6.size() <= 0) {
            return;
        }
        ps4.w(arrayList6.get(0));
        throw null;
    }

    public final l62 C(int i) {
        u51 u51Var = this.c;
        ArrayList arrayList = (ArrayList) u51Var.k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            l62 l62Var = (l62) arrayList.get(size);
            if (l62Var != null && l62Var.H == i) {
                return l62Var;
            }
        }
        for (h72 h72Var : ((HashMap) u51Var.l).values()) {
            if (h72Var != null) {
                l62 l62VarJ = h72Var.j();
                if (l62VarJ.H == i) {
                    return l62VarJ;
                }
            }
        }
        return null;
    }

    public final l62 D(String str) {
        u51 u51Var = this.c;
        ArrayList arrayList = (ArrayList) u51Var.k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            l62 l62Var = (l62) arrayList.get(size);
            if (l62Var != null && str.equals(l62Var.J)) {
                return l62Var;
            }
        }
        for (h72 h72Var : ((HashMap) u51Var.l).values()) {
            if (h72Var != null) {
                l62 l62VarJ = h72Var.j();
                if (str.equals(l62VarJ.J)) {
                    return l62VarJ;
                }
            }
        }
        return null;
    }

    public final ViewGroup F(l62 l62Var) {
        ViewGroup viewGroup = l62Var.P;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (l62Var.I <= 0 || !this.x.K()) {
            return null;
        }
        View viewJ = this.x.J(l62Var.I);
        if (viewJ instanceof ViewGroup) {
            return (ViewGroup) viewJ;
        }
        return null;
    }

    public final u62 G() {
        l62 l62Var = this.y;
        return l62Var != null ? l62Var.D.G() : this.A;
    }

    public final es3 H() {
        l62 l62Var = this.y;
        return l62Var != null ? l62Var.D.H() : this.B;
    }

    public final void I(l62 l62Var) {
        if (J(2)) {
            Log.v("FragmentManager", "hide: " + l62Var);
        }
        if (l62Var.K) {
            return;
        }
        l62Var.K = true;
        l62Var.T = true ^ l62Var.T;
        b0(l62Var);
    }

    public final boolean L() {
        l62 l62Var = this.y;
        if (l62Var == null) {
            return true;
        }
        return l62Var.z() && this.y.r().L();
    }

    public final boolean N() {
        return this.H || this.I;
    }

    public final void O(int i, boolean z) {
        n62 n62Var;
        if (this.w == null && i != -1) {
            lw.r("No activity");
            return;
        }
        if (z || i != this.v) {
            this.v = i;
            u51 u51Var = this.c;
            HashMap map = (HashMap) u51Var.l;
            Iterator it = ((ArrayList) u51Var.k).iterator();
            while (it.hasNext()) {
                h72 h72Var = (h72) map.get(((l62) it.next()).o);
                if (h72Var != null) {
                    h72Var.k();
                }
            }
            for (h72 h72Var2 : map.values()) {
                if (h72Var2 != null) {
                    h72Var2.k();
                    l62 l62VarJ = h72Var2.j();
                    if (l62VarJ.v && !l62VarJ.B()) {
                        u51Var.v(h72Var2);
                    }
                }
            }
            d0();
            if (this.G && (n62Var = this.w) != null && this.v == 7) {
                n62Var.c0.invalidateOptionsMenu();
                this.G = false;
            }
        }
    }

    public final void P() {
        if (this.w == null) {
            return;
        }
        this.H = false;
        this.I = false;
        this.O.g = false;
        for (l62 l62Var : this.c.s()) {
            if (l62Var != null) {
                l62Var.D();
            }
        }
    }

    public final boolean Q() {
        return R(-1, 0);
    }

    public final boolean R(int i, int i2) {
        A(false);
        z(true);
        l62 l62Var = this.z;
        if (l62Var != null && i < 0 && l62Var.k().Q()) {
            return true;
        }
        boolean zS = S(this.L, this.M, i, i2);
        if (zS) {
            this.b = true;
            try {
                U(this.L, this.M);
                e();
            } catch (Throwable th) {
                e();
                throw th;
            }
        }
        f0();
        if (this.K) {
            this.K = false;
            d0();
        }
        ((HashMap) this.c.l).values().removeAll(Collections.singleton(null));
        return zS;
    }

    public final boolean S(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        boolean z = (i2 & 1) != 0;
        int size = -1;
        if (!this.d.isEmpty()) {
            if (i < 0) {
                size = z ? 0 : this.d.size() - 1;
            } else {
                int size2 = this.d.size() - 1;
                while (size2 >= 0) {
                    e10 e10Var = (e10) this.d.get(size2);
                    if (i >= 0 && i == e10Var.s) {
                        break;
                    }
                    size2--;
                }
                if (size2 < 0) {
                    size = size2;
                } else if (z) {
                    size = size2;
                    while (size > 0) {
                        e10 e10Var2 = (e10) this.d.get(size - 1);
                        if (i < 0 || i != e10Var2.s) {
                            break;
                        }
                        size--;
                    }
                } else if (size2 != this.d.size() - 1) {
                    size = size2 + 1;
                }
            }
        }
        if (size < 0) {
            return false;
        }
        for (int size3 = this.d.size() - 1; size3 >= size; size3--) {
            arrayList.add((e10) this.d.remove(size3));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void T(l62 l62Var) {
        if (J(2)) {
            Log.v("FragmentManager", "remove: " + l62Var + " nesting=" + l62Var.C);
        }
        boolean zB = l62Var.B();
        if (l62Var.L && zB) {
            return;
        }
        u51 u51Var = this.c;
        synchronized (((ArrayList) u51Var.k)) {
            ((ArrayList) u51Var.k).remove(l62Var);
        }
        l62Var.u = false;
        if (K(l62Var)) {
            this.G = true;
        }
        l62Var.v = true;
        b0(l62Var);
    }

    public final void U(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            lw.r("Internal error with the back stack records");
            return;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!((e10) arrayList.get(i)).o) {
                if (i2 != i) {
                    B(arrayList, arrayList2, i2, i);
                }
                i2 = i + 1;
                if (((Boolean) arrayList2.get(i)).booleanValue()) {
                    while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((e10) arrayList.get(i2)).o) {
                        i2++;
                    }
                }
                B(arrayList, arrayList2, i, i2);
                i = i2 - 1;
            }
            i++;
        }
        if (i2 != size) {
            B(arrayList, arrayList2, i2, size);
        }
    }

    public final void V(Bundle bundle) {
        gm2 gm2Var;
        h72 h72Var;
        Bundle bundle2;
        Bundle bundle3;
        for (String str : bundle.keySet()) {
            if (str.startsWith("result_") && (bundle3 = bundle.getBundle(str)) != null) {
                bundle3.setClassLoader(this.w.Z.getClassLoader());
                this.m.put(str.substring(7), bundle3);
            }
        }
        HashMap map = new HashMap();
        for (String str2 : bundle.keySet()) {
            if (str2.startsWith("fragment_") && (bundle2 = bundle.getBundle(str2)) != null) {
                bundle2.setClassLoader(this.w.Z.getClassLoader());
                map.put(str2.substring(9), bundle2);
            }
        }
        u51 u51Var = this.c;
        HashMap map2 = (HashMap) u51Var.m;
        HashMap map3 = (HashMap) u51Var.l;
        map2.clear();
        map2.putAll(map);
        b72 b72Var = (b72) bundle.getParcelable("state");
        if (b72Var == null) {
            return;
        }
        map3.clear();
        Iterator it = b72Var.k.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            gm2Var = this.o;
            if (!zHasNext) {
                break;
            }
            Bundle bundleX = u51Var.x((String) it.next(), null);
            if (bundleX != null) {
                l62 l62Var = (l62) this.O.b.get(((g72) bundleX.getParcelable("state")).l);
                if (l62Var != null) {
                    if (J(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + l62Var);
                    }
                    h72Var = new h72(gm2Var, u51Var, l62Var, bundleX);
                } else {
                    h72Var = new h72(this.o, this.c, this.w.Z.getClassLoader(), G(), bundleX);
                }
                l62 l62VarJ = h72Var.j();
                l62VarJ.l = bundleX;
                l62VarJ.D = this;
                if (J(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + l62VarJ.o + "): " + l62VarJ);
                }
                h72Var.m(this.w.Z.getClassLoader());
                u51Var.u(h72Var);
                h72Var.p(this.v);
            }
        }
        d72 d72Var = this.O;
        d72Var.getClass();
        for (l62 l62Var2 : new ArrayList(d72Var.b.values())) {
            if (map3.get(l62Var2.o) == null) {
                if (J(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + l62Var2 + " that was not found in the set of active Fragments " + b72Var.k);
                }
                this.O.h(l62Var2);
                l62Var2.D = this;
                h72 h72Var2 = new h72(gm2Var, u51Var, l62Var2);
                h72Var2.p(1);
                h72Var2.k();
                l62Var2.v = true;
                h72Var2.k();
            }
        }
        ArrayList<String> arrayList = b72Var.l;
        ((ArrayList) u51Var.k).clear();
        if (arrayList != null) {
            for (String str3 : arrayList) {
                l62 l62VarO = u51Var.o(str3);
                if (l62VarO == null) {
                    lw.r(ps4.l("No instantiated fragment for (", str3, ")"));
                    return;
                }
                if (J(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + l62VarO);
                }
                u51Var.e(l62VarO);
            }
        }
        if (b72Var.m != null) {
            this.d = new ArrayList(b72Var.m.length);
            int i = 0;
            while (true) {
                f10[] f10VarArr = b72Var.m;
                if (i >= f10VarArr.length) {
                    break;
                }
                e10 e10VarA = f10VarArr[i].a(this);
                if (J(2)) {
                    StringBuilder sbP = ps4.p("restoreAllState: back stack #", i, " (index ");
                    sbP.append(e10VarA.s);
                    sbP.append("): ");
                    sbP.append(e10VarA);
                    Log.v("FragmentManager", sbP.toString());
                    PrintWriter printWriter = new PrintWriter(new ki3());
                    e10VarA.k("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(e10VarA);
                i++;
            }
        } else {
            this.d = new ArrayList();
        }
        this.k.set(b72Var.n);
        String str4 = b72Var.o;
        if (str4 != null) {
            l62 l62VarO2 = u51Var.o(str4);
            this.z = l62VarO2;
            s(l62VarO2);
        }
        ArrayList arrayList2 = b72Var.p;
        if (arrayList2 != null) {
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                this.l.put((String) arrayList2.get(i2), (g10) b72Var.q.get(i2));
            }
        }
        this.F = new ArrayDeque(b72Var.r);
    }

    public final Bundle W() {
        f10[] f10VarArr;
        ArrayList arrayList;
        Bundle bundle = new Bundle();
        Iterator it = f().iterator();
        while (it.hasNext()) {
            ((lb1) it.next()).e();
        }
        x();
        A(true);
        this.H = true;
        this.O.g = true;
        u51 u51Var = this.c;
        u51Var.getClass();
        HashMap map = (HashMap) u51Var.l;
        ArrayList arrayList2 = new ArrayList(map.size());
        for (h72 h72Var : map.values()) {
            if (h72Var != null) {
                l62 l62VarJ = h72Var.j();
                u51Var.x(l62VarJ.o, h72Var.o());
                arrayList2.add(l62VarJ.o);
                if (J(2)) {
                    Log.v("FragmentManager", "Saved state of " + l62VarJ + ": " + l62VarJ.l);
                }
            }
        }
        HashMap map2 = (HashMap) this.c.m;
        if (!map2.isEmpty()) {
            u51 u51Var2 = this.c;
            synchronized (((ArrayList) u51Var2.k)) {
                try {
                    f10VarArr = null;
                    if (((ArrayList) u51Var2.k).isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(((ArrayList) u51Var2.k).size());
                        for (l62 l62Var : (ArrayList) u51Var2.k) {
                            arrayList.add(l62Var.o);
                            if (J(2)) {
                                Log.v("FragmentManager", "saveAllState: adding fragment (" + l62Var.o + "): " + l62Var);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            int size = this.d.size();
            if (size > 0) {
                f10VarArr = new f10[size];
                for (int i = 0; i < size; i++) {
                    f10VarArr[i] = new f10((e10) this.d.get(i));
                    if (J(2)) {
                        StringBuilder sbP = ps4.p("saveAllState: adding back stack #", i, ": ");
                        sbP.append(this.d.get(i));
                        Log.v("FragmentManager", sbP.toString());
                    }
                }
            }
            b72 b72Var = new b72();
            b72Var.k = arrayList2;
            b72Var.l = arrayList;
            b72Var.m = f10VarArr;
            b72Var.n = this.k.get();
            l62 l62Var2 = this.z;
            if (l62Var2 != null) {
                b72Var.o = l62Var2.o;
            }
            b72Var.p.addAll(this.l.keySet());
            b72Var.q.addAll(this.l.values());
            b72Var.r = new ArrayList(this.F);
            bundle.putParcelable("state", b72Var);
            for (String str : this.m.keySet()) {
                bundle.putBundle(ps4.k("result_", str), (Bundle) this.m.get(str));
            }
            for (String str2 : map2.keySet()) {
                bundle.putBundle(ps4.k("fragment_", str2), (Bundle) map2.get(str2));
            }
        } else if (J(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle;
        }
        return bundle;
    }

    public final void X() {
        synchronized (this.a) {
            try {
                if (this.a.size() == 1) {
                    this.w.a0.removeCallbacks(this.P);
                    this.w.a0.post(this.P);
                    f0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void Y(l62 l62Var, boolean z) {
        ViewGroup viewGroupF = F(l62Var);
        if (viewGroupF == null || !(viewGroupF instanceof p62)) {
            return;
        }
        ((p62) viewGroupF).setDrawDisappearingViewsLast(!z);
    }

    public final void Z(l62 l62Var, cd3 cd3Var) {
        if (l62Var.equals(this.c.o(l62Var.o)) && (l62Var.E == null || l62Var.D == this)) {
            l62Var.W = cd3Var;
        } else {
            b35.e("Fragment ", l62Var, " is not an active fragment of FragmentManager ", this);
        }
    }

    public final h72 a(l62 l62Var) {
        String str = l62Var.V;
        if (str != null) {
            j72.c(l62Var, str);
        }
        if (J(2)) {
            Log.v("FragmentManager", "add: " + l62Var);
        }
        h72 h72VarH = h(l62Var);
        l62Var.D = this;
        u51 u51Var = this.c;
        u51Var.u(h72VarH);
        if (!l62Var.L) {
            u51Var.e(l62Var);
            l62Var.v = false;
            l62Var.T = false;
            if (K(l62Var)) {
                this.G = true;
            }
        }
        return h72VarH;
    }

    public final void a0(l62 l62Var) {
        if (l62Var != null) {
            if (!l62Var.equals(this.c.o(l62Var.o)) || (l62Var.E != null && l62Var.D != this)) {
                b35.e("Fragment ", l62Var, " is not an active fragment of FragmentManager ", this);
                return;
            }
        }
        l62 l62Var2 = this.z;
        this.z = l62Var;
        s(l62Var2);
        s(this.z);
    }

    public final void b(n62 n62Var, t60 t60Var, l62 l62Var) {
        d72 d72Var;
        if (this.w != null) {
            lw.r("Already attached");
            return;
        }
        this.w = n62Var;
        this.x = t60Var;
        this.y = l62Var;
        CopyOnWriteArrayList copyOnWriteArrayList = this.p;
        if (l62Var != null) {
            copyOnWriteArrayList.add(new v62(l62Var));
        } else if (n62Var != null) {
            copyOnWriteArrayList.add(n62Var);
        }
        if (this.y != null) {
            f0();
        }
        if (n62Var != null) {
            f44 f44VarA = n62Var.c0.a();
            this.g = f44VarA;
            f44VarA.a(l62Var != null ? l62Var : n62Var, this.j);
        }
        byte b = 0;
        if (l62Var != null) {
            d72 d72Var2 = l62Var.D.O;
            HashMap map = d72Var2.c;
            d72Var = (d72) map.get(l62Var.o);
            if (d72Var == null) {
                d72Var = new d72(d72Var2.e);
                map.put(l62Var.o, d72Var);
            }
            this.O = d72Var;
        } else if (n62Var != null) {
            ms6 ms6VarF = n62Var.c0.f();
            m31 m31Var = m31.b;
            m31Var.getClass();
            u51 u51Var = new u51(ms6VarF, d72.h, m31Var);
            gy2 gy2VarB = f35.a.b(d72.class);
            String strQ = gy2VarB.q();
            if (strQ == null) {
                lw.n("Local and anonymous classes can not be ViewModels");
                return;
            } else {
                d72Var = (d72) u51Var.t(gy2VarB, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strQ));
                this.O = d72Var;
            }
        } else {
            d72Var = new d72(false);
            this.O = d72Var;
        }
        d72Var.g = N();
        this.c.n = this.O;
        n62 n62Var2 = this.w;
        if (n62Var2 != null && l62Var == null) {
            gm2 gm2VarJ = n62Var2.j();
            gm2VarJ.K("android:support:fragments", new su0(this, (byte) 3));
            Bundle bundleJ = gm2VarJ.j("android:support:fragments");
            if (bundleJ != null) {
                V(bundleJ);
            }
        }
        n62 n62Var3 = this.w;
        if (n62Var3 != null) {
            xu0 xu0Var = n62Var3.c0.s;
            String strConcat = "FragmentManager:".concat(l62Var != null ? ps4.n(new StringBuilder(), l62Var.o, ":") : "");
            byte b2 = 1;
            this.C = xu0Var.c(strConcat.concat("StartActivityForResult"), new g5(b2), new s62(this, b2));
            byte b3 = 2;
            this.D = xu0Var.c(strConcat.concat("StartIntentSenderForResult"), new g5(b3), new s62(this, b3));
            this.E = xu0Var.c(strConcat.concat("RequestPermissions"), new g5(b), new s62(this, b));
        }
        n62 n62Var4 = this.w;
        if (n62Var4 != null) {
            o62 o62Var = n62Var4.c0;
            r62 r62Var = this.q;
            r62Var.getClass();
            o62Var.t.add(r62Var);
        }
        n62 n62Var5 = this.w;
        if (n62Var5 != null) {
            o62 o62Var2 = n62Var5.c0;
            r62 r62Var2 = this.r;
            r62Var2.getClass();
            o62Var2.u.add(r62Var2);
        }
        n62 n62Var6 = this.w;
        if (n62Var6 != null) {
            o62 o62Var3 = n62Var6.c0;
            r62 r62Var3 = this.s;
            r62Var3.getClass();
            o62Var3.w.add(r62Var3);
        }
        n62 n62Var7 = this.w;
        if (n62Var7 != null) {
            o62 o62Var4 = n62Var7.c0;
            r62 r62Var4 = this.t;
            r62Var4.getClass();
            o62Var4.x.add(r62Var4);
        }
        n62 n62Var8 = this.w;
        if (n62Var8 == null || l62Var != null) {
            return;
        }
        o62 o62Var5 = n62Var8.c0;
        t62 t62Var = this.u;
        t62Var.getClass();
        kr krVar = o62Var5.m;
        ((CopyOnWriteArrayList) krVar.n).add(t62Var);
        ((Runnable) krVar.m).run();
    }

    public final void b0(l62 l62Var) {
        ViewGroup viewGroupF = F(l62Var);
        if (viewGroupF != null) {
            if (l62Var.u() + l62Var.t() + l62Var.o() + l62Var.n() > 0) {
                if (viewGroupF.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    viewGroupF.setTag(R.id.visible_removing_fragment_view_tag, l62Var);
                }
                ((l62) viewGroupF.getTag(R.id.visible_removing_fragment_view_tag)).c0(l62Var.s());
            }
        }
    }

    public final void c(l62 l62Var) {
        if (J(2)) {
            Log.v("FragmentManager", "attach: " + l62Var);
        }
        if (l62Var.L) {
            l62Var.L = false;
            if (l62Var.u) {
                return;
            }
            this.c.e(l62Var);
            if (J(2)) {
                Log.v("FragmentManager", "add from attach: " + l62Var);
            }
            if (K(l62Var)) {
                this.G = true;
            }
        }
    }

    public final void d() {
        if (J(3)) {
            Log.d("FragmentManager", "cancelBackStackTransition for transition " + this.h);
        }
        e10 e10Var = this.h;
        if (e10Var != null) {
            e10Var.r = false;
            e10Var.e();
            this.h.p(new aj(this, (byte) 2));
            this.h.f();
            this.i = true;
            A(true);
            Iterator it = f().iterator();
            while (it.hasNext()) {
                ((lb1) it.next()).e();
            }
            this.i = false;
            this.h = null;
        }
    }

    public final void d0() {
        for (h72 h72Var : this.c.q()) {
            l62 l62VarJ = h72Var.j();
            if (l62VarJ.Q) {
                if (this.b) {
                    this.K = true;
                } else {
                    l62VarJ.Q = false;
                    h72Var.k();
                }
            }
        }
    }

    public final void e() {
        this.b = false;
        this.M.clear();
        this.L.clear();
    }

    public final void e0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new ki3());
        n62 n62Var = this.w;
        if (n62Var == null) {
            try {
                w("  ", null, printWriter, new String[0]);
                throw illegalStateException;
            } catch (Exception e) {
                Log.e("FragmentManager", "Failed dumping state", e);
                throw illegalStateException;
            }
        }
        try {
            n62Var.c0.dump("  ", null, printWriter, new String[0]);
            throw illegalStateException;
        } catch (Exception e2) {
            Log.e("FragmentManager", "Failed dumping state", e2);
            throw illegalStateException;
        }
    }

    public final HashSet f() {
        HashSet hashSet = new HashSet();
        Iterator it = this.c.q().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((h72) it.next()).j().P;
            if (viewGroup != null) {
                hashSet.add(lb1.g(viewGroup, H()));
            }
        }
        return hashSet;
    }

    public final void f0() {
        synchronized (this.a) {
            try {
                if (!this.a.isEmpty()) {
                    this.j.f(true);
                    if (J(3)) {
                        Log.d("FragmentManager", "FragmentManager " + this + " enabling OnBackPressedCallback, caused by non-empty pending actions");
                    }
                    return;
                }
                boolean z = this.d.size() + (this.h != null ? 1 : 0) > 0 && M(this.y);
                if (J(3)) {
                    Log.d("FragmentManager", "OnBackPressedCallback for FragmentManager " + this + " enabled state is " + z);
                }
                this.j.f(z);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final HashSet g(ArrayList arrayList, int i, int i2) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i < i2) {
            Iterator it = ((e10) arrayList.get(i)).a.iterator();
            while (it.hasNext()) {
                l62 l62Var = ((k72) it.next()).b;
                if (l62Var != null && (viewGroup = l62Var.P) != null) {
                    hashSet.add(lb1.f(viewGroup, this));
                }
            }
            i++;
        }
        return hashSet;
    }

    public final h72 h(l62 l62Var) {
        String str = l62Var.o;
        u51 u51Var = this.c;
        h72 h72Var = (h72) ((HashMap) u51Var.l).get(str);
        if (h72Var != null) {
            return h72Var;
        }
        h72 h72Var2 = new h72(this.o, u51Var, l62Var);
        h72Var2.m(this.w.Z.getClassLoader());
        h72Var2.p(this.v);
        return h72Var2;
    }

    public final void i(l62 l62Var) {
        if (J(2)) {
            Log.v("FragmentManager", "detach: " + l62Var);
        }
        if (l62Var.L) {
            return;
        }
        l62Var.L = true;
        if (l62Var.u) {
            if (J(2)) {
                Log.v("FragmentManager", "remove from detach: " + l62Var);
            }
            u51 u51Var = this.c;
            synchronized (((ArrayList) u51Var.k)) {
                ((ArrayList) u51Var.k).remove(l62Var);
            }
            l62Var.u = false;
            if (K(l62Var)) {
                this.G = true;
            }
            b0(l62Var);
        }
    }

    public final void j(boolean z) {
        if (z && this.w != null) {
            e0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (l62 l62Var : this.c.s()) {
            if (l62Var != null) {
                l62Var.R();
                if (z) {
                    l62Var.F.j(true);
                }
            }
        }
    }

    public final boolean k() {
        if (this.v < 1) {
            return false;
        }
        for (l62 l62Var : this.c.s()) {
            if (l62Var != null && l62Var.S()) {
                return true;
            }
        }
        return false;
    }

    public final boolean l() {
        if (this.v < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z = false;
        for (l62 l62Var : this.c.s()) {
            if (l62Var != null && l62Var.C() && l62Var.T()) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(l62Var);
                z = true;
            }
        }
        if (this.e != null) {
            for (int i = 0; i < this.e.size(); i++) {
                l62 l62Var2 = (l62) this.e.get(i);
                if (arrayList == null || !arrayList.contains(l62Var2)) {
                    l62Var2.getClass();
                }
            }
        }
        this.e = arrayList;
        return z;
    }

    public final void m() {
        boolean zIsChangingConfigurations = true;
        this.J = true;
        A(true);
        x();
        n62 n62Var = this.w;
        u51 u51Var = this.c;
        if (n62Var != null) {
            zIsChangingConfigurations = ((d72) u51Var.n).f;
        } else {
            Context context = n62Var.Z;
            if (context instanceof Activity) {
                zIsChangingConfigurations = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (zIsChangingConfigurations) {
            Iterator it = this.l.values().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((g10) it.next()).k.iterator();
                while (it2.hasNext()) {
                    ((d72) u51Var.n).f((String) it2.next(), false);
                }
            }
        }
        v(-1);
        n62 n62Var2 = this.w;
        if (n62Var2 != null) {
            o62 o62Var = n62Var2.c0;
            r62 r62Var = this.r;
            r62Var.getClass();
            o62Var.u.remove(r62Var);
        }
        n62 n62Var3 = this.w;
        if (n62Var3 != null) {
            o62 o62Var2 = n62Var3.c0;
            r62 r62Var2 = this.q;
            r62Var2.getClass();
            o62Var2.t.remove(r62Var2);
        }
        n62 n62Var4 = this.w;
        if (n62Var4 != null) {
            o62 o62Var3 = n62Var4.c0;
            r62 r62Var3 = this.s;
            r62Var3.getClass();
            o62Var3.w.remove(r62Var3);
        }
        n62 n62Var5 = this.w;
        if (n62Var5 != null) {
            o62 o62Var4 = n62Var5.c0;
            r62 r62Var4 = this.t;
            r62Var4.getClass();
            o62Var4.x.remove(r62Var4);
        }
        n62 n62Var6 = this.w;
        if (n62Var6 != null && this.y == null) {
            o62 o62Var5 = n62Var6.c0;
            t62 t62Var = this.u;
            t62Var.getClass();
            kr krVar = o62Var5.m;
            ((CopyOnWriteArrayList) krVar.n).remove(t62Var);
            ps4.w(((HashMap) krVar.l).remove(t62Var));
            ((Runnable) krVar.m).run();
        }
        this.w = null;
        this.x = null;
        this.y = null;
        if (this.g != null) {
            this.j.e();
            this.g = null;
        }
        gm2 gm2Var = this.C;
        if (gm2Var != null) {
            gm2Var.N();
            this.D.N();
            this.E.N();
        }
    }

    public final void n(boolean z) {
        if (z && this.w != null) {
            e0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (l62 l62Var : this.c.s()) {
            if (l62Var != null) {
                l62Var.V();
                if (z) {
                    l62Var.F.n(true);
                }
            }
        }
    }

    public final void o(boolean z) {
        if (z && this.w != null) {
            e0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (l62 l62Var : this.c.s()) {
            if (l62Var != null && z) {
                l62Var.F.o(true);
            }
        }
    }

    public final void p() {
        for (l62 l62Var : this.c.r()) {
            if (l62Var != null) {
                l62Var.A();
                l62Var.F.p();
            }
        }
    }

    public final boolean q() {
        if (this.v < 1) {
            return false;
        }
        for (l62 l62Var : this.c.s()) {
            if (l62Var != null && l62Var.W()) {
                return true;
            }
        }
        return false;
    }

    public final void r() {
        if (this.v < 1) {
            return;
        }
        for (l62 l62Var : this.c.s()) {
            if (l62Var != null) {
                l62Var.X();
            }
        }
    }

    public final void s(l62 l62Var) {
        if (l62Var != null) {
            if (l62Var.equals(this.c.o(l62Var.o))) {
                l62Var.Z();
            }
        }
    }

    public final void t(boolean z) {
        if (z && this.w != null) {
            e0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (l62 l62Var : this.c.s()) {
            if (l62Var != null && z) {
                l62Var.F.t(true);
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        l62 l62Var = this.y;
        if (l62Var != null) {
            sb.append(l62Var.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.y)));
            sb.append("}");
        } else {
            n62 n62Var = this.w;
            if (n62Var != null) {
                sb.append(n62Var.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.w)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public final boolean u() {
        boolean z = false;
        if (this.v < 1) {
            return false;
        }
        for (l62 l62Var : this.c.s()) {
            if (l62Var != null && l62Var.C() && l62Var.Y()) {
                z = true;
            }
        }
        return z;
    }

    public final void v(int i) {
        try {
            this.b = true;
            for (h72 h72Var : ((HashMap) this.c.l).values()) {
                if (h72Var != null) {
                    h72Var.p(i);
                }
            }
            O(i, false);
            Iterator it = f().iterator();
            while (it.hasNext()) {
                ((lb1) it.next()).d();
            }
            this.b = false;
            A(true);
        } catch (Throwable th) {
            this.b = false;
            throw th;
        }
    }

    public final void w(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        String str2 = str + "    ";
        u51 u51Var = this.c;
        ArrayList arrayList = (ArrayList) u51Var.k;
        String str3 = str + "    ";
        HashMap map = (HashMap) u51Var.l;
        if (!map.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (h72 h72Var : map.values()) {
                printWriter.print(str);
                if (h72Var != null) {
                    l62 l62VarJ = h72Var.j();
                    printWriter.println(l62VarJ);
                    l62VarJ.c(str3, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size2 = arrayList.size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size2; i++) {
                l62 l62Var = (l62) arrayList.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(l62Var.toString());
            }
        }
        ArrayList arrayList2 = this.e;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size; i2++) {
                l62 l62Var2 = (l62) this.e.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(l62Var2.toString());
            }
        }
        int size3 = this.d.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size3; i3++) {
                e10 e10Var = (e10) this.d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(e10Var.toString());
                e10Var.j(str2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.k.get());
        synchronized (this.a) {
            try {
                int size4 = this.a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i4 = 0; i4 < size4; i4++) {
                        Object obj = (x62) this.a.get(i4);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i4);
                        printWriter.print(": ");
                        printWriter.println(obj);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.w);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.x);
        if (this.y != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.y);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.v);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.H);
        printWriter.print(" mStopped=");
        printWriter.print(this.I);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.J);
        if (this.G) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.G);
        }
    }

    public final void x() {
        Iterator it = f().iterator();
        while (it.hasNext()) {
            ((lb1) it.next()).d();
        }
    }

    public final void y(x62 x62Var, boolean z) {
        if (!z) {
            if (this.w == null) {
                if (this.J) {
                    lw.r("FragmentManager has been destroyed");
                    return;
                } else {
                    lw.r("FragmentManager has not been attached to a host.");
                    return;
                }
            }
            if (N()) {
                lw.r("Can not perform this action after onSaveInstanceState");
                return;
            }
        }
        synchronized (this.a) {
            try {
                if (this.w == null) {
                    if (!z) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.a.add(x62Var);
                    X();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void z(boolean z) {
        if (this.b) {
            lw.r("FragmentManager is already executing transactions");
            return;
        }
        if (this.w == null) {
            if (this.J) {
                lw.r("FragmentManager has been destroyed");
                return;
            } else {
                lw.r("FragmentManager has not been attached to a host.");
                return;
            }
        }
        if (Looper.myLooper() != this.w.a0.getLooper()) {
            lw.r("Must be called from main thread of fragment host");
            return;
        }
        if (!z && N()) {
            lw.r("Can not perform this action after onSaveInstanceState");
        } else if (this.L == null) {
            this.L = new ArrayList();
            this.M = new ArrayList();
        }
    }
}
