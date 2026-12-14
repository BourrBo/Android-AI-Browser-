package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class r42 {
    public String a;
    public String b;
    public y60 c;
    public String d;
    public String e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float k;
    public final ArrayList j = new ArrayList();
    public ArrayList l = new ArrayList();
    public HashMap m = new HashMap();

    public r42() {
        new ArrayList();
        new ArrayList();
        new ArrayList();
        new ArrayList();
        new ArrayList();
    }

    public final float a() {
        Iterator it = this.l.iterator();
        float f = 0.0f;
        float f2 = 0.0f;
        while (it.hasNext()) {
            float f3 = ((zn0) it.next()).b;
            if (f3 > 0.0f) {
                f += f3;
                f2 += 1.0f;
            }
        }
        if (f > 0.0f) {
            return f / f2;
        }
        return 0.0f;
    }
}
