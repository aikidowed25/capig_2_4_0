/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.dataset.DataSetUsageDbDao
 *  com.facebook.business.cloudbridge.datamodels.dataset.DataSetUsage
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.config.access.dataset.usage;

import com.facebook.business.cloudbridge.dao.dataset.DataSetUsageDbDao;
import com.facebook.business.cloudbridge.datamodels.dataset.DataSetUsage;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\bJ \u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\bJ\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\fH\u0096@\u00a2\u0006\u0002\u0010\rJ\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\f2\u0006\u0010\u0005\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u0012\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/config/access/dataset/usage/DataSetUsageAccessDaoImpl;", "Lcom/facebook/business/cloudbridge/dao/dataset/DataSetUsageDbDao;", "()V", "delete", "", "tenantId", "", "dataSetId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "get", "Lcom/facebook/business/cloudbridge/datamodels/dataset/DataSetUsage;", "getAll", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllForTenant", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveOrUpdate", "dbObject", "(Lcom/facebook/business/cloudbridge/datamodels/dataset/DataSetUsage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.db.cloudbridge-access-dao.jar-java17"})
public final class DataSetUsageAccessDaoImpl
implements DataSetUsageDbDao {
    @Inject
    public DataSetUsageAccessDaoImpl() {
    }

    @Nullable
    public Object get(@NotNull String tenantId, @NotNull String dataSetId, @NotNull Continuation<? super DataSetUsage> $completion) {
        return null;
    }

    @Nullable
    public Object getAll(@NotNull Continuation<? super List<? extends DataSetUsage>> $completion) {
        return CollectionsKt.emptyList();
    }

    @Nullable
    public Object getAllForTenant(@NotNull String tenantId, @NotNull Continuation<? super List<? extends DataSetUsage>> $completion) {
        return CollectionsKt.emptyList();
    }

    @Nullable
    public Object delete(@NotNull String tenantId, @NotNull String dataSetId, @NotNull Continuation<? super Unit> $completion) {
        return Unit.INSTANCE;
    }

    @Nullable
    public Object saveOrUpdate(@NotNull DataSetUsage dbObject, @NotNull Continuation<? super Unit> $completion) {
        return Unit.INSTANCE;
    }
}

