package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import com.aibrowser.runtime.dr6;
import com.aibrowser.runtime.er6;
import com.aibrowser.runtime.fr6;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(dr6 dr6Var) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        fr6 fr6VarG = remoteActionCompat.a;
        boolean z = true;
        if (dr6Var.e(1)) {
            fr6VarG = dr6Var.g();
        }
        remoteActionCompat.a = (IconCompat) fr6VarG;
        CharSequence charSequence = remoteActionCompat.b;
        if (dr6Var.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((er6) dr6Var).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (dr6Var.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((er6) dr6Var).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) dr6Var.f(remoteActionCompat.d, 4);
        boolean z2 = remoteActionCompat.e;
        if (dr6Var.e(5)) {
            z2 = ((er6) dr6Var).e.readInt() != 0;
        }
        remoteActionCompat.e = z2;
        boolean z3 = remoteActionCompat.f;
        if (!dr6Var.e(6)) {
            z = z3;
        } else if (((er6) dr6Var).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, dr6 dr6Var) {
        dr6Var.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        dr6Var.h(1);
        dr6Var.i(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        dr6Var.h(2);
        Parcel parcel = ((er6) dr6Var).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        dr6Var.h(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        PendingIntent pendingIntent = remoteActionCompat.d;
        dr6Var.h(4);
        parcel.writeParcelable(pendingIntent, 0);
        boolean z = remoteActionCompat.e;
        dr6Var.h(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        dr6Var.h(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
