/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.WhatsAppCtwaClidAccessPatterns
 *  com.facebook.business.cloudbridge.dao.whatsapp.WhatsAppCtwaClidDbDao
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.config.access.whatsapp;

import com.facebook.business.cloudbridge.config.access.WhatsAppCtwaClidAccessPatterns;
import com.facebook.business.cloudbridge.dao.whatsapp.WhatsAppCtwaClidDbDao;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J \u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\tJ&\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2={"Lcom/facebook/business/cloudbridge/config/access/whatsapp/WhatsAppCtwaClidDbDaoImpl;", "Lcom/facebook/business/cloudbridge/dao/whatsapp/WhatsAppCtwaClidDbDao;", "whatsAppCtwaClidAccessPatterns", "Lcom/facebook/business/cloudbridge/config/access/WhatsAppCtwaClidAccessPatterns;", "(Lcom/facebook/business/cloudbridge/config/access/WhatsAppCtwaClidAccessPatterns;)V", "get", "", "businessPhoneNumberId", "consumerPhoneNumber", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveOrUpdate", "", "ctwaClid", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.db.cloudbridge-access-dao.jar-java17"})
public final class WhatsAppCtwaClidDbDaoImpl
implements WhatsAppCtwaClidDbDao {
    @NotNull
    private final WhatsAppCtwaClidAccessPatterns whatsAppCtwaClidAccessPatterns;

    @Inject
    public WhatsAppCtwaClidDbDaoImpl(@NotNull WhatsAppCtwaClidAccessPatterns whatsAppCtwaClidAccessPatterns) {
        Intrinsics.checkNotNullParameter((Object)whatsAppCtwaClidAccessPatterns, (String)"whatsAppCtwaClidAccessPatterns");
        this.whatsAppCtwaClidAccessPatterns = whatsAppCtwaClidAccessPatterns;
    }

    @Nullable
    public Object get(@NotNull String businessPhoneNumberId, @NotNull String consumerPhoneNumber, @NotNull Continuation<? super String> $completion) {
        return this.whatsAppCtwaClidAccessPatterns.loadCtwaClidConfig(businessPhoneNumberId, consumerPhoneNumber);
    }

    @Nullable
    public Object saveOrUpdate(@NotNull String businessPhoneNumberId, @NotNull String consumerPhoneNumber, @NotNull String ctwaClid, @NotNull Continuation<? super Unit> $completion) {
        this.whatsAppCtwaClidAccessPatterns.storeCtwaClidConfig(businessPhoneNumberId, consumerPhoneNumber, ctwaClid);
        return Unit.INSTANCE;
    }
}

