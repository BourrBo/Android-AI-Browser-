package com.aibrowser.runtime;

import android.view.MenuInflater;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class p4 {
    public final /* synthetic */ byte k = 0;
    public boolean l;
    public Object m;

    public p4(String str, boolean z) {
        this.m = str;
        this.l = z;
    }

    public Integer a(p4 p4Var) {
        p4Var.getClass();
        vk3 vk3Var = pt6.a;
        if (this == p4Var) {
            return 0;
        }
        vk3 vk3Var2 = pt6.a;
        Integer num = (Integer) vk3Var2.get(this);
        Integer num2 = (Integer) vk3Var2.get(p4Var);
        if (num == null || num2 == null || num.equals(num2)) {
            return null;
        }
        return Integer.valueOf(num.intValue() - num2.intValue());
    }

    public abstract void b();

    public abstract View c();

    public String d() {
        return (String) this.m;
    }

    public abstract gn3 e();

    public abstract MenuInflater f();

    public abstract CharSequence g();

    public abstract CharSequence h();

    public abstract void j();

    public abstract boolean k();

    public abstract void m(View view);

    public abstract void n(int i);

    public abstract void o(CharSequence charSequence);

    public abstract void p(int i);

    public abstract void q(CharSequence charSequence);

    public abstract void r(boolean z);

    public String toString() {
        switch (this.k) {
            case 1:
                return d();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ p4() {
    }

    public p4 l() {
        return this;
    }
}
