package com.aibrowser.runtime;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ei1 {
    public final String a;
    public final long[] b;
    public final ArrayList c;
    public final ArrayList d;
    public boolean e;
    public boolean f;
    public ld1 g;
    public int h;
    public long i;
    public final /* synthetic */ li1 j;

    public ei1(li1 li1Var, String str) {
        str.getClass();
        this.j = li1Var;
        this.a = str;
        li1Var.getClass();
        this.b = new long[2];
        this.c = new ArrayList();
        this.d = new ArrayList();
        StringBuilder sb = new StringBuilder(str);
        sb.append('.');
        int length = sb.length();
        for (int i = 0; i < 2; i++) {
            sb.append(i);
            this.c.add(this.j.k.e(sb.toString()));
            sb.append(".tmp");
            this.d.add(this.j.k.e(sb.toString()));
            sb.setLength(length);
        }
    }

    public final gi1 a() {
        TimeZone timeZone = mz6.a;
        if (!this.e) {
            return null;
        }
        li1 li1Var = this.j;
        if (!li1Var.v && (this.g != null || this.f)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        long[] jArr = (long[]) this.b.clone();
        for (int i = 0; i < 2; i++) {
            try {
                ow5 ow5VarL = li1Var.l.L((pj4) this.c.get(i));
                if (!li1Var.v) {
                    this.h++;
                    ow5VarL = new di1(ow5VarL, li1Var, this);
                }
                arrayList.add(ow5VarL);
            } catch (FileNotFoundException unused) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    kz6.c((ow5) it.next());
                }
                try {
                    li1Var.H(this);
                    return null;
                } catch (IOException unused2) {
                    return null;
                }
            }
        }
        return new gi1(this.j, this.a, this.i, arrayList, jArr);
    }
}
