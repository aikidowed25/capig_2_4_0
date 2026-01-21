/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.UserMigrationConfigAccessPattern
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.config.access.inframigration;

import com.facebook.business.cloudbridge.config.access.UserMigrationConfigAccessPattern;
import com.facebook.business.cloudbridge.config.access.inframigration.UserMigrationConfigDbDaoImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class UserMigrationConfigDbDaoImpl_Factory
implements Factory<UserMigrationConfigDbDaoImpl> {
    private final Provider<UserMigrationConfigAccessPattern> userMigrationConfigAccessPatternProvider;

    public UserMigrationConfigDbDaoImpl_Factory(Provider<UserMigrationConfigAccessPattern> userMigrationConfigAccessPatternProvider) {
        this.userMigrationConfigAccessPatternProvider = userMigrationConfigAccessPatternProvider;
    }

    public UserMigrationConfigDbDaoImpl get() {
        return UserMigrationConfigDbDaoImpl_Factory.newInstance((UserMigrationConfigAccessPattern)this.userMigrationConfigAccessPatternProvider.get());
    }

    public static UserMigrationConfigDbDaoImpl_Factory create(Provider<UserMigrationConfigAccessPattern> userMigrationConfigAccessPatternProvider) {
        return new UserMigrationConfigDbDaoImpl_Factory(userMigrationConfigAccessPatternProvider);
    }

    public static UserMigrationConfigDbDaoImpl newInstance(UserMigrationConfigAccessPattern userMigrationConfigAccessPattern) {
        return new UserMigrationConfigDbDaoImpl(userMigrationConfigAccessPattern);
    }
}

