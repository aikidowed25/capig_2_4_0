/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore
 *  com.facebook.business.cloudbridge.datamodel.dataset.DataSetData
 *  com.facebook.business.cloudbridge.datamodel.tenant.Tenant
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CapigTenantData
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigObject
 *  com.fasterxml.jackson.annotation.JsonIgnore
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.capig.data.portability;

import com.facebook.business.capig.data.portability.RestorePixelResult;
import com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore;
import com.facebook.business.cloudbridge.datamodel.dataset.DataSetData;
import com.facebook.business.cloudbridge.datamodel.tenant.Tenant;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CapigTenantData;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigObject;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0001#J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\n\u001a\u00020\bH\u00a6@\u00a2\u0006\u0002\u0010\u000bJ\u001e\u0010\f\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u000eJ\u001e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0014J.\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\bH\u00a6@\u00a2\u0006\u0002\u0010\u0019J>\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\bH\u00a6@\u00a2\u0006\u0002\u0010\"\u00a8\u0006$"}, d2={"Lcom/facebook/business/capig/data/portability/CapigDataMigrationService;", "", "getCapigTenantData", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CapigTenantData;", "tenantId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDataSetExist", "", "dataSetId", "migrateALLPipelinesToSGW", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "migrateMetaPipelineToSGW", "pipelineId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restoreCapigTenantLevelConfigs", "", "tenant", "Lcom/facebook/business/cloudbridge/datamodel/tenant/Tenant;", "capigTenantData", "(Lcom/facebook/business/cloudbridge/datamodel/tenant/Tenant;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CapigTenantData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restoreDataset", "dataSetData", "Lcom/facebook/business/cloudbridge/datamodel/dataset/DataSetData;", "isMigrationDataOnAhpSchema", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/datamodel/dataset/DataSetData;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CapigTenantData;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateOpenBridgeConfig", "Lcom/facebook/business/capig/data/portability/RestorePixelResult;", "pixelId", "migratingInstanceId", "migratingClusterType", "Lcom/facebook/business/cloudbridge/infra/core/ClusterType;", "sourceInstanceUrl", "isSourceInstanceTenantOptimized", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/infra/core/ClusterType;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FPMigrationTenantCache", "signals.cloudbridge.v2.libs.capig-data-portability.jar-java17"})
public interface CapigDataMigrationService {
    @Nullable
    public Object getCapigTenantData(@NotNull String var1, @NotNull Continuation<? super CapigTenantData> var2);

    @Nullable
    public Object restoreCapigTenantLevelConfigs(@NotNull Tenant var1, @NotNull CapigTenantData var2, @NotNull Continuation<? super Unit> var3);

    @Nullable
    public Object restoreDataset(@NotNull String var1, @NotNull DataSetData var2, @NotNull CapigTenantData var3, boolean var4, @NotNull Continuation<? super Unit> var5);

    @Nullable
    public Object updateOpenBridgeConfig(@NotNull String var1, @NotNull String var2, @NotNull String var3, @NotNull ClusterType var4, @NotNull String var5, boolean var6, @NotNull Continuation<? super RestorePixelResult> var7);

    @Nullable
    public Object getDataSetExist(@NotNull String var1, @NotNull Continuation<? super Boolean> var2);

    @Nullable
    public Object migrateMetaPipelineToSGW(@NotNull String var1, @NotNull String var2, @NotNull Continuation<? super Boolean> var3);

    @Nullable
    public Object migrateALLPipelinesToSGW(@NotNull Continuation<? super Boolean> var1);

    @CoverageIgnore(reason="Tested in root")
    @JsonIgnoreProperties(ignoreUnknown=true)
    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0010\b\u0003\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0005J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u00c6\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0003\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u00d6\u0003J\b\u0010\u000f\u001a\u00020\u0004H\u0017J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u0004H\u00d6\u0001R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/capig/data/portability/CapigDataMigrationService$FPMigrationTenantCache;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConfigObject;", "pendingTenants", "", "", "(Ljava/util/List;)V", "getPendingTenants", "()Ljava/util/List;", "setPendingTenants", "component1", "copy", "equals", "", "other", "", "getKey", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.capig-data-portability.jar-java17"})
    public static final class FPMigrationTenantCache
    extends ConfigObject {
        @Nullable
        private List<String> pendingTenants;

        public FPMigrationTenantCache(@JsonProperty(value="PENDING_TENANTS") @Nullable List<String> pendingTenants) {
            this.pendingTenants = pendingTenants;
        }

        public /* synthetic */ FPMigrationTenantCache(List list, int n, DefaultConstructorMarker defaultConstructorMarker) {
            if ((n & 1) != 0) {
                list = null;
            }
            this(list);
        }

        @Nullable
        public final List<String> getPendingTenants() {
            return this.pendingTenants;
        }

        public final void setPendingTenants(@Nullable List<String> list) {
            this.pendingTenants = list;
        }

        @JsonIgnore
        @NotNull
        public String getKey() {
            return "FIRST_PARTY_MIGRATION_CONFIG";
        }

        @Nullable
        public final List<String> component1() {
            return this.pendingTenants;
        }

        @NotNull
        public final FPMigrationTenantCache copy(@JsonProperty(value="PENDING_TENANTS") @Nullable List<String> pendingTenants) {
            return new FPMigrationTenantCache(pendingTenants);
        }

        public static /* synthetic */ FPMigrationTenantCache copy$default(FPMigrationTenantCache fPMigrationTenantCache, List list, int n, Object object) {
            if ((n & 1) != 0) {
                list = fPMigrationTenantCache.pendingTenants;
            }
            return fPMigrationTenantCache.copy(list);
        }

        @NotNull
        public String toString() {
            return "FPMigrationTenantCache(pendingTenants=" + this.pendingTenants + ")";
        }

        public int hashCode() {
            return this.pendingTenants == null ? 0 : ((Object)this.pendingTenants).hashCode();
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FPMigrationTenantCache)) {
                return false;
            }
            FPMigrationTenantCache fPMigrationTenantCache = (FPMigrationTenantCache)((Object)other);
            return Intrinsics.areEqual(this.pendingTenants, fPMigrationTenantCache.pendingTenants);
        }

        public FPMigrationTenantCache() {
            this(null, 1, null);
        }
    }
}

