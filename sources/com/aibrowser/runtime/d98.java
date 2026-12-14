package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d98 {
    /* JADX WARN: Code duplicated, block: B:18:0x0058  */
    public static final ui6 a(ui6 ui6Var, wn wnVar) {
        ui6 ui6VarB0;
        ui6Var.getClass();
        if (ao.a(ui6Var) == wnVar) {
            return ui6Var;
        }
        f14 f14Var = ao.b;
        yz2 yz2Var = ao.a[0];
        f14Var.getClass();
        yz2Var.getClass();
        zn znVar = (zn) ui6Var.k.get(f14Var.l);
        if (znVar != null) {
            if (ui6Var.isEmpty()) {
                ui6VarB0 = ui6Var;
            } else {
                bx bxVar = ui6Var.k;
                ArrayList arrayList = new ArrayList();
                for (Object obj : bxVar) {
                    if (!qp2.o((zn) obj, znVar)) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.size() == ui6Var.k.a()) {
                    ui6VarB0 = ui6Var;
                } else {
                    ui6.l.getClass();
                    ui6VarB0 = d14.B0(arrayList);
                }
            }
            if (ui6VarB0 != null) {
                ui6Var = ui6VarB0;
            }
        }
        if (wnVar.iterator().hasNext() || !wnVar.isEmpty()) {
            zn znVar2 = new zn(wnVar);
            d14 d14Var = ui6.l;
            gy2 gy2VarB = f35.a.b(zn.class);
            d14Var.getClass();
            String strQ = gy2VarB.q();
            strQ.getClass();
            if (ui6Var.k.get(d14Var.M0(strQ)) == null) {
                return ui6Var.isEmpty() ? new ui6(qp2.V(znVar2)) : d14.B0(is0.U0(is0.j1(ui6Var), znVar2));
            }
        }
        return ui6Var;
    }

    public static final ui6 b(wn wnVar) {
        wnVar.getClass();
        if (wnVar.isEmpty()) {
            ui6.l.getClass();
            return ui6.m;
        }
        d14 d14Var = ui6.l;
        List listV = qp2.V(new zn(wnVar));
        d14Var.getClass();
        return d14.B0(listV);
    }

    public static final CharSequence c(CharSequence charSequence) {
        if (charSequence.length() <= 5000) {
            return charSequence;
        }
        return (Character.isHighSurrogate(charSequence.charAt(4999)) && Character.isLowSurrogate(charSequence.charAt(5000))) ? j06.I0(4999, charSequence) : j06.I0(5000, charSequence);
    }
}
