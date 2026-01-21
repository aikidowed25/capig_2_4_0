/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.budget.BudgetService
 *  com.facebook.business.cloudbridge.budget.CostService
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.email.SMTPEmailService
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.ext.auth.authentication.AuthenticationProvider
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.controlplane.account;

import com.facebook.business.cloudbridge.budget.BudgetService;
import com.facebook.business.cloudbridge.budget.CostService;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.AccountAuth;
import com.facebook.business.cloudbridge.controlplane.account.AccountAuthHandlers;
import com.facebook.business.cloudbridge.controlplane.account.management.AccountManagementService;
import com.facebook.business.cloudbridge.controlplane.account.services.AccountService;
import com.facebook.business.cloudbridge.controlplane.account.user.UserManager;
import com.facebook.business.cloudbridge.controlplane.account.user.admin.BootstrapSystemAdminService;
import com.facebook.business.cloudbridge.email.SMTPEmailService;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.ext.auth.authentication.AuthenticationProvider;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AccountAuth_Factory
implements Factory<AccountAuth> {
    private final Provider<AccountAuthHandlers> accountAuthHandlersProvider;
    private final Provider<AuthenticationProvider> authenticatorProvider;
    private final Provider<ConfigAccessor> configAccessorProvider;
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<AccountManagementService> accountManagementServiceProvider;
    private final Provider<UserManager> userManagerProvider;
    private final Provider<BootstrapSystemAdminService> bootstrapSystemAdminServiceProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<BudgetService> budgetServiceProvider;
    private final Provider<CostService> costServiceProvider;
    private final Provider<SMTPEmailService> smtpEmailServiceProvider;
    private final Provider<AccountService> accountServiceProvider;

    public AccountAuth_Factory(Provider<AccountAuthHandlers> accountAuthHandlersProvider, Provider<AuthenticationProvider> authenticatorProvider, Provider<ConfigAccessor> configAccessorProvider, Provider<CloudBridgeScopes> scopesProvider, Provider<AccountManagementService> accountManagementServiceProvider, Provider<UserManager> userManagerProvider, Provider<BootstrapSystemAdminService> bootstrapSystemAdminServiceProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<BudgetService> budgetServiceProvider, Provider<CostService> costServiceProvider, Provider<SMTPEmailService> smtpEmailServiceProvider, Provider<AccountService> accountServiceProvider) {
        this.accountAuthHandlersProvider = accountAuthHandlersProvider;
        this.authenticatorProvider = authenticatorProvider;
        this.configAccessorProvider = configAccessorProvider;
        this.scopesProvider = scopesProvider;
        this.accountManagementServiceProvider = accountManagementServiceProvider;
        this.userManagerProvider = userManagerProvider;
        this.bootstrapSystemAdminServiceProvider = bootstrapSystemAdminServiceProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.budgetServiceProvider = budgetServiceProvider;
        this.costServiceProvider = costServiceProvider;
        this.smtpEmailServiceProvider = smtpEmailServiceProvider;
        this.accountServiceProvider = accountServiceProvider;
    }

    public AccountAuth get() {
        return AccountAuth_Factory.newInstance((AccountAuthHandlers)this.accountAuthHandlersProvider.get(), (AuthenticationProvider)this.authenticatorProvider.get(), (ConfigAccessor)this.configAccessorProvider.get(), (CloudBridgeScopes)this.scopesProvider.get(), (AccountManagementService)this.accountManagementServiceProvider.get(), (UserManager)this.userManagerProvider.get(), (BootstrapSystemAdminService)this.bootstrapSystemAdminServiceProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (BudgetService)this.budgetServiceProvider.get(), (CostService)this.costServiceProvider.get(), (SMTPEmailService)this.smtpEmailServiceProvider.get(), (AccountService)this.accountServiceProvider.get());
    }

    public static AccountAuth_Factory create(Provider<AccountAuthHandlers> accountAuthHandlersProvider, Provider<AuthenticationProvider> authenticatorProvider, Provider<ConfigAccessor> configAccessorProvider, Provider<CloudBridgeScopes> scopesProvider, Provider<AccountManagementService> accountManagementServiceProvider, Provider<UserManager> userManagerProvider, Provider<BootstrapSystemAdminService> bootstrapSystemAdminServiceProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<BudgetService> budgetServiceProvider, Provider<CostService> costServiceProvider, Provider<SMTPEmailService> smtpEmailServiceProvider, Provider<AccountService> accountServiceProvider) {
        return new AccountAuth_Factory(accountAuthHandlersProvider, authenticatorProvider, configAccessorProvider, scopesProvider, accountManagementServiceProvider, userManagerProvider, bootstrapSystemAdminServiceProvider, clusterMetadataProvider, budgetServiceProvider, costServiceProvider, smtpEmailServiceProvider, accountServiceProvider);
    }

    public static AccountAuth newInstance(AccountAuthHandlers accountAuthHandlers, AuthenticationProvider authenticator, ConfigAccessor configAccessor, CloudBridgeScopes scopes, AccountManagementService accountManagementService, UserManager userManager, BootstrapSystemAdminService bootstrapSystemAdminService, ClusterMetadata clusterMetadata, BudgetService budgetService, CostService costService, SMTPEmailService smtpEmailService, AccountService accountService) {
        return new AccountAuth(accountAuthHandlers, authenticator, configAccessor, scopes, accountManagementService, userManager, bootstrapSystemAdminService, clusterMetadata, budgetService, costService, smtpEmailService, accountService);
    }
}

