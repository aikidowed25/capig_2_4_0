/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.AuthzEngine
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager
 *  com.facebook.business.cloudbridge.controlplane.account.user.UserManager
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.email.SMTPEmailService
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.mutators.account;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager;
import com.facebook.business.cloudbridge.controlplane.account.user.UserManager;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.email.SMTPEmailService;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.AccountUtils;
import com.facebook.business.cloudbridge.hub.graphql.mutators.account.UserMutations;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class UserMutations_Factory
implements Factory<UserMutations> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<TenantManager> tenantManagerProvider;
    private final Provider<UserManager> userManagerProvider;
    private final Provider<AuthzEngine> authzEngineProvider;
    private final Provider<AccountUtils> accountUtilsProvider;
    private final Provider<ConfigAccessor> configAccessorProvider;
    private final Provider<DomainHelper> domainHelperProvider;
    private final Provider<SMTPEmailService> smtpEmailServiceProvider;

    public UserMutations_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<TenantManager> tenantManagerProvider, Provider<UserManager> userManagerProvider, Provider<AuthzEngine> authzEngineProvider, Provider<AccountUtils> accountUtilsProvider, Provider<ConfigAccessor> configAccessorProvider, Provider<DomainHelper> domainHelperProvider, Provider<SMTPEmailService> smtpEmailServiceProvider) {
        this.scopesProvider = scopesProvider;
        this.tenantManagerProvider = tenantManagerProvider;
        this.userManagerProvider = userManagerProvider;
        this.authzEngineProvider = authzEngineProvider;
        this.accountUtilsProvider = accountUtilsProvider;
        this.configAccessorProvider = configAccessorProvider;
        this.domainHelperProvider = domainHelperProvider;
        this.smtpEmailServiceProvider = smtpEmailServiceProvider;
    }

    public UserMutations get() {
        return UserMutations_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (TenantManager)this.tenantManagerProvider.get(), (UserManager)this.userManagerProvider.get(), (AuthzEngine)this.authzEngineProvider.get(), (AccountUtils)this.accountUtilsProvider.get(), (ConfigAccessor)this.configAccessorProvider.get(), (DomainHelper)this.domainHelperProvider.get(), (SMTPEmailService)this.smtpEmailServiceProvider.get());
    }

    public static UserMutations_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<TenantManager> tenantManagerProvider, Provider<UserManager> userManagerProvider, Provider<AuthzEngine> authzEngineProvider, Provider<AccountUtils> accountUtilsProvider, Provider<ConfigAccessor> configAccessorProvider, Provider<DomainHelper> domainHelperProvider, Provider<SMTPEmailService> smtpEmailServiceProvider) {
        return new UserMutations_Factory(scopesProvider, tenantManagerProvider, userManagerProvider, authzEngineProvider, accountUtilsProvider, configAccessorProvider, domainHelperProvider, smtpEmailServiceProvider);
    }

    public static UserMutations newInstance(CloudBridgeScopes scopes, TenantManager tenantManager, UserManager userManager, AuthzEngine authzEngine, AccountUtils accountUtils, ConfigAccessor configAccessor, DomainHelper domainHelper, SMTPEmailService smtpEmailService) {
        return new UserMutations(scopes, tenantManager, userManager, authzEngine, accountUtils, configAccessor, domainHelper, smtpEmailService);
    }
}

