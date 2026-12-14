package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class uk3 extends tk3 implements Iterator, az2 {
    public final /* synthetic */ byte o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uk3(vk3 vk3Var, byte b) {
        super(vk3Var);
        this.o = b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.o) {
            case 0:
                b();
                int i = this.k;
                vk3 vk3Var = (vk3) this.n;
                if (i >= vk3Var.p) {
                    zu3.r();
                    return null;
                }
                this.k = i + 1;
                this.l = i;
                Object obj = vk3Var.k[i];
                c();
                return obj;
            default:
                b();
                int i2 = this.k;
                vk3 vk3Var2 = (vk3) this.n;
                if (i2 >= vk3Var2.p) {
                    zu3.r();
                    return null;
                }
                this.k = i2 + 1;
                this.l = i2;
                Object[] objArr = vk3Var2.l;
                objArr.getClass();
                Object obj2 = objArr[this.l];
                c();
                return obj2;
        }
    }
}
