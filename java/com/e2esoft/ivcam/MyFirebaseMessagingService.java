package com.e2esoft.ivcam;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.google.firebase.messaging.FirebaseMessagingService;
import p000.db2;

/* JADX INFO: compiled from: r8-map-id-799a75c38d5191ff91e4970b1830076de6030d5cfb82befef3344dc8174be305 */
/* JADX INFO: loaded from: classes.dex */
public class MyFirebaseMessagingService extends FirebaseMessagingService {
    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void c(db2 db2Var) {
        if (db2Var.a().isEmpty()) {
            return;
        }
        String str = (String) db2Var.a().get("url");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
    }
}
