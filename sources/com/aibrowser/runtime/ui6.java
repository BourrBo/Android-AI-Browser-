package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ui6 implements Iterable, az2 {
    public static final d14 l = new d14((byte) 24);
    public static final ui6 m = new ui6(lq1.k);
    public final bx k;

    public ui6(List list) {
        this.k = eq1.k;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zn znVar = (zn) it.next();
            znVar.getClass();
            String strQ = f35.a.b(zn.class).q();
            strQ.getClass();
            int iM0 = l.M0(strQ);
            int iA = this.k.a();
            if (iA != 0) {
                if (iA == 1) {
                    bx bxVar = this.k;
                    try {
                        bxVar.getClass();
                        z44 z44Var = (z44) bxVar;
                        int i = z44Var.l;
                        if (i == iM0) {
                            this.k = new z44(iM0, znVar);
                        } else {
                            ex exVar = new ex();
                            exVar.k = new Object[20];
                            exVar.l = 0;
                            exVar.b(i, z44Var.k);
                            this.k = exVar;
                        }
                    } catch (ClassCastException e) {
                        throw new IllegalStateException(a(bxVar, 1, "OneElementArrayMap"), e);
                    }
                }
                this.k.b(iM0, znVar);
            } else {
                bx bxVar2 = this.k;
                if (!(bxVar2 instanceof eq1)) {
                    lw.r(a(bxVar2, 0, "EmptyArrayMap"));
                    throw null;
                }
                this.k = new z44(iM0, znVar);
            }
        }
    }

    public static String a(bx bxVar, int i, String str) {
        StringBuilder sb = new StringBuilder("Race condition happened, the size of ArrayMap is " + i + " but it isn't an `" + str + '`');
        sb.append('\n');
        StringBuilder sb2 = new StringBuilder("Type: ");
        sb2.append(bxVar.getClass());
        sb.append(sb2.toString());
        sb.append('\n');
        StringBuilder sb3 = new StringBuilder();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) l.l;
        sb3.append("[\n");
        ArrayList arrayList = new ArrayList(js0.p0(bxVar, 10));
        int i2 = 0;
        for (Object obj : bxVar) {
            int i3 = i2 + 1;
            Object obj2 = null;
            if (i2 < 0) {
                qp2.l0();
                throw null;
            }
            for (Object obj3 : concurrentHashMap.entrySet()) {
                if (((Number) ((Map.Entry) obj3).getValue()).intValue() == i2) {
                    obj2 = obj3;
                    break;
                }
            }
            sb3.append("  " + ((Map.Entry) obj2) + '[' + i2 + "]: " + obj);
            sb3.append('\n');
            arrayList.add(sb3);
            i2 = i3;
        }
        sb3.append("]");
        sb3.append('\n');
        sb.append("Content: ".concat(sb3.toString()));
        sb.append('\n');
        return sb.toString();
    }

    public final boolean isEmpty() {
        return this.k.a() == 0;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.k.iterator();
    }
}
