package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xf1 {
    public final wf1 a;
    public final ev3 b;
    public final f91 c;
    public final ri1 d;
    public final cr6 e;
    public final y30 f;
    public final jg1 g;
    public final zz h;
    public final pm3 i;

    public xf1(wf1 wf1Var, ev3 ev3Var, f91 f91Var, ri1 ri1Var, cr6 cr6Var, y30 y30Var, jg1 jg1Var, zz zzVar, List list) {
        ev3Var.getClass();
        f91Var.getClass();
        cr6Var.getClass();
        y30Var.getClass();
        list.getClass();
        this.a = wf1Var;
        this.b = ev3Var;
        this.c = f91Var;
        this.d = ri1Var;
        this.e = cr6Var;
        this.f = y30Var;
        this.g = jg1Var;
        this.h = new zz(this, zzVar, list, "Deserializer for \"" + f91Var.getName() + '\"', jg1Var != null ? jg1Var.m() : "[container not found]");
        this.i = new pm3(this);
    }

    public final xf1 a(f91 f91Var, List list, ev3 ev3Var, ri1 ri1Var, cr6 cr6Var, y30 y30Var) {
        list.getClass();
        ev3Var.getClass();
        cr6Var.getClass();
        y30Var.getClass();
        int i = y30Var.b;
        if ((i != 1 || y30Var.c < 4) && i <= 1) {
            cr6Var = this.e;
        }
        return new xf1(this.a, ev3Var, f91Var, ri1Var, cr6Var, y30Var, this.g, this.h, list);
    }
}
