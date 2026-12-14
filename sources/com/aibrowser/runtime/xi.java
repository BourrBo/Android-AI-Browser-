package com.aibrowser.runtime;

import android.R;
import android.app.PendingIntent;
import android.app.RemoteAction;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.textclassifier.TextClassification;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xi {
    public final yi a;
    public final vi b;
    public final vi c;
    public final View d;

    public xi(yi yiVar, vi viVar, vi viVar2, View view) {
        this.a = yiVar;
        this.b = viVar;
        this.c = viVar2;
        this.d = view;
    }

    public final boolean a(Menu menu) {
        int i;
        int i2;
        m66 m66Var = (m66) this.b.a();
        final byte b = 0;
        if (qp2.o(m66Var, null)) {
            return false;
        }
        menu.clear();
        List list = m66Var.a;
        int size = list.size();
        final byte b2 = 1;
        int i3 = 0;
        int i4 = 1;
        int i5 = 1;
        while (i3 < size) {
            l66 l66Var = (l66) list.get(i3);
            if (l66Var instanceof u66) {
                i = i4 + 1;
                Object obj = l66Var.a;
                if (qp2.o(obj, gu7.a)) {
                    i2 = R.id.cut;
                } else if (qp2.o(obj, gu7.b)) {
                    i2 = R.id.copy;
                } else if (qp2.o(obj, gu7.c)) {
                    i2 = R.id.paste;
                } else if (qp2.o(obj, gu7.d)) {
                    i2 = R.id.selectAll;
                } else {
                    i2 = qp2.o(obj, gu7.e) ? R.id.autofill : i4;
                }
                final u66 u66Var = (u66) l66Var;
                MenuItem menuItemAdd = menu.add(i5, i2, i4, u66Var.b);
                menuItemAdd.setShowAsAction(2);
                menuItemAdd.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.aibrowser.runtime.wi
                    @Override // android.view.MenuItem.OnMenuItemClickListener
                    public final boolean onMenuItemClick(MenuItem menuItem) {
                        byte b3 = b;
                        Object obj2 = this;
                        Object obj3 = u66Var;
                        switch (b3) {
                            case 0:
                                ((u66) obj3).d.A(((xi) obj2).a);
                                break;
                            default:
                                Context context = (Context) obj3;
                                TextClassification textClassification = (TextClassification) obj2;
                                String text = textClassification.getText();
                                s58.b(PendingIntent.getActivity(context, text != null ? text.hashCode() : 0, textClassification.getIntent(), 201326592));
                                break;
                        }
                        return true;
                    }
                });
            } else {
                if (l66Var instanceof a76) {
                    i = i4 + 1;
                    final Context context = this.d.getContext();
                    a76 a76Var = (a76) l66Var;
                    final TextClassification textClassification = a76Var.b;
                    int i6 = a76Var.c;
                    Drawable drawable = a76Var.d;
                    if (i6 < 0) {
                        MenuItem menuItemAdd2 = menu.add(R.id.textAssist, R.id.textAssist, i4, textClassification.getLabel());
                        menuItemAdd2.setShowAsAction(2);
                        menuItemAdd2.setIcon(drawable);
                        menuItemAdd2.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.aibrowser.runtime.wi
                            @Override // android.view.MenuItem.OnMenuItemClickListener
                            public final boolean onMenuItemClick(MenuItem menuItem) {
                                byte b3 = b2;
                                Object obj2 = textClassification;
                                Object obj3 = context;
                                switch (b3) {
                                    case 0:
                                        ((u66) obj3).d.A(((xi) obj2).a);
                                        break;
                                    default:
                                        Context context2 = (Context) obj3;
                                        TextClassification textClassification2 = (TextClassification) obj2;
                                        String text = textClassification2.getText();
                                        s58.b(PendingIntent.getActivity(context2, text != null ? text.hashCode() : 0, textClassification2.getIntent(), 201326592));
                                        break;
                                }
                                return true;
                            }
                        });
                    } else {
                        byte b3 = i6 == 0 ? (byte) 1 : b;
                        final RemoteAction remoteAction = textClassification.getActions().get(i6);
                        MenuItem menuItemAdd3 = menu.add(R.id.textAssist, b3 != 0 ? 16908353 : b, i4, remoteAction.getTitle());
                        menuItemAdd3.setShowAsAction(b3 == 0 ? 0 : 2);
                        if (drawable != null) {
                            menuItemAdd3.setIcon(drawable);
                        }
                        menuItemAdd3.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.aibrowser.runtime.mc6
                            @Override // android.view.MenuItem.OnMenuItemClickListener
                            public final boolean onMenuItemClick(MenuItem menuItem) {
                                s58.b(remoteAction.getActionIntent());
                                return true;
                            }
                        });
                    }
                } else if (l66Var instanceof y66) {
                    i5++;
                }
                i3++;
                b = 0;
            }
            i4 = i;
            i3++;
            b = 0;
        }
        return true;
    }
}
