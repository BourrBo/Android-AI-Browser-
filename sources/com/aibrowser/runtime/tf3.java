package com.aibrowser.runtime;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.google.ai.edge.litertlm.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tf3 extends BaseAdapter {
    public int a = -1;
    public final /* synthetic */ uf3 b;

    public tf3(uf3 uf3Var) {
        this.b = uf3Var;
        a();
    }

    public final void a() {
        gn3 gn3Var = this.b.m;
        mn3 mn3Var = gn3Var.v;
        if (mn3Var != null) {
            gn3Var.i();
            ArrayList arrayList = gn3Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((mn3) arrayList.get(i)) == mn3Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final mn3 getItem(int i) {
        gn3 gn3Var = this.b.m;
        gn3Var.i();
        ArrayList arrayList = gn3Var.j;
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (mn3) arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        gn3 gn3Var = this.b.m;
        gn3Var.i();
        int size = gn3Var.j.size();
        return this.a < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.b.l.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
        }
        ((eo3) view).c(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
