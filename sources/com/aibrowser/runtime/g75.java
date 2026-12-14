package com.aibrowser.runtime;

import android.content.Context;
import android.view.ViewGroup;
import com.google.ai.edge.litertlm.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class g75 extends ViewGroup {
    public final byte k;
    public final ArrayList l;
    public final ArrayList m;
    public final gm2 n;
    public int o;

    public g75(Context context) {
        super(context);
        this.k = (byte) 5;
        ArrayList arrayList = new ArrayList();
        this.l = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.m = arrayList2;
        this.n = new gm2((byte) 17);
        setClipChildren(false);
        h75 h75Var = new h75(context);
        addView(h75Var);
        arrayList.add(h75Var);
        arrayList2.add(h75Var);
        this.o = 1;
        setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
