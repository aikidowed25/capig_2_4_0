/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.common.EntityPage
 *  com.facebook.business.cloudbridge.config.access.DataSourceAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.DataSourceAccessPatterns$DefaultImpls
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.config.access.datasource;

import com.facebook.business.cloudbridge.common.EntityPage;
import com.facebook.business.cloudbridge.config.access.DataSourceAccessPatterns;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u001e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\nJ\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0007\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\u000eJ \u0010\u000f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\nJ8\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u00112\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\bH\u0096@\u00a2\u0006\u0002\u0010\u0016J\u0018\u0010\u0017\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\u000eJ\u001e\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010\u001aJ\u001e\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010\u001aR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001d"}, d2={"Lcom/facebook/business/cloudbridge/config/access/datasource/DataSourceAccessDaoImpl;", "Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDao;", "dataSourceAccessPatterns", "Lcom/facebook/business/cloudbridge/config/access/DataSourceAccessPatterns;", "(Lcom/facebook/business/cloudbridge/config/access/DataSourceAccessPatterns;)V", "delete", "", "tenantId", "", "dataSourceId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllForTenant", "", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceConfig;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getById", "getByPageForTenant", "Lcom/facebook/business/cloudbridge/common/EntityPage;", "limit", "", "startKey", "idFilter", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTenantId", "insert", "dataSourceConfig", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "update", "Companion", "signals.cloudbridge.v2.libs.db.cloudbridge-access-dao.jar-java17"})
public final class DataSourceAccessDaoImpl
implements DataSourceDbDao {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final DataSourceAccessPatterns dataSourceAccessPatterns;
    public static final int MAX_ROWS = 20000;

    @Inject
    public DataSourceAccessDaoImpl(@NotNull DataSourceAccessPatterns dataSourceAccessPatterns) {
        Intrinsics.checkNotNullParameter((Object)dataSourceAccessPatterns, (String)"dataSourceAccessPatterns");
        this.dataSourceAccessPatterns = dataSourceAccessPatterns;
    }

    @Nullable
    public Object getAllForTenant(@NotNull String tenantId, @NotNull Continuation<? super List<DataSourceConfig>> $completion) {
        return DataSourceAccessPatterns.DefaultImpls.loadAllTenantDataSourceConfigs$default((DataSourceAccessPatterns)this.dataSourceAccessPatterns, (String)tenantId, (boolean)true, (int)20000, null, null, (int)24, null).getItems();
    }

    @Nullable
    public Object getByPageForTenant(@NotNull String tenantId, int limit, @Nullable String startKey, @Nullable String idFilter, @NotNull Continuation<? super EntityPage<DataSourceConfig>> $completion) {
        return this.dataSourceAccessPatterns.loadAllTenantDataSourceConfigs(tenantId, true, limit, startKey, (Function1)new Function1<DataSourceConfig, Boolean>(idFilter){
            final /* synthetic */ String $idFilter;
            {
                this.$idFilter = $idFilter;
                super(1);
            }

            public final Boolean invoke(DataSourceConfig dataSource) {
                Intrinsics.checkNotNullParameter((Object)dataSource, (String)"dataSource");
                CharSequence charSequence = this.$idFilter;
                return charSequence == null || StringsKt.isBlank((CharSequence)charSequence) ? true : StringsKt.contains((CharSequence)dataSource.getId(), (CharSequence)this.$idFilter, (boolean)true);
            }
        });
    }

    @Nullable
    public Object getTenantId(@NotNull String dataSourceId, @NotNull Continuation<? super String> $completion) {
        return this.dataSourceAccessPatterns.loadTenantId(dataSourceId);
    }

    @Nullable
    public Object getById(@NotNull String tenantId, @NotNull String dataSourceId, @NotNull Continuation<? super DataSourceConfig> $completion) {
        return this.dataSourceAccessPatterns.loadDataSourceConfig(tenantId, dataSourceId, true);
    }

    @Nullable
    public Object delete(@NotNull String tenantId, @NotNull String dataSourceId, @NotNull Continuation<? super Unit> $completion) {
        this.dataSourceAccessPatterns.deleteDataSourceConfig(tenantId, dataSourceId);
        return Unit.INSTANCE;
    }

    @Nullable
    public Object insert(@NotNull String tenantId, @NotNull DataSourceConfig dataSourceConfig, @NotNull Continuation<? super Unit> $completion) {
        this.dataSourceAccessPatterns.storeDataSourceConfig(dataSourceConfig, tenantId, dataSourceConfig.getId());
        return Unit.INSTANCE;
    }

    @Nullable
    public Object update(@NotNull String tenantId, @NotNull DataSourceConfig dataSourceConfig, @NotNull Continuation<? super Unit> $completion) {
        this.dataSourceAccessPatterns.storeDataSourceConfig(dataSourceConfig, tenantId, dataSourceConfig.getId());
        return Unit.INSTANCE;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/config/access/datasource/DataSourceAccessDaoImpl$Companion;", "", "()V", "MAX_ROWS", "", "signals.cloudbridge.v2.libs.db.cloudbridge-access-dao.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

