package com.aibrowser.runtime;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class eg0 {
    public final boolean a;
    public final HashMap b = new HashMap(250);
    public final HashMap c = new HashMap(250);
    public final HashMap d = new HashMap(250);
    public final HashMap e = new HashMap();
    public final HashMap f = new HashMap(250);

    public eg0(boolean z) {
        this.a = z;
    }

    public final void a(int i, int i2) {
        if (!this.a) {
            lw.r("Not a CIDFont");
            return;
        }
        this.b.put(Integer.valueOf(i2), Integer.valueOf(i));
        this.e.put(Integer.valueOf(i), Integer.valueOf(i2));
    }

    public final void b(int i, String str, int i2) {
        if (this.a) {
            lw.r("Not a Type 1-equivalent font");
            return;
        }
        this.b.put(Integer.valueOf(i2), Integer.valueOf(i));
        this.c.put(Integer.valueOf(i), Integer.valueOf(i2));
        this.d.put(str, Integer.valueOf(i2));
        this.f.put(Integer.valueOf(i), str);
    }

    public int c(int i) {
        if (!this.a) {
            lw.r("Not a CIDFont");
            return 0;
        }
        Integer num = (Integer) this.b.get(Integer.valueOf(i));
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public final int d(int i) {
        if (this.a) {
            lw.r("Not a Type 1-equivalent font");
            return 0;
        }
        Integer num = (Integer) this.b.get(Integer.valueOf(i));
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public final int e(int i) {
        if (this.a) {
            lw.r("Not a Type 1-equivalent font");
            return 0;
        }
        Integer num = (Integer) this.c.get(Integer.valueOf(i));
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
