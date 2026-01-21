/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws.lcs;

import com.facebook.business.cloudbridge.infra.solutions.updates.impl.AutomaticUpdateManagerBase;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\u0007\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/aws/lcs/LCSAutomaticUpdateManager;", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/AutomaticUpdateManagerBase;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "(Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;)V", "sync", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
public final class LCSAutomaticUpdateManager
extends AutomaticUpdateManagerBase {
    @Inject
    public LCSAutomaticUpdateManager(@NotNull ConfigDao configDao) {
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        super(configDao);
    }

    @Nullable
    public Object sync(@NotNull Continuation<? super Unit> $completion) {
        return Unit.INSTANCE;
    }
}

