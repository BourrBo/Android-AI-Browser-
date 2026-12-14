package com.aibrowser.runtime;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class l01 implements k01, m01 {
    public final /* synthetic */ byte k = 0;
    public ClipData l;
    public byte m;
    public int n;
    public Uri o;
    public Bundle p;

    public l01(l01 l01Var) {
        ClipData clipData = l01Var.l;
        clipData.getClass();
        this.l = clipData;
        byte b = l01Var.m;
        if (b < 0) {
            Locale locale = Locale.US;
            lw.n("source is out of range of [0, 5] (too low)");
            throw null;
        }
        if (b > 5) {
            Locale locale2 = Locale.US;
            lw.n("source is out of range of [0, 5] (too high)");
            throw null;
        }
        this.m = b;
        int i = l01Var.n;
        if ((i & 1) == i) {
            this.n = i;
            this.o = l01Var.o;
            this.p = l01Var.p;
            return;
        }
        throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(i) + ", but only 0x" + Integer.toHexString(1) + " are allowed");
    }

    @Override // com.aibrowser.runtime.m01
    public ClipData b() {
        return this.l;
    }

    @Override // com.aibrowser.runtime.k01
    /* JADX INFO: renamed from: build */
    public n01 mo15build() {
        return new n01(new l01(this));
    }

    @Override // com.aibrowser.runtime.m01
    public int d() {
        return this.m;
    }

    @Override // com.aibrowser.runtime.m01
    public int f() {
        return this.n;
    }

    @Override // com.aibrowser.runtime.m01
    public ContentInfo g() {
        return null;
    }

    @Override // com.aibrowser.runtime.k01
    public void s(Uri uri) {
        this.o = uri;
    }

    @Override // com.aibrowser.runtime.k01
    public void setExtras(Bundle bundle) {
        this.p = bundle;
    }

    public String toString() {
        String strValueOf;
        String str;
        switch (this.k) {
            case 1:
                Uri uri = this.o;
                StringBuilder sb = new StringBuilder("ContentInfoCompat{clip=");
                sb.append(this.l.getDescription());
                sb.append(", source=");
                byte b = this.m;
                if (b == 0) {
                    strValueOf = "SOURCE_APP";
                } else if (b == 1) {
                    strValueOf = "SOURCE_CLIPBOARD";
                } else if (b == 2) {
                    strValueOf = "SOURCE_INPUT_METHOD";
                } else if (b == 3) {
                    strValueOf = "SOURCE_DRAG_AND_DROP";
                } else if (b != 4) {
                    strValueOf = b != 5 ? String.valueOf((int) b) : "SOURCE_PROCESS_TEXT";
                } else {
                    strValueOf = "SOURCE_AUTOFILL";
                }
                sb.append(strValueOf);
                sb.append(", flags=");
                int i = this.n;
                sb.append((i & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i));
                if (uri == null) {
                    str = "";
                } else {
                    str = ", hasLinkUri(" + uri.toString().length() + ")";
                }
                sb.append(str);
                return ps4.n(sb, this.p != null ? ", hasExtras" : "", "}");
            default:
                return super.toString();
        }
    }

    @Override // com.aibrowser.runtime.k01
    public void w(int i) {
        this.n = i;
    }

    public /* synthetic */ l01() {
    }
}
