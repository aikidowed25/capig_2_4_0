/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.daos.interfaces;

import com.facebook.business.audience.dos.AudienceRuleDO;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H&J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\u0005H&J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\u0005H&J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001a\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\nH&J\u0018\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015H&\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/audience/daos/interfaces/AudienceRuleDao;", "", "decrementNumRecords", "", "ruleId", "", "delta", "", "findAllByStoreId", "", "Lcom/facebook/business/audience/dos/AudienceRuleDO;", "storeId", "findAllByTenantId", "tenantId", "findRuleById", "incrementNumRecords", "remove", "saveOrUpdate", "audienceRuleDO", "setNumRecords", "numRecords", "", "signals.cloudbridge.v2.audience.jar-java17"})
public interface AudienceRuleDao {
    @NotNull
    public AudienceRuleDO saveOrUpdate(@NotNull AudienceRuleDO var1);

    @Nullable
    public AudienceRuleDO findRuleById(@NotNull String var1);

    @NotNull
    public List<AudienceRuleDO> findAllByTenantId(@NotNull String var1);

    @NotNull
    public List<AudienceRuleDO> findAllByStoreId(@NotNull String var1);

    public void remove(@NotNull String var1);

    public void incrementNumRecords(@NotNull String var1, int var2);

    public void decrementNumRecords(@NotNull String var1, int var2);

    public void setNumRecords(@NotNull String var1, long var2);

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public static final class DefaultImpls {
        public static /* synthetic */ void incrementNumRecords$default(AudienceRuleDao audienceRuleDao, String string, int n, int n2, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementNumRecords");
            }
            if ((n2 & 2) != 0) {
                n = 1;
            }
            audienceRuleDao.incrementNumRecords(string, n);
        }

        public static /* synthetic */ void decrementNumRecords$default(AudienceRuleDao audienceRuleDao, String string, int n, int n2, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementNumRecords");
            }
            if ((n2 & 2) != 0) {
                n = 1;
            }
            audienceRuleDao.decrementNumRecords(string, n);
        }
    }
}

