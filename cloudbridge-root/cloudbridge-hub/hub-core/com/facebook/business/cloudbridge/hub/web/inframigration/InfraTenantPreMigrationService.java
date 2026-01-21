/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.datamodel.tenant.Tenant
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.TenantMigrationData
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.inframigration;

import com.facebook.business.cloudbridge.datamodel.tenant.Tenant;
import com.facebook.business.cloudbridge.hub.graphql.data.inframigration.PartnerFeatureMigrationConsentRequestDTO;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.AccountAndSettingsMigrationState;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.TenantDuplicateMigrationAction;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.TenantMigrationData;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u00a6@\u00a2\u0006\u0002\u0010\u0007J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u00a6@\u00a2\u0006\u0002\u0010\u0007J$\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u000eJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0006H\u00a6@\u00a2\u0006\u0002\u0010\u0007J\u001e\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0013H\u00a6@\u00a2\u0006\u0002\u0010\u0014\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraTenantPreMigrationService;", "", "fetchDuplicateTenants", "", "Lcom/facebook/business/cloudbridge/datamodel/tenant/Tenant;", "migrationId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllTenantsFromRemoteHost", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/stages/TenantMigrationData;", "handleUserSelectedDuplicateTenants", "", "tenantsDuplicateMigrationAction", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/TenantDuplicateMigrationAction;", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "partnerFeatureMigrationConsentRequest", "Lcom/facebook/business/cloudbridge/hub/graphql/data/inframigration/PartnerFeatureMigrationConsentRequestDTO;", "saveSelectedTenantsAndSettingsForMigration", "accountAndSettingsMigrationState", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/AccountAndSettingsMigrationState;", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/AccountAndSettingsMigrationState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public interface InfraTenantPreMigrationService {
    @Nullable
    public Object getAllTenantsFromRemoteHost(@NotNull String var1, @NotNull Continuation<? super List<TenantMigrationData>> var2);

    @Nullable
    public Object saveSelectedTenantsAndSettingsForMigration(@NotNull String var1, @NotNull AccountAndSettingsMigrationState var2, @NotNull Continuation<? super Unit> var3);

    @Nullable
    public Object fetchDuplicateTenants(@NotNull String var1, @NotNull Continuation<? super List<Tenant>> var2);

    @Nullable
    public Object partnerFeatureMigrationConsentRequest(@NotNull String var1, @NotNull Continuation<? super PartnerFeatureMigrationConsentRequestDTO> var2);

    @Nullable
    public Object handleUserSelectedDuplicateTenants(@NotNull String var1, @NotNull List<TenantDuplicateMigrationAction> var2, @NotNull Continuation<? super Unit> var3);
}

