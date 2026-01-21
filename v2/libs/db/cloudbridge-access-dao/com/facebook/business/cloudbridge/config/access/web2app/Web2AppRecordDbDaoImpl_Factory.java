/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.Web2AppRecordAccessPatterns
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.config.access.web2app;

import com.facebook.business.cloudbridge.config.access.Web2AppRecordAccessPatterns;
import com.facebook.business.cloudbridge.config.access.web2app.Web2AppRecordDbDaoImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class Web2AppRecordDbDaoImpl_Factory
implements Factory<Web2AppRecordDbDaoImpl> {
    private final Provider<Web2AppRecordAccessPatterns> web2AppRecordAccessPatternsProvider;

    public Web2AppRecordDbDaoImpl_Factory(Provider<Web2AppRecordAccessPatterns> web2AppRecordAccessPatternsProvider) {
        this.web2AppRecordAccessPatternsProvider = web2AppRecordAccessPatternsProvider;
    }

    public Web2AppRecordDbDaoImpl get() {
        return Web2AppRecordDbDaoImpl_Factory.newInstance((Web2AppRecordAccessPatterns)this.web2AppRecordAccessPatternsProvider.get());
    }

    public static Web2AppRecordDbDaoImpl_Factory create(Provider<Web2AppRecordAccessPatterns> web2AppRecordAccessPatternsProvider) {
        return new Web2AppRecordDbDaoImpl_Factory(web2AppRecordAccessPatternsProvider);
    }

    public static Web2AppRecordDbDaoImpl newInstance(Web2AppRecordAccessPatterns web2AppRecordAccessPatterns) {
        return new Web2AppRecordDbDaoImpl(web2AppRecordAccessPatterns);
    }
}

