package com.aibrowser.runtime;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ei4 extends cz5 implements Parcelable, wv5, uy5, ku3 {
    public static final Parcelable.Creator<ei4> CREATOR = new sa1((byte) 2);
    public uv5 l;

    public ei4(int i) {
        jv5 jv5VarH = sv5.h();
        uv5 uv5Var = new uv5(jv5VarH.g(), i);
        if (!(jv5VarH instanceof lb2)) {
            uv5Var.b = new uv5(1L, i);
        }
        this.l = uv5Var;
    }

    @Override // com.aibrowser.runtime.bz5
    public final dz5 a() {
        return this.l;
    }

    @Override // com.aibrowser.runtime.bz5
    public final void b(dz5 dz5Var) {
        this.l = (uv5) dz5Var;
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
        if (((uv5) dz5Var2).c == ((uv5) dz5Var3).c) {
            return dz5Var2;
        }
        return null;
    }

    public final int g() {
        return ((uv5) sv5.s(this.l, this)).c;
    }

    @Override // com.aibrowser.runtime.uy5
    public final Object getValue() {
        return Integer.valueOf(g());
    }

    public final void h(int i) {
        jv5 jv5VarH;
        uv5 uv5Var = (uv5) sv5.f(this.l);
        if (uv5Var.c != i) {
            uv5 uv5Var2 = this.l;
            synchronized (sv5.c) {
                jv5VarH = sv5.h();
                ((uv5) sv5.n(uv5Var2, this, jv5VarH, uv5Var)).c = i;
            }
            sv5.l(jv5VarH, this);
        }
    }

    @Override // com.aibrowser.runtime.ku3
    public final void setValue(Object obj) {
        h(((Number) obj).intValue());
    }

    public final String toString() {
        return ps4.g(((uv5) sv5.f(this.l)).c, hashCode(), "MutableIntState(value=", ")@");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(g());
    }
}
