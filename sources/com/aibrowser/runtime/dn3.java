package com.aibrowser.runtime;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class dn3 extends BaseAdapter {
    public final gn3 a;
    public int b = -1;
    public boolean c;
    public final boolean d;
    public final LayoutInflater e;
    public final int f;

    public dn3(gn3 gn3Var, LayoutInflater layoutInflater, boolean z, int i) {
        this.d = z;
        this.e = layoutInflater;
        this.a = gn3Var;
        this.f = i;
        a();
    }

    public final void a() {
        gn3 gn3Var = this.a;
        mn3 mn3Var = gn3Var.v;
        if (mn3Var != null) {
            gn3Var.i();
            ArrayList arrayList = gn3Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((mn3) arrayList.get(i)) == mn3Var) {
                    this.b = i;
                    return;
                }
            }
        }
        this.b = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final mn3 getItem(int i) {
        ArrayList arrayListL;
        boolean z = this.d;
        gn3 gn3Var = this.a;
        if (z) {
            gn3Var.i();
            arrayListL = gn3Var.j;
        } else {
            arrayListL = gn3Var.l();
        }
        int i2 = this.b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (mn3) arrayListL.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList arrayListL;
        boolean z = this.d;
        gn3 gn3Var = this.a;
        if (z) {
            gn3Var.i();
            arrayListL = gn3Var.j;
        } else {
            arrayListL = gn3Var.l();
        }
        return this.b < 0 ? arrayListL.size() : arrayListL.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        boolean z = false;
        if (view == null) {
            view = this.e.inflate(this.f, viewGroup, false);
        }
        int i2 = getItem(i).b;
        int i3 = i - 1;
        int i4 = i3 >= 0 ? getItem(i3).b : i2;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.a.m() && i2 != i4) {
            z = true;
        }
        listMenuItemView.setGroupDividerEnabled(z);
        eo3 eo3Var = (eo3) view;
        if (this.c) {
            listMenuItemView.setForceShowIcon(true);
        }
        eo3Var.c(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
