package com.aibrowser.runtime;

import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fi1 {
    public final String a;
    public final long[] b = new long[2];
    public final ArrayList c = new ArrayList(2);
    public final ArrayList d = new ArrayList(2);
    public boolean e;
    public boolean f;
    public ld1 g;
    public int h;
    public final /* synthetic */ mi1 i;

    public fi1(mi1 mi1Var, String str) {
        this.i = mi1Var;
        this.a = str;
        StringBuilder sb = new StringBuilder(str);
        sb.append('.');
        int length = sb.length();
        for (int i = 0; i < 2; i++) {
            sb.append(i);
            this.c.add(this.i.k.e(sb.toString()));
            sb.append(".tmp");
            this.d.add(this.i.k.e(sb.toString()));
            sb.setLength(length);
        }
    }

    public final hi1 a() {
        if (!this.e || this.g != null || this.f) {
            return null;
        }
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            mi1 mi1Var = this.i;
            if (i >= size) {
                this.h++;
                return new hi1(mi1Var, this);
            }
            if (!mi1Var.A.w((pj4) arrayList.get(i))) {
                try {
                    mi1Var.D(this);
                } catch (IOException unused) {
                }
                return null;
            }
            i++;
        }
    }
}
