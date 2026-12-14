package com.aibrowser.runtime;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class s7 extends bh4 {
    public final u95 b;
    public final eh0 c;
    public final ux1 d;

    public s7(u95 u95Var, eh0 eh0Var, ux1 ux1Var) {
        u95Var.getClass();
        this.b = u95Var;
        this.c = eh0Var;
        this.d = ux1Var;
    }

    @Override // com.aibrowser.runtime.bh4
    public final Integer a(ch4 ch4Var) {
        zg4 zg4Var;
        int iIntValue;
        ch4Var.getClass();
        Integer num = ch4Var.b;
        if (num != null) {
            int iIntValue2 = num.intValue();
            List list = ch4Var.a;
            if (!list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        zg4Var = null;
                        break;
                    }
                    if (!((zg4) it.next()).k.isEmpty()) {
                        int size = iIntValue2 - ch4Var.d;
                        int i = 0;
                        while (i < list.size() - 1 && size > ((zg4) list.get(i)).k.size() - 1) {
                            size -= ((zg4) list.get(i)).k.size();
                            i++;
                        }
                        if (size >= 0) {
                            zg4Var = (zg4) list.get(i);
                            break;
                        }
                        zg4Var = (zg4) is0.D0(list);
                        break;
                    }
                }
            } else {
                zg4Var = null;
                break;
            }
            if (zg4Var != null) {
                Integer num2 = (Integer) zg4Var.l;
                if (num2 != null) {
                    iIntValue = num2.intValue() + 1;
                } else {
                    Integer num3 = (Integer) zg4Var.m;
                    if (num3 != null) {
                        iIntValue = num3.intValue() - 1;
                    }
                }
                return Integer.valueOf(iIntValue);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.aibrowser.runtime.bh4
    public final Object c(wg4 wg4Var, h11 h11Var) {
        o7 o7Var;
        int i;
        if (h11Var instanceof o7) {
            o7Var = (o7) h11Var;
            int i2 = o7Var.n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                o7Var.n = i2 - Integer.MIN_VALUE;
            } else {
                o7Var = new o7(this, h11Var);
            }
        } else {
            o7Var = new o7(this, h11Var);
        }
        Object objE = o7Var.l;
        int i3 = o7Var.n;
        try {
            if (i3 == 0) {
                et2.M(objE);
                Integer num = (Integer) wg4Var.a();
                int iIntValue = num != null ? num.intValue() : 1;
                o7Var.k = iIntValue;
                o7Var.n = 1;
                objE = qp2.E(new r7(this, iIntValue, null), o7Var);
                e31 e31Var = e31.k;
                if (objE == e31Var) {
                    return e31Var;
                }
                i = iIntValue;
            } else {
                if (i3 != 1) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = o7Var.k;
                et2.M(objE);
            }
            vx1 vx1Var = (vx1) objE;
            ArrayList arrayList = vx1Var.a;
            Integer num2 = new Integer(i - 1);
            return new zg4(arrayList, num2.intValue() >= 1 ? num2 : null, vx1Var.b ? new Integer(i + 1) : null, Integer.MIN_VALUE, Integer.MIN_VALUE);
        } catch (IOException e) {
            return new xg4(e);
        }
    }
}
