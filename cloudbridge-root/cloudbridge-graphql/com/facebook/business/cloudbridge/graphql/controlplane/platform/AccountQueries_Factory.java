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
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.graphql.controlplane.platform;

import com.facebook.business.cloudbridge.graphql.controlplane.platform.AccountQueries;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.CurrentUserQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.PartnerQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.TenantQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.TenantSearchQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.TenantUsageQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.TenantsAccountIssuesQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.TenantsAccountStatusQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.TenantsQuery;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AccountQueries_Factory
implements Factory<AccountQueries> {
    private final Provider<PartnerQuery> partnerQueryProvider;
    private final Provider<TenantQuery> tenantQueryProvider;
    private final Provider<TenantUsageQuery> tenantUsageQueryProvider;
    private final Provider<CurrentUserQuery> currentUserQueryProvider;
    private final Provider<TenantsAccountStatusQuery> tenantsAccountStatusQueryProvider;
    private final Provider<TenantsAccountIssuesQuery> tenantsAccountIssuesQueryProvider;
    private final Provider<TenantSearchQuery> tenantSearchQueryProvider;
    private final Provider<TenantsQuery> tenantsQueryProvider;

    public AccountQueries_Factory(Provider<PartnerQuery> partnerQueryProvider, Provider<TenantQuery> tenantQueryProvider, Provider<TenantUsageQuery> tenantUsageQueryProvider, Provider<CurrentUserQuery> currentUserQueryProvider, Provider<TenantsAccountStatusQuery> tenantsAccountStatusQueryProvider, Provider<TenantsAccountIssuesQuery> tenantsAccountIssuesQueryProvider, Provider<TenantSearchQuery> tenantSearchQueryProvider, Provider<TenantsQuery> tenantsQueryProvider) {
        this.partnerQueryProvider = partnerQueryProvider;
        this.tenantQueryProvider = tenantQueryProvider;
        this.tenantUsageQueryProvider = tenantUsageQueryProvider;
        this.currentUserQueryProvider = currentUserQueryProvider;
        this.tenantsAccountStatusQueryProvider = tenantsAccountStatusQueryProvider;
        this.tenantsAccountIssuesQueryProvider = tenantsAccountIssuesQueryProvider;
        this.tenantSearchQueryProvider = tenantSearchQueryProvider;
        this.tenantsQueryProvider = tenantsQueryProvider;
    }

    public AccountQueries get() {
        return AccountQueries_Factory.newInstance((PartnerQuery)this.partnerQueryProvider.get(), (TenantQuery)this.tenantQueryProvider.get(), (TenantUsageQuery)this.tenantUsageQueryProvider.get(), (CurrentUserQuery)this.currentUserQueryProvider.get(), (TenantsAccountStatusQuery)this.tenantsAccountStatusQueryProvider.get(), (TenantsAccountIssuesQuery)this.tenantsAccountIssuesQueryProvider.get(), (TenantSearchQuery)this.tenantSearchQueryProvider.get(), (TenantsQuery)this.tenantsQueryProvider.get());
    }

    public static AccountQueries_Factory create(Provider<PartnerQuery> partnerQueryProvider, Provider<TenantQuery> tenantQueryProvider, Provider<TenantUsageQuery> tenantUsageQueryProvider, Provider<CurrentUserQuery> currentUserQueryProvider, Provider<TenantsAccountStatusQuery> tenantsAccountStatusQueryProvider, Provider<TenantsAccountIssuesQuery> tenantsAccountIssuesQueryProvider, Provider<TenantSearchQuery> tenantSearchQueryProvider, Provider<TenantsQuery> tenantsQueryProvider) {
        return new AccountQueries_Factory(partnerQueryProvider, tenantQueryProvider, tenantUsageQueryProvider, currentUserQueryProvider, tenantsAccountStatusQueryProvider, tenantsAccountIssuesQueryProvider, tenantSearchQueryProvider, tenantsQueryProvider);
    }

    public static AccountQueries newInstance(PartnerQuery partnerQuery, TenantQuery tenantQuery, TenantUsageQuery tenantUsageQuery, CurrentUserQuery currentUserQuery, TenantsAccountStatusQuery tenantsAccountStatusQuery, TenantsAccountIssuesQuery tenantsAccountIssuesQuery, TenantSearchQuery tenantSearchQuery, TenantsQuery tenantsQuery) {
        return new AccountQueries(partnerQuery, tenantQuery, tenantUsageQuery, currentUserQuery, tenantsAccountStatusQuery, tenantsAccountIssuesQuery, tenantSearchQuery, tenantsQuery);
    }
}

