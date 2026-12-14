package com.aibrowser.runtime;

import android.graphics.Paint;
import java.util.ArrayList;
import java.util.IdentityHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class lb4 implements Cloneable {
    public th0 A;
    public boolean k;
    public ArrayList l;
    public IdentityHashMap m;
    public sl3 n;
    public w94 o;
    public w94 p;
    public x94 q;
    public x94 r;
    public sd4 s;
    public float t;
    public Paint.Cap u;
    public Paint.Join v;
    public float w;
    public ub4 x;
    public j94 y;
    public double z;

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final lb4 clone() {
        try {
            lb4 lb4Var = (lb4) super.clone();
            lb4Var.s = this.s.clone();
            lb4Var.n = this.n.clone();
            lb4Var.o = this.o;
            lb4Var.p = this.p;
            lb4Var.x = this.x;
            lb4Var.l = this.l;
            lb4Var.m = this.m;
            lb4Var.k = false;
            return lb4Var;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }
}
