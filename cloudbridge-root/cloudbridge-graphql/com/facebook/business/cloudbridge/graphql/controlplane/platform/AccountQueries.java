/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.account.CurrentUserQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.account.PartnerQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.account.TenantQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.account.TenantSearchQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.account.TenantUsageQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.account.TenantsAccountIssuesQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.account.TenantsAccountStatusQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.account.TenantsQuery
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.graphql.controlplane.platform;

import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.CurrentUserQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.PartnerQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.TenantQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.TenantSearchQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.TenantUsageQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.TenantsAccountIssuesQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.TenantsAccountStatusQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.TenantsQuery;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001BG\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\u0002\u0010\u0012R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\"\u00a8\u0006#"}, d2={"Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/AccountQueries;", "", "partnerQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/PartnerQuery;", "tenantQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/TenantQuery;", "tenantUsageQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/TenantUsageQuery;", "currentUserQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/CurrentUserQuery;", "tenantsAccountStatusQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/TenantsAccountStatusQuery;", "tenantsAccountIssuesQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/TenantsAccountIssuesQuery;", "tenantSearchQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/TenantSearchQuery;", "tenantsQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/TenantsQuery;", "(Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/PartnerQuery;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/TenantQuery;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/TenantUsageQuery;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/CurrentUserQuery;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/TenantsAccountStatusQuery;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/TenantsAccountIssuesQuery;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/TenantSearchQuery;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/TenantsQuery;)V", "getCurrentUserQuery", "()Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/CurrentUserQuery;", "getPartnerQuery", "()Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/PartnerQuery;", "getTenantQuery", "()Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/TenantQuery;", "getTenantSearchQuery", "()Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/TenantSearchQuery;", "getTenantUsageQuery", "()Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/TenantUsageQuery;", "getTenantsAccountIssuesQuery", "()Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/TenantsAccountIssuesQuery;", "getTenantsAccountStatusQuery", "()Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/TenantsAccountStatusQuery;", "getTenantsQuery", "()Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/TenantsQuery;", "signals.cloudbridge.cloudbridge-root.cloudbridge-graphql.jar-java17"})
public final class AccountQueries {
    @NotNull
    private final PartnerQuery partnerQuery;
    @NotNull
    private final TenantQuery tenantQuery;
    @NotNull
    private final TenantUsageQuery tenantUsageQuery;
    @NotNull
    private final CurrentUserQuery currentUserQuery;
    @NotNull
    private final TenantsAccountStatusQuery tenantsAccountStatusQuery;
    @NotNull
    private final TenantsAccountIssuesQuery tenantsAccountIssuesQuery;
    @NotNull
    private final TenantSearchQuery tenantSearchQuery;
    @NotNull
    private final TenantsQuery tenantsQuery;

    @Inject
    public AccountQueries(@NotNull PartnerQuery partnerQuery, @NotNull TenantQuery tenantQuery, @NotNull TenantUsageQuery tenantUsageQuery, @NotNull CurrentUserQuery currentUserQuery, @NotNull TenantsAccountStatusQuery tenantsAccountStatusQuery, @NotNull TenantsAccountIssuesQuery tenantsAccountIssuesQuery, @NotNull TenantSearchQuery tenantSearchQuery, @NotNull TenantsQuery tenantsQuery) {
        Intrinsics.checkNotNullParameter((Object)partnerQuery, (String)"partnerQuery");
        Intrinsics.checkNotNullParameter((Object)tenantQuery, (String)"tenantQuery");
        Intrinsics.checkNotNullParameter((Object)tenantUsageQuery, (String)"tenantUsageQuery");
        Intrinsics.checkNotNullParameter((Object)currentUserQuery, (String)"currentUserQuery");
        Intrinsics.checkNotNullParameter((Object)tenantsAccountStatusQuery, (String)"tenantsAccountStatusQuery");
        Intrinsics.checkNotNullParameter((Object)tenantsAccountIssuesQuery, (String)"tenantsAccountIssuesQuery");
        Intrinsics.checkNotNullParameter((Object)tenantSearchQuery, (String)"tenantSearchQuery");
        Intrinsics.checkNotNullParameter((Object)tenantsQuery, (String)"tenantsQuery");
        this.partnerQuery = partnerQuery;
        this.tenantQuery = tenantQuery;
        this.tenantUsageQuery = tenantUsageQuery;
        this.currentUserQuery = currentUserQuery;
        this.tenantsAccountStatusQuery = tenantsAccountStatusQuery;
        this.tenantsAccountIssuesQuery = tenantsAccountIssuesQuery;
        this.tenantSearchQuery = tenantSearchQuery;
        this.tenantsQuery = tenantsQuery;
    }

    @NotNull
    public final PartnerQuery getPartnerQuery() {
        return this.partnerQuery;
    }

    @NotNull
    public final TenantQuery getTenantQuery() {
        return this.tenantQuery;
    }

    @NotNull
    public final TenantUsageQuery getTenantUsageQuery() {
        return this.tenantUsageQuery;
    }

    @NotNull
    public final CurrentUserQuery getCurrentUserQuery() {
        return this.currentUserQuery;
    }

    @NotNull
    public final TenantsAccountStatusQuery getTenantsAccountStatusQuery() {
        return this.tenantsAccountStatusQuery;
    }

    @NotNull
    public final TenantsAccountIssuesQuery getTenantsAccountIssuesQuery() {
        return this.tenantsAccountIssuesQuery;
    }

    @NotNull
    public final TenantSearchQuery getTenantSearchQuery() {
        return this.tenantSearchQuery;
    }

    @NotNull
    public final TenantsQuery getTenantsQuery() {
        return this.tenantsQuery;
    }
}

