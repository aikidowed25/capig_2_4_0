/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.CustomEventMappingAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.CustomEventMappingAccessPatterns$DefaultImpls
 *  com.facebook.business.cloudbridge.dao.customEventMapping.CustomEventMappingDbDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CustomEventMappingConfig
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.config.access.customEventMapping;

import com.facebook.business.cloudbridge.config.access.CustomEventMappingAccessPatterns;
import com.facebook.business.cloudbridge.dao.customEventMapping.CustomEventMappingDbDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CustomEventMappingConfig;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u001e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\nJ\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0007\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\u000eJ \u0010\u000f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\nJ\u0018\u0010\u0010\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\u000eJ\u001e\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010\u0013J\u001e\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/config/access/customEventMapping/CustomEventMappingDaoImpl;", "Lcom/facebook/business/cloudbridge/dao/customEventMapping/CustomEventMappingDbDao;", "customEventMappingAccessPatterns", "Lcom/facebook/business/cloudbridge/config/access/CustomEventMappingAccessPatterns;", "(Lcom/facebook/business/cloudbridge/config/access/CustomEventMappingAccessPatterns;)V", "delete", "", "tenantId", "", "mappingId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllForTenant", "", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CustomEventMappingConfig;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getById", "getTenantId", "insert", "customEventMappingConfig", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CustomEventMappingConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "update", "Companion", "signals.cloudbridge.v2.libs.db.cloudbridge-access-dao.jar-java17"})
public final class CustomEventMappingDaoImpl
implements CustomEventMappingDbDao {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CustomEventMappingAccessPatterns customEventMappingAccessPatterns;
    public static final int MAX_ROWS = 20000;

    @Inject
    public CustomEventMappingDaoImpl(@NotNull CustomEventMappingAccessPatterns customEventMappingAccessPatterns) {
        Intrinsics.checkNotNullParameter((Object)customEventMappingAccessPatterns, (String)"customEventMappingAccessPatterns");
        this.customEventMappingAccessPatterns = customEventMappingAccessPatterns;
    }

    @Nullable
    public Object getAllForTenant(@NotNull String tenantId, @NotNull Continuation<? super List<CustomEventMappingConfig>> $completion) {
        return CustomEventMappingAccessPatterns.DefaultImpls.loadAllTenantCustomEventMappingConfigs$default((CustomEventMappingAccessPatterns)this.customEventMappingAccessPatterns, (String)tenantId, (int)20000, null, (int)4, null);
    }

    @Nullable
    public Object getTenantId(@NotNull String mappingId, @NotNull Continuation<? super String> $completion) {
        return this.customEventMappingAccessPatterns.loadTenantId(mappingId);
    }

    @Nullable
    public Object getById(@NotNull String tenantId, @NotNull String mappingId, @NotNull Continuation<? super CustomEventMappingConfig> $completion) {
        return this.customEventMappingAccessPatterns.loadCustomEventMappingConfig(tenantId, mappingId);
    }

    @Nullable
    public Object delete(@NotNull String tenantId, @NotNull String mappingId, @NotNull Continuation<? super Unit> $completion) {
        this.customEventMappingAccessPatterns.deleteCustomEventMappingConfig(tenantId, mappingId);
        return Unit.INSTANCE;
    }

    @Nullable
    public Object insert(@NotNull String tenantId, @NotNull CustomEventMappingConfig customEventMappingConfig, @NotNull Continuation<? super Unit> $completion) {
        this.customEventMappingAccessPatterns.storeCustomEventMappingConfig(customEventMappingConfig, tenantId, customEventMappingConfig.getMappingId());
        return Unit.INSTANCE;
    }

    @Nullable
    public Object update(@NotNull String tenantId, @NotNull CustomEventMappingConfig customEventMappingConfig, @NotNull Continuation<? super Unit> $completion) {
        this.customEventMappingAccessPatterns.storeCustomEventMappingConfig(customEventMappingConfig, tenantId, customEventMappingConfig.getMappingId());
        return Unit.INSTANCE;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/config/access/customEventMapping/CustomEventMappingDaoImpl$Companion;", "", "()V", "MAX_ROWS", "", "signals.cloudbridge.v2.libs.db.cloudbridge-access-dao.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

