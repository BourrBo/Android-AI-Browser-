package com.aibrowser.runtime;

import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class tn4 implements wd2 {
    public final View a;

    public tn4(View view) {
        this.a = view;
    }

    public final void a(int i) {
        int i2 = 16;
        if (!xd2.b(i, 16)) {
            i2 = 6;
            if (!xd2.b(i, 6)) {
                i2 = 13;
                if (!xd2.b(i, 13)) {
                    i2 = 23;
                    if (!xd2.b(i, 23)) {
                        i2 = 3;
                        if (!xd2.b(i, 3)) {
                            i2 = 0;
                            if (!xd2.b(i, 0)) {
                                i2 = 17;
                                if (!xd2.b(i, 17)) {
                                    i2 = 27;
                                    if (!xd2.b(i, 27)) {
                                        i2 = 26;
                                        if (!xd2.b(i, 26)) {
                                            i2 = 9;
                                            if (!xd2.b(i, 9)) {
                                                i2 = 22;
                                                if (!xd2.b(i, 22)) {
                                                    i2 = 21;
                                                    if (!xd2.b(i, 21)) {
                                                        i2 = 1;
                                                        if (!xd2.b(i, 1)) {
                                                            i2 = -1;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        WeakHashMap weakHashMap = xr6.a;
        int iA = ok8.a(i2);
        if (iA == -1) {
            return;
        }
        this.a.performHapticFeedback(iA);
    }
}
