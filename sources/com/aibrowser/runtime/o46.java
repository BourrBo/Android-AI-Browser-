package com.aibrowser.runtime;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class o46 extends x26 implements s82 {
    public /* synthetic */ vc0 k;
    public /* synthetic */ List l;
    public /* synthetic */ String m;
    public /* synthetic */ c46 n;
    public /* synthetic */ boolean o;
    public final /* synthetic */ r46 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o46(r46 r46Var, g11 g11Var) {
        super(6, g11Var);
        this.p = r46Var;
    }

    @Override // com.aibrowser.runtime.s82
    public final Object O(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Serializable serializable) {
        boolean zBooleanValue = ((Boolean) obj5).booleanValue();
        o46 o46Var = new o46(this.p, (g11) serializable);
        o46Var.k = (vc0) obj;
        o46Var.l = (List) obj2;
        o46Var.m = (String) obj3;
        o46Var.n = (c46) obj4;
        o46Var.o = zBooleanValue;
        return o46Var.invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        Object next;
        String str;
        Object next2;
        vc0 vc0Var = this.k;
        List list = this.l;
        String str2 = this.m;
        c46 c46Var = this.n;
        boolean z = this.o;
        et2.M(obj);
        List list2 = vc0Var.a;
        ArrayList arrayListT0 = is0.T0(list2, list);
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!qp2.o(((wc0) next).a, str2));
        wc0 wc0Var = (wc0) next;
        if (wc0Var == null) {
            Iterator it2 = list2.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!qp2.o(((wc0) next2).a, vc0Var.c));
            wc0Var = (wc0) next2;
            if (wc0Var == null) {
                wc0Var = (wc0) is0.F0(list2);
            }
        }
        wc0 wc0Var2 = wc0Var;
        String str3 = wc0Var2 != null ? wc0Var2.a : null;
        List list3 = vc0Var.b;
        List list4 = vc0Var.d;
        list3.getClass();
        list4.getClass();
        vc0 vc0Var2 = new vc0(arrayListT0, list3, str3, list4);
        String str4 = c46Var.a;
        if (str4 != null) {
            str = str4;
        } else {
            String str5 = wc0Var2 != null ? wc0Var2.b : null;
            if (str5 == null) {
                str4 = "";
                str = str4;
            } else {
                str = str5;
            }
        }
        boolean z2 = (!z || wc0Var2 == null || wc0Var2.g) ? false : true;
        boolean z3 = c46Var.b;
        ((wj2) this.p.c.l).getClass();
        return new m46(vc0Var2, wc0Var2, str, z2, z3, ru6.b("MULTI_PROFILE"), c46Var.c, c46Var.d, c46Var.e, c46Var.f, c46Var.g, c46Var.h, 6144);
    }
}
