package com.aibrowser.runtime;

import android.database.SQLException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lt implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ Object m;

    public /* synthetic */ lt(Object obj, boolean z, byte b) {
        this.k = b;
        this.m = obj;
        this.l = z;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        boolean z = this.l;
        Object obj = this.m;
        switch (b) {
            case 0:
                o32 o32Var = (o32) obj;
                if (z) {
                    o32.a(o32Var);
                }
                return Boolean.valueOf(z);
            case 1:
                hu3 hu3Var = (hu3) obj;
                if (z) {
                    hu3Var.B(nm6Var);
                }
                return nm6Var;
            case 2:
                ((k82) obj).A(Boolean.valueOf(!z));
                return nm6Var;
            default:
                ty0 ty0Var = (ty0) obj;
                String str = z ? "reader" : "writer";
                StringBuilder sb = new StringBuilder();
                sb.append("Timed out attempting to acquire a " + str + " connection.");
                sb.append("\n\nWriter pool:\n");
                ty0Var.l.d(sb);
                sb.append("Reader pool:");
                sb.append('\n');
                ty0Var.k.d(sb);
                try {
                    ir7.i(5, sb.toString());
                    throw null;
                } catch (SQLException e) {
                    e.printStackTrace();
                    return nm6Var;
                }
        }
    }

    public /* synthetic */ lt(boolean z, Object obj, byte b) {
        this.k = b;
        this.l = z;
        this.m = obj;
    }
}
