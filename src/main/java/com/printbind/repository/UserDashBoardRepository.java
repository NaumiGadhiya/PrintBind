package com.printbind.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserDashBoardRepository extends JpaRepository<com.printbind.model.UserInfo, Long> {

    @Query(value = "SELECT is_admin FROM printbind.user_info WHERE id = :userId", nativeQuery = true)
    Optional<Integer> findIsAdminByUserId(@Param("userId") Long userId);

    @Query(value = """
            SELECT
                    'Total Orders' AS title, COUNT(*) AS count,
                    (SELECT COUNT(*) FROM printbind.orders WHERE created_at BETWEEN DATE_SUB(CURDATE(), INTERVAL WEEKDAY(CURDATE()) DAY) AND CURDATE()) AS currentWeek,
                    (SELECT COUNT(*) FROM printbind.orders WHERE created_at BETWEEN DATE_SUB(CURDATE(), INTERVAL WEEKDAY(CURDATE()) + 7 DAY) AND DATE_SUB(CURDATE(), INTERVAL WEEKDAY(CURDATE()) + 1 DAY)) AS lastWeek,
                    (SELECT COUNT(*) FROM printbind.orders WHERE created_at = DATE_SUB(CURDATE(), INTERVAL 1 DAY)) AS yesterday
                FROM printbind.orders
                UNION ALL
                SELECT
                    'Total Revenue' AS title, SUM(order_amount) AS count,
                    (SELECT SUM(order_amount) FROM printbind.orders WHERE created_at BETWEEN DATE_SUB(CURDATE(), INTERVAL WEEKDAY(CURDATE()) DAY) AND CURDATE()) AS currentWeek,
                    (SELECT SUM(order_amount) FROM printbind.orders WHERE created_at BETWEEN DATE_SUB(CURDATE(), INTERVAL WEEKDAY(CURDATE()) + 7 DAY) AND DATE_SUB(CURDATE(), INTERVAL WEEKDAY(CURDATE()) + 1 DAY)) AS lastWeek,
                    (SELECT SUM(order_amount) FROM printbind.orders WHERE created_at = DATE_SUB(CURDATE(), INTERVAL 1 DAY)) AS yesterday
                FROM printbind.orders
                UNION ALL
                SELECT
                    'Pending Orders' AS title, COUNT(*) AS count,
                    (SELECT COUNT(*) FROM printbind.orders WHERE status = 'PENDING' AND created_at BETWEEN DATE_SUB(CURDATE(), INTERVAL WEEKDAY(CURDATE()) DAY) AND CURDATE()) AS currentWeek,
                    (SELECT COUNT(*) FROM printbind.orders WHERE status = 'PENDING' AND created_at BETWEEN DATE_SUB(CURDATE(), INTERVAL WEEKDAY(CURDATE()) + 7 DAY) AND DATE_SUB(CURDATE(), INTERVAL WEEKDAY(CURDATE()) + 1 DAY)) AS lastWeek,
                    (SELECT COUNT(*) FROM printbind.orders WHERE status = 'PENDING' AND created_at = DATE_SUB(CURDATE(), INTERVAL 1 DAY)) AS yesterday
                FROM printbind.orders
                UNION ALL
                SELECT
                    'Active Users' AS title, COUNT(*) AS count,
                    (SELECT COUNT(*) FROM printbind.users) AS currentWeek,
                    (SELECT COUNT(*) FROM printbind.users) AS lastWeek,
                    (SELECT COUNT(*) FROM printbind.users) AS yesterday
                FROM printbind.users;
    """, nativeQuery = true)
    List<Object[]> getDashboardStats();

}
