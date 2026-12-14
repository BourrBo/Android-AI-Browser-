package com.aibrowser.runtime;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tk3 {
    public int k;
    public int l;
    public int m;
    public Object n;

    public tk3(vk3 vk3Var) {
        this.n = vk3Var;
        this.l = -1;
        this.m = vk3Var.r;
        c();
    }

    public int a(int i) {
        if (i < this.m) {
            return ((ByteBuffer) this.n).getShort(this.l + i);
        }
        return 0;
    }

    public void b() {
        if (((vk3) this.n).r == this.m) {
            return;
        }
        lw.c();
    }

    public void c() {
        while (true) {
            int i = this.k;
            vk3 vk3Var = (vk3) this.n;
            if (i >= vk3Var.p || vk3Var.m[i] >= 0) {
                return;
            } else {
                this.k = i + 1;
            }
        }
    }

    public boolean hasNext() {
        return this.k < ((vk3) this.n).p;
    }

    public void remove() {
        vk3 vk3Var = (vk3) this.n;
        b();
        if (this.l == -1) {
            lw.r("Call next() before removing element from the iterator.");
            return;
        }
        vk3Var.c();
        vk3Var.k(this.l);
        this.l = -1;
        this.m = vk3Var.r;
    }

    public tk3() {
        if (ce5.k == null) {
            ce5.k = new ce5();
        }
    }
}
