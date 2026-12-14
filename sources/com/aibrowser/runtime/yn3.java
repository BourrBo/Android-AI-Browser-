package com.aibrowser.runtime;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yn3 extends nn1 {
    public final byte w;
    public final byte x;
    public kn3 y;
    public mn3 z;

    public yn3(Context context, boolean z) {
        super(context, z);
        if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
            this.w = (byte) 21;
            this.x = (byte) 22;
        } else {
            this.w = (byte) 22;
            this.x = (byte) 21;
        }
    }

    @Override // com.aibrowser.runtime.nn1, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        dn3 dn3Var;
        int headersCount;
        int iPointToPosition;
        int i;
        if (this.y != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                headersCount = headerViewListAdapter.getHeadersCount();
                dn3Var = (dn3) headerViewListAdapter.getWrappedAdapter();
            } else {
                dn3Var = (dn3) adapter;
                headersCount = 0;
            }
            mn3 item = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i = iPointToPosition - headersCount) < 0 || i >= dn3Var.getCount()) ? null : dn3Var.getItem(i);
            mn3 mn3Var = this.z;
            if (mn3Var != item) {
                gn3 gn3Var = dn3Var.a;
                if (mn3Var != null) {
                    this.y.g(gn3Var, mn3Var);
                }
                this.z = item;
                if (item != null) {
                    this.y.N(gn3Var, item);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i == this.w) {
            if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        }
        if (listMenuItemView == null || i != this.x) {
            return super.onKeyDown(i, keyEvent);
        }
        setSelection(-1);
        ListAdapter adapter = getAdapter();
        (adapter instanceof HeaderViewListAdapter ? (dn3) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (dn3) adapter).a.c(false);
        return true;
    }

    public void setHoverListener(kn3 kn3Var) {
        this.y = kn3Var;
    }

    @Override // com.aibrowser.runtime.nn1, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
