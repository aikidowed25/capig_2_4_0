/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.email.SMTPEmailService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.controlplane.account.user;

import com.facebook.business.cloudbridge.controlplane.account.management.AccountManagementService;
import com.facebook.business.cloudbridge.controlplane.account.user.UserManager;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.email.SMTPEmailService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import java.time.Clock;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class UserManager_Factory
implements Factory<UserManager> {
    private final Provider<AccountManagementService> accountManagerProvider;
    private final Provider<DomainHelper> domainHelperProvider;
    private final Provider<Clock> clockProvider;
    private final Provider<SMTPEmailService> smtpEmailServiceProvider;

    public UserManager_Factory(Provider<AccountManagementService> accountManagerProvider, Provider<DomainHelper> domainHelperProvider, Provider<Clock> clockProvider, Provider<SMTPEmailService> smtpEmailServiceProvider) {
        this.accountManagerProvider = accountManagerProvider;
        this.domainHelperProvider = domainHelperProvider;
        this.clockProvider = clockProvider;
        this.smtpEmailServiceProvider = smtpEmailServiceProvider;
    }

    public UserManager get() {
        return UserManager_Factory.newInstance((AccountManagementService)this.accountManagerProvider.get(), (DomainHelper)this.domainHelperProvider.get(), (Clock)this.clockProvider.get(), (SMTPEmailService)this.smtpEmailServiceProvider.get());
    }

    public static UserManager_Factory create(Provider<AccountManagementService> accountManagerProvider, Provider<DomainHelper> domainHelperProvider, Provider<Clock> clockProvider, Provider<SMTPEmailService> smtpEmailServiceProvider) {
        return new UserManager_Factory(accountManagerProvider, domainHelperProvider, clockProvider, smtpEmailServiceProvider);
    }

    public static UserManager newInstance(AccountManagementService accountManager, DomainHelper domainHelper, Clock clock, SMTPEmailService smtpEmailService) {
        return new UserManager(accountManager, domainHelper, clock, smtpEmailService);
    }
}

