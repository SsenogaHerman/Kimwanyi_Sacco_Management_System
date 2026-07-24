package com.kimwanyi.sacco.common.util;

import com.kimwanyi.sacco.admin.entity.Admin;
import com.kimwanyi.sacco.common.converter.TransactionTypeConverter;
import com.kimwanyi.sacco.loan.entity.Loan;
import com.kimwanyi.sacco.loan.entity.LoanApplication;
import com.kimwanyi.sacco.loan.entity.LoanRepayment;
import com.kimwanyi.sacco.member.entity.Member;
import com.kimwanyi.sacco.member.entity.MembershipApplication;
import com.kimwanyi.sacco.savings.entity.SavingsAccount;
import com.kimwanyi.sacco.savings.entity.SavingsTransaction;
import org.hibernate.SessionFactory;
import org.hibernate.jpa.HibernatePersistenceConfiguration;
import org.hibernate.tool.schema.Action;

public final class HibernateUtil {

    private static final SessionFactory SESSION_FACTORY;

    static {
        SESSION_FACTORY = new HibernatePersistenceConfiguration("sacco")
                .managedClasses(
                        Admin.class,
                        Member.class,
                        MembershipApplication.class,
                        SavingsAccount.class,
                        SavingsTransaction.class,
                        TransactionTypeConverter.class,
                        Loan.class,
                        LoanApplication.class,
                        LoanRepayment.class
                )
                .jdbcUrl("jdbc:mysql://localhost:3306/Sacco")
                .jdbcCredentials("root", "")
                .schemaToolingAction(Action.UPDATE)
                .showSql(true, true, true)
                .createEntityManagerFactory()
                .unwrap(SessionFactory.class);
    }

    private HibernateUtil() {
    }

    public static SessionFactory getSessionFactory() {
        return SESSION_FACTORY;
    }

    public static void shutdown() {
        if (SESSION_FACTORY != null && !SESSION_FACTORY.isClosed()) {
            SESSION_FACTORY.close();
        }
    }
}
