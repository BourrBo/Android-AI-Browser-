package com.aibrowser.runtime;

import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qb2 extends rb2 {
    public final ArrayList b;
    public final HashMap c;
    public final fc2 d;
    public boolean e;
    public boolean f;
    public int g;
    public int h;

    public qb2(y36 y36Var, fc2 fc2Var) {
        short s;
        super((short) -1);
        this.b = new ArrayList();
        this.c = new HashMap();
        this.e = false;
        this.f = false;
        this.g = -1;
        this.h = -1;
        this.d = fc2Var;
        do {
            pb2 pb2Var = new pb2(y36Var);
            this.b.add(pb2Var);
            s = pb2Var.c;
        } while ((s & 32) != 0);
        if ((s & 256) != 0) {
            int iJ = y36Var.J();
            int[] iArr = new int[iJ];
            for (int i = 0; i < iJ; i++) {
                iArr[i] = y36Var.read();
            }
        }
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            try {
                int i2 = ((pb2) it.next()).d;
                ub2 ub2VarB = this.d.b(i2);
                if (ub2VarB != null) {
                    this.c.put(Integer.valueOf(i2), ub2VarB.c);
                }
            } catch (IOException e) {
                Log.e("PdfBox-Android", e.getMessage(), e);
            }
        }
    }

    @Override // com.aibrowser.runtime.rb2
    public final int a() {
        if (!this.f) {
            Log.e("PdfBox-Android", "getContourCount called on unresolved GlyfCompositeDescript");
        }
        int i = this.h;
        if (i >= 0) {
            return i;
        }
        pb2 pb2Var = (pb2) ps4.e(1, this.b);
        rb2 rb2Var = (rb2) this.c.get(Integer.valueOf(pb2Var.d));
        if (rb2Var != null) {
            int iA = rb2Var.a() + pb2Var.b;
            this.h = iA;
            return iA;
        }
        Log.e("PdfBox-Android", "missing glyph description for index " + pb2Var.d);
        this.h = 0;
        return 0;
    }

    @Override // com.aibrowser.runtime.rb2
    public final int b(int i) {
        HashMap map;
        pb2 pb2Var;
        Iterator it = this.b.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            map = this.c;
            if (!zHasNext) {
                pb2Var = null;
                break;
            }
            pb2Var = (pb2) it.next();
            rb2 rb2Var = (rb2) map.get(Integer.valueOf(pb2Var.d));
            int i2 = pb2Var.b;
            if (i2 <= i && rb2Var != null && i < rb2Var.a() + i2) {
                break;
            }
        }
        if (pb2Var != null) {
            return ((rb2) map.get(Integer.valueOf(pb2Var.d))).b(i - pb2Var.b) + pb2Var.a;
        }
        return 0;
    }

    @Override // com.aibrowser.runtime.rb2
    public final byte c(int i) {
        pb2 pb2VarI = i(i);
        if (pb2VarI == null) {
            return (byte) 0;
        }
        return ((rb2) this.c.get(Integer.valueOf(pb2VarI.d))).c(i - pb2VarI.a);
    }

    @Override // com.aibrowser.runtime.rb2
    public final int d() {
        if (!this.f) {
            Log.e("PdfBox-Android", "getPointCount called on unresolved GlyfCompositeDescript");
        }
        int i = this.g;
        if (i >= 0) {
            return i;
        }
        pb2 pb2Var = (pb2) ps4.e(1, this.b);
        rb2 rb2Var = (rb2) this.c.get(Integer.valueOf(pb2Var.d));
        if (rb2Var != null) {
            int iD = rb2Var.d() + pb2Var.a;
            this.g = iD;
            return iD;
        }
        Log.e("PdfBox-Android", "GlyphDescription for index " + pb2Var.d + " is null, returning 0");
        this.g = 0;
        return 0;
    }

    @Override // com.aibrowser.runtime.rb2
    public final short e(int i) {
        pb2 pb2VarI = i(i);
        if (pb2VarI == null) {
            return (short) 0;
        }
        rb2 rb2Var = (rb2) this.c.get(Integer.valueOf(pb2VarI.d));
        int i2 = i - pb2VarI.a;
        short sE = rb2Var.e(i2);
        short sF = rb2Var.f(i2);
        return (short) (Math.round((float) ((((double) sF) * pb2VarI.h) + (((double) sE) * pb2VarI.e))) + pb2VarI.i);
    }

    @Override // com.aibrowser.runtime.rb2
    public final short f(int i) {
        pb2 pb2VarI = i(i);
        if (pb2VarI == null) {
            return (short) 0;
        }
        rb2 rb2Var = (rb2) this.c.get(Integer.valueOf(pb2VarI.d));
        int i2 = i - pb2VarI.a;
        short sE = rb2Var.e(i2);
        short sF = rb2Var.f(i2);
        return (short) (Math.round((float) ((((double) sF) * pb2VarI.f) + (((double) sE) * pb2VarI.g))) + pb2VarI.j);
    }

    @Override // com.aibrowser.runtime.rb2
    public final void h() {
        if (this.f) {
            return;
        }
        if (this.e) {
            Log.e("PdfBox-Android", "Circular reference in GlyfCompositeDesc");
            return;
        }
        this.e = true;
        int iD = 0;
        int iA = 0;
        for (pb2 pb2Var : this.b) {
            pb2Var.a = iD;
            pb2Var.b = iA;
            rb2 rb2Var = (rb2) this.c.get(Integer.valueOf(pb2Var.d));
            if (rb2Var != null) {
                rb2Var.h();
                iD += rb2Var.d();
                iA += rb2Var.a();
            }
        }
        this.f = true;
        this.e = false;
    }

    public final pb2 i(int i) {
        for (pb2 pb2Var : this.b) {
            rb2 rb2Var = (rb2) this.c.get(Integer.valueOf(pb2Var.d));
            int i2 = pb2Var.a;
            if (i2 <= i && rb2Var != null && i < rb2Var.d() + i2) {
                return pb2Var;
            }
        }
        return null;
    }
}
