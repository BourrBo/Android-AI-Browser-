package com.aibrowser.runtime;

import android.content.Context;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class es4 {
    public final String a;
    public final k82 b;
    public final d31 c;
    public final Object d = new Object();
    public volatile d45 e;

    public es4(String str, k82 k82Var, d31 d31Var) {
        this.a = str;
        this.b = k82Var;
        this.c = d31Var;
    }

    public final Object a(yz2 yz2Var, Object obj) {
        d45 d45Var;
        Context context = (Context) obj;
        yz2Var.getClass();
        d45 d45Var2 = this.e;
        if (d45Var2 != null) {
            return d45Var2;
        }
        synchronized (this.d) {
            try {
                if (this.e == null) {
                    Context applicationContext = context.getApplicationContext();
                    k82 k82Var = this.b;
                    applicationContext.getClass();
                    List list = (List) k82Var.A(applicationContext);
                    d31 d31Var = this.c;
                    bl blVar = new bl(applicationContext, this, (byte) 12);
                    list.getClass();
                    this.e = new d45(new d45(new o61(new oy1(new ai(blVar, (byte) 24)), qp2.V(new gn0((byte) 1, null, list)), new hq3((byte) 15), d31Var), (byte) 24), (byte) 24);
                }
                d45Var = this.e;
                d45Var.getClass();
            } catch (Throwable th) {
                throw th;
            }
        }
        return d45Var;
    }
}
