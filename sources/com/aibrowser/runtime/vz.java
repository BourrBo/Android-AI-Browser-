package com.aibrowser.runtime;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vz extends k31 {
    public final Context a;
    public final jr0 b;
    public final jr0 c;
    public final String d;

    public vz(Context context, jr0 jr0Var, jr0 jr0Var2, String str) {
        if (context == null) {
            zu3.f("Null applicationContext");
            throw null;
        }
        this.a = context;
        if (jr0Var == null) {
            zu3.f("Null wallClock");
            throw null;
        }
        this.b = jr0Var;
        if (jr0Var2 == null) {
            zu3.f("Null monotonicClock");
            throw null;
        }
        this.c = jr0Var2;
        if (str != null) {
            this.d = str;
        } else {
            zu3.f("Null backendName");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k31) {
            vz vzVar = (vz) ((k31) obj);
            if (this.a.equals(vzVar.a) && this.b.equals(vzVar.b) && this.c.equals(vzVar.c) && this.d.equals(vzVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() ^ ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreationContext{applicationContext=");
        sb.append(this.a);
        sb.append(", wallClock=");
        sb.append(this.b);
        sb.append(", monotonicClock=");
        sb.append(this.c);
        sb.append(", backendName=");
        return ps4.n(sb, this.d, "}");
    }
}
