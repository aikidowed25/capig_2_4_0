/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.common.EntityPage
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.inframigration;

import com.facebook.business.cloudbridge.common.EntityPage;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.InfraMigrationStatusDTO;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.TenantBackupsDTO;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.TenantMigrationStatusDTO;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006J4\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005H\u00a6@\u00a2\u0006\u0002\u0010\rJ\u001e\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0010J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationJobDetailsService;", "", "getMigrationStatus", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/InfraMigrationStatusDTO;", "migrationId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMigrationTenantStatuses", "Lcom/facebook/business/cloudbridge/common/EntityPage;", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/TenantMigrationStatusDTO;", "pageLimit", "", "exclusiveStartKey", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTenantMigrationStatus", "tenantId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tenantBackups", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/TenantBackupsDTO;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public interface InfraMigrationJobDetailsService {
    @Nullable
    public Object getMigrationStatus(@NotNull String var1, @NotNull Continuation<? super InfraMigrationStatusDTO> var2);

    @Nullable
    public Object tenantBackups(@NotNull String var1, @NotNull Continuation<? super TenantBackupsDTO> var2);

    @Nullable
    public Object getTenantMigrationStatus(@NotNull String var1, @NotNull String var2, @NotNull Continuation<? super TenantMigrationStatusDTO> var3);

    @Nullable
    public Object getMigrationTenantStatuses(@NotNull String var1, @Nullable Integer var2, @Nullable String var3, @NotNull Continuation<? super EntityPage<TenantMigrationStatusDTO>> var4);

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public static final class DefaultImpls {
        public static /* synthetic */ Object getMigrationTenantStatuses$default(InfraMigrationJobDetailsService infraMigrationJobDetailsService, String string, Integer n, String string2, Continuation continuation, int n2, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMigrationTenantStatuses");
            }
            if ((n2 & 2) != 0) {
                n = null;
            }
            if ((n2 & 4) != 0) {
                string2 = null;
            }
            return infraMigrationJobDetailsService.getMigrationTenantStatuses(string, n, string2, (Continuation<? super EntityPage<TenantMigrationStatusDTO>>)continuation);
        }
    }
}

