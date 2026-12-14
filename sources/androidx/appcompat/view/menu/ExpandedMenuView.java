package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import com.aibrowser.runtime.fn3;
import com.aibrowser.runtime.fo3;
import com.aibrowser.runtime.gn3;
import com.aibrowser.runtime.mn3;
import com.aibrowser.runtime.os5;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ExpandedMenuView extends ListView implements fn3, fo3, AdapterView.OnItemClickListener {
    public static final int[] l = {R.attr.background, R.attr.divider};
    public gn3 k;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        os5 os5VarJ = os5.j(context, attributeSet, l, R.attr.listViewStyle);
        TypedArray typedArray = (TypedArray) os5VarJ.b;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(os5VarJ.d(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(os5VarJ.d(1));
        }
        os5VarJ.l();
    }

    @Override // com.aibrowser.runtime.fo3
    public final void a(gn3 gn3Var) {
        this.k = gn3Var;
    }

    @Override // com.aibrowser.runtime.fn3
    public final boolean b(mn3 mn3Var) {
        return this.k.q(mn3Var, null, 0);
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        b((mn3) getAdapter().getItem(i));
    }
}
