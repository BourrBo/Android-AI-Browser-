package com.aibrowser.runtime;

import android.os.Build;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sb3 {
    public final u21 a;
    public ue2 b;
    public bm6 c;
    public ig4 d;
    public final oz5 e;
    public final kx f;
    public final ln3 g;
    public volatile boolean h;
    public volatile int i;
    public final xy5 j;
    public final mz4 k;
    public final lq5 l;
    public final /* synthetic */ tb3 m;

    public sb3(tb3 tb3Var, u21 u21Var, lg4 lg4Var) {
        ig4 ig4Var;
        af4 af4Var;
        this.m = tb3Var;
        u21Var.getClass();
        this.a = u21Var;
        this.c = new qg4();
        ig4 ig4Var2 = ig4.e;
        af4 af4Var2 = lg4Var != null ? (af4) lg4Var.d.a() : null;
        if (af4Var2 != null) {
            ig4Var = new ig4(af4Var2);
        } else {
            ig4Var = ig4.e;
            ig4Var.getClass();
        }
        this.d = ig4Var;
        oz5 oz5Var = new oz5((byte) 19);
        if (lg4Var != null && (af4Var = (af4) lg4Var.d.a()) != null) {
            oz5Var.J(af4Var.e, af4Var.f);
        }
        this.e = oz5Var;
        kx kxVar = new kx();
        this.f = kxVar;
        this.g = new ln3((byte) 11);
        this.j = rl3.m(Boolean.FALSE);
        this.k = (mz4) oz5Var.n;
        this.l = y75.f(0, 64, kd0.l);
        ((CopyOnWriteArrayList) kxVar.l).add(new p73(this, (byte) 12));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x002b  */
    public final Object a(List list, int i, int i2, boolean z, mg3 mg3Var, mg3 mg3Var2, ue2 ue2Var, h11 h11Var) {
        rg4 rg4Var;
        ue2 ue2Var2;
        ig4 ig4Var;
        mg3 mg3Var3;
        List list2;
        boolean z2;
        ue2 ue2Var3;
        ig4 ig4Var2;
        mg3 mg3Var4;
        ue2 ue2Var4;
        List list3;
        List list4;
        int i3 = i;
        int i4 = i2;
        nm6 nm6Var = nm6.a;
        if (h11Var instanceof rg4) {
            rg4Var = (rg4) h11Var;
            int i5 = rg4Var.w;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                rg4Var.w = i5 - Integer.MIN_VALUE;
            } else {
                rg4Var = new rg4(this, h11Var);
            }
        } else {
            rg4Var = new rg4(this, h11Var);
        }
        Object obj = rg4Var.u;
        e31 e31Var = e31.k;
        int i6 = rg4Var.w;
        if (i6 == 0) {
            et2.M(obj);
            if (z && mg3Var == null) {
                lw.n("Cannot dispatch LoadStates in PagingDataPresenter without source LoadStates set.");
                return null;
            }
            this.h = false;
            ig4 ig4Var3 = this.d;
            ue2 ue2Var5 = this.b;
            ig4 ig4Var4 = new ig4(i3, i4, list);
            this.d.getClass();
            this.d = ig4Var4;
            this.b = ue2Var;
            try {
                rg4Var.k = list;
                rg4Var.l = mg3Var;
                mg3Var3 = mg3Var2;
                rg4Var.m = mg3Var3;
                rg4Var.n = ue2Var;
                rg4Var.o = ig4Var3;
                rg4Var.p = ue2Var5;
                rg4Var.q = ig4Var4;
                rg4Var.r = i3;
                rg4Var.s = i4;
                rg4Var.t = z;
                rg4Var.w = 1;
                tb3 tb3Var = this.m;
                tb3Var.c.setValue(tb3Var.b.b());
                if (nm6Var == e31Var) {
                    return e31Var;
                }
                list2 = list;
                z2 = z;
                ue2Var3 = ue2Var;
                ig4Var = ig4Var3;
                ig4Var2 = ig4Var4;
                mg3Var4 = mg3Var;
                ue2Var2 = ue2Var5;
            } catch (CancellationException e) {
                e = e;
                ue2Var2 = ue2Var5;
                ig4Var = ig4Var3;
                this.d = ig4Var;
                this.b = ue2Var2;
                throw e;
            }
        } else {
            if (i6 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z2 = rg4Var.t;
            int i7 = rg4Var.s;
            int i8 = rg4Var.r;
            ig4Var2 = rg4Var.q;
            ue2Var2 = rg4Var.p;
            ig4Var = rg4Var.o;
            ue2Var3 = rg4Var.n;
            mg3 mg3Var5 = rg4Var.m;
            mg3Var4 = rg4Var.l;
            list2 = rg4Var.k;
            try {
                et2.M(obj);
                i4 = i7;
                i3 = i8;
                mg3Var3 = mg3Var5;
            } catch (CancellationException e2) {
                e = e2;
                this.d = ig4Var;
                this.b = ue2Var2;
                throw e;
            }
        }
        if (Build.ID != null && Log.isLoggable("Paging", 3)) {
            StringBuilder sb = new StringBuilder("Presenting data (\n                            |   first item: ");
            xf6 xf6Var = (xf6) is0.F0(list2);
            sb.append((xf6Var == null || (list4 = xf6Var.b) == null) ? null : is0.F0(list4));
            sb.append("\n                            |   last item: ");
            xf6 xf6Var2 = (xf6) is0.O0(list2);
            sb.append((xf6Var2 == null || (list3 = xf6Var2.b) == null) ? null : is0.O0(list3));
            sb.append("\n                            |   placeholdersBefore: ");
            sb.append(i3);
            sb.append("\n                            |   placeholdersAfter: ");
            sb.append(i4);
            sb.append("\n                            |   hintReceiver: ");
            sb.append(ue2Var3);
            sb.append("\n                            |   sourceLoadStates: ");
            sb.append(mg3Var4);
            sb.append("\n                        ");
            String string = sb.toString();
            if (mg3Var3 != null) {
                string = string + "|   mediatorLoadStates: " + mg3Var3 + '\n';
            }
            Log.d("Paging", k06.O(string.concat("|)")), null);
        }
        if (z2) {
            oz5 oz5Var = this.e;
            mg3Var4.getClass();
            oz5Var.J(mg3Var4, mg3Var3);
        }
        if (ig4Var2.e() == 0 && (ue2Var4 = this.b) != null) {
            int i9 = ig4Var2.b / 2;
            ue2Var4.d(new et6(i9, i9, ig4Var2.c(), ig4Var2.d()));
        }
        return nm6Var;
    }

    public final nq2 b() {
        ig4 ig4Var = this.d;
        int i = ig4Var.c;
        int i2 = ig4Var.d;
        ArrayList arrayList = ig4Var.a;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ns0.s0(arrayList2, ((xf6) it.next()).b);
        }
        return new nq2(arrayList2, i, i2);
    }
}
