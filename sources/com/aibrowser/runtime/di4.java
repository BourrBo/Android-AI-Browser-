package com.aibrowser.runtime;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class di4 extends cz5 implements Parcelable, wv5, ku3, uy5 {
    public static final Parcelable.Creator<di4> CREATOR = new sa1((byte) 1);
    public tv5 l;

    public di4(float f) {
        jv5 jv5VarH = sv5.h();
        tv5 tv5Var = new tv5(f, jv5VarH.g());
        if (!(jv5VarH instanceof lb2)) {
            tv5Var.b = new tv5(f, 1L);
        }
        this.l = tv5Var;
    }

    @Override // com.aibrowser.runtime.bz5
    public final dz5 a() {
        return this.l;
    }

    @Override // com.aibrowser.runtime.bz5
    public final void b(dz5 dz5Var) {
        this.l = (tv5) dz5Var;
    }

    @Override // com.aibrowser.runtime.wv5
    public final yv5 c() {
        return hq3.q;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.aibrowser.runtime.bz5
    public final dz5 e(dz5 dz5Var, dz5 dz5Var2, dz5 dz5Var3) {
        if (((tv5) dz5Var2).c == ((tv5) dz5Var3).c) {
            return dz5Var2;
        }
        return null;
    }

    public final float g() {
        return ((tv5) sv5.s(this.l, this)).c;
    }

    @Override // com.aibrowser.runtime.uy5
    public Object getValue() {
        return Float.valueOf(g());
    }

    public final void h(float f) {
        jv5 jv5VarH;
        tv5 tv5Var = (tv5) sv5.f(this.l);
        if (tv5Var.c == f) {
            return;
        }
        tv5 tv5Var2 = this.l;
        synchronized (sv5.c) {
            jv5VarH = sv5.h();
            ((tv5) sv5.n(tv5Var2, this, jv5VarH, tv5Var)).c = f;
        }
        sv5.l(jv5VarH, this);
    }

    @Override // com.aibrowser.runtime.ku3
    public void setValue(Object obj) {
        h(((Number) obj).floatValue());
    }

    public final String toString() {
        return "MutableFloatState(value=" + ((tv5) sv5.f(this.l)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(g());
    }
}
