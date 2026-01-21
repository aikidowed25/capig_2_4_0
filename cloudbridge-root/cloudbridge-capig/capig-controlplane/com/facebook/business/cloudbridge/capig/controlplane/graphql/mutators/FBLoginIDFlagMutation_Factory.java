/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager
 *  com.facebook.business.cloudbridge.controlplane.account.user.UserManager
 *  com.facebook.business.cloudbridge.email.SMTPEmailService
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao
 *  com.facebook.business.cloudbridge.util.EnhanceAdvancedMatchingUtil
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.FBLoginIDFlagMutation;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager;
import com.facebook.business.cloudbridge.controlplane.account.user.UserManager;
import com.facebook.business.cloudbridge.email.SMTPEmailService;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao;
import com.facebook.business.cloudbridge.util.EnhanceAdvancedMatchingUtil;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class FBLoginIDFlagMutation_Factory
implements Factory<FBLoginIDFlagMutation> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<TenantAwareConfigDao> configDaoProvider;
    private final Provider<EnhanceAdvancedMatchingUtil> enhanceAdvancedMatchingUtilProvider;
    private final Provider<UserManager> userManagerProvider;
    private final Provider<TenantManager> tenantManagerProvider;
    private final Provider<SMTPEmailService> smtpEmailServiceProvider;

    public FBLoginIDFlagMutation_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<TenantAwareConfigDao> configDaoProvider, Provider<EnhanceAdvancedMatchingUtil> enhanceAdvancedMatchingUtilProvider, Provider<UserManager> userManagerProvider, Provider<TenantManager> tenantManagerProvider, Provider<SMTPEmailService> smtpEmailServiceProvider) {
        this.scopesProvider = scopesProvider;
        this.configDaoProvider = configDaoProvider;
        this.enhanceAdvancedMatchingUtilProvider = enhanceAdvancedMatchingUtilProvider;
        this.userManagerProvider = userManagerProvider;
        this.tenantManagerProvider = tenantManagerProvider;
        this.smtpEmailServiceProvider = smtpEmailServiceProvider;
    }

    public FBLoginIDFlagMutation get() {
        return FBLoginIDFlagMutation_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (TenantAwareConfigDao)this.configDaoProvider.get(), (EnhanceAdvancedMatchingUtil)this.enhanceAdvancedMatchingUtilProvider.get(), (UserManager)this.userManagerProvider.get(), (TenantManager)this.tenantManagerProvider.get(), (SMTPEmailService)this.smtpEmailServiceProvider.get());
    }

    public static FBLoginIDFlagMutation_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<TenantAwareConfigDao> configDaoProvider, Provider<EnhanceAdvancedMatchingUtil> enhanceAdvancedMatchingUtilProvider, Provider<UserManager> userManagerProvider, Provider<TenantManager> tenantManagerProvider, Provider<SMTPEmailService> smtpEmailServiceProvider) {
        return new FBLoginIDFlagMutation_Factory(scopesProvider, configDaoProvider, enhanceAdvancedMatchingUtilProvider, userManagerProvider, tenantManagerProvider, smtpEmailServiceProvider);
    }

    public static FBLoginIDFlagMutation newInstance(CloudBridgeScopes scopes, TenantAwareConfigDao configDao, EnhanceAdvancedMatchingUtil enhanceAdvancedMatchingUtil, UserManager userManager, TenantManager tenantManager, SMTPEmailService smtpEmailService) {
        return new FBLoginIDFlagMutation(scopes, configDao, enhanceAdvancedMatchingUtil, userManager, tenantManager, smtpEmailService);
    }
}

