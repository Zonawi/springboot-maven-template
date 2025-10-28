CREATE TABLE `tb_users` (
                            `id` bigint NOT NULL AUTO_INCREMENT,
                            `user_name` varchar(50) DEFAULT NULL,
                            `phone` varchar(255) DEFAULT NULL,
                            `version` int DEFAULT NULL,
                            PRIMARY KEY (`id` DESC)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci