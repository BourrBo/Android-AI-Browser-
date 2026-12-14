package com.aibrowser.runtime;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class fi4 extends cz5 implements Parcelable, wv5, uy5, ku3 {
    public static final Parcelable.Creator<fi4> CREATOR = new sa1((byte) 3);
    public vv5 l;

    public fi4(long j) {
        jv5 jv5VarH = sv5.h();
        vv5 vv5Var = new vv5(jv5VarH.g(), j);
        if (!(jv5VarH instanceof lb2)) {
            vv5Var.b = new vv5(1L, j);
        }
        this.l = vv5Var;
    }

    @Override // com.aibrowser.runtime.bz5
    public final dz5 a() {
        return this.l;
    }

    @Override // com.aibrowser.runtime.bz5
    public final void b(dz5 dz5Var) {
        this.l = (vv5) dz5Var;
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
        if (((vv5) dz5Var2).c == ((vv5) dz5Var3).c) {
            return dz5Var2;
        }
        return null;
    }

    public final long g() {
        return ((vv5) sv5.s(this.l, this)).c;
    }

    @Override // com.aibrowser.runtime.uy5
    public final Object getValue() {
        return Long.valueOf(g());
    }

    public final void h(long j) {
        jv5 jv5VarH;
        vv5 vv5Var = (vv5) sv5.f(this.l);
        if (vv5Var.c != j) {
            vv5 vv5Var2 = this.l;
            synchronized (sv5.c) {
                jv5VarH = sv5.h();
                ((vv5) sv5.n(vv5Var2, this, jv5VarH, vv5Var)).c = j;
            }
            sv5.l(jv5VarH, this);
        }
    }

    @Override // com.aibrowser.runtime.ku3
    public final void setValue(Object obj) {
        h(((Number) obj).longValue());
    }

    public final String toString() {
        return "MutableLongState(value=" + ((vv5) sv5.f(this.l)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(g());
    }
}
