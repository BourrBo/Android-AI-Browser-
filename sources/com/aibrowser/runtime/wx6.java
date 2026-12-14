package com.aibrowser.runtime;

import com.google.android.gms.common.api.Status;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wx6 implements zj5, h44 {
    public Object k;
    public Object l;

    public /* synthetic */ wx6(Object obj, Object obj2) {
        this.l = obj;
        this.k = obj2;
    }

    @Override // com.aibrowser.runtime.h44
    public void a(pt8 pt8Var) {
        ((Map) ((wx6) this.l).l).remove((l56) this.k);
    }

    @Override // com.aibrowser.runtime.zj5
    public int b(int i) {
        CharSequence charSequence = (CharSequence) this.k;
        do {
            i = ((uq) this.l).u(i);
            if (i == -1 || i == charSequence.length()) {
                return -1;
            }
        } while (Character.isWhitespace(charSequence.charAt(i)));
        return i;
    }

    public void c(boolean z, Status status) {
        HashMap map;
        HashMap map2;
        synchronized (((Map) this.k)) {
            map = new HashMap((Map) this.k);
        }
        synchronized (((Map) this.l)) {
            map2 = new HashMap((Map) this.l);
        }
        for (Map.Entry entry : map.entrySet()) {
            if (z || ((Boolean) entry.getValue()).booleanValue()) {
                entry.getKey().getClass();
                zu3.c();
                return;
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (z || ((Boolean) entry2.getValue()).booleanValue()) {
                ((l56) entry2.getKey()).a(new po(status));
            }
        }
    }

    @Override // com.aibrowser.runtime.zj5
    public int f(int i) {
        do {
            i = ((uq) this.l).w(i);
            if (i == -1 || i == 0) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.k).charAt(i - 1)));
        return i;
    }

    @Override // com.aibrowser.runtime.zj5
    public int h(int i) {
        do {
            i = ((uq) this.l).w(i);
            if (i == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.k).charAt(i)));
        return i;
    }

    @Override // com.aibrowser.runtime.zj5
    public int i(int i) {
        do {
            i = ((uq) this.l).u(i);
            if (i == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.k).charAt(i - 1)));
        return i;
    }

    public wx6(CharSequence charSequence, uq uqVar) {
        this.k = charSequence;
        this.l = uqVar;
    }
}
