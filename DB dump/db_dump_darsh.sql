DROP DATABASE IF EXISTS printbind;
CREATE DATABASE printbind;
USE printbind;


-- 1. Create user_info table first because other tables reference it
CREATE TABLE `user_info` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `active` bit(1) DEFAULT NULL,
  `created_date` datetime(6) DEFAULT NULL,
  `email` varchar(255) NOT NULL,
  `first_name` varchar(255) DEFAULT NULL,
  `last_modified_date` datetime(6) DEFAULT NULL,
  `last_name` varchar(255) DEFAULT NULL,
  `password` varchar(255) NOT NULL,
  `phone` varchar(255) DEFAULT NULL,
  `profile_image` longblob,
  `is_admin` boolean
  PRIMARY KEY (`id`),
  UNIQUE KEY `UKgnu0k8vv6ptioedbxbfsnan9g` (`email`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- 2. Create address table (references user_info)
CREATE TABLE `address` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `address_line1` varchar(255) DEFAULT NULL,
  `address_line2` varchar(255) DEFAULT NULL,
  `city` varchar(255) DEFAULT NULL,
  `country` varchar(255) DEFAULT NULL,
  `postcode` varchar(255) DEFAULT NULL,
  `state` varchar(255) DEFAULT NULL,
  `user_id` bigint DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FK_address_user` (`user_id`),
  CONSTRAINT `FK_address_user` FOREIGN KEY (`user_id`) REFERENCES `user_info` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- 3. Create categories table (since products reference it)
CREATE TABLE `categories` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `category_name` varchar(255) DEFAULT NULL,
  `created_date` datetime(6) DEFAULT NULL,
  `image` longblob,
  `item_count` int DEFAULT NULL,
  `updated_date` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- 4. Create products table (references categories)
CREATE TABLE `products` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `brand_name` varchar(255) DEFAULT NULL,
  `created_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `features_and_benefits` varchar(255) DEFAULT NULL,
  `product_image` longblob,
  `product_max_price` decimal(38,2) NOT NULL,
  `product_min_price` decimal(38,2) NOT NULL,
  `product_name` varchar(255) NOT NULL,
  `product_other_details` varchar(255) DEFAULT NULL,
  `size_chart` longblob,
  `updated_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `category_id` bigint DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FK_products_category` (`category_id`),
  CONSTRAINT `FK_products_category` FOREIGN KEY (`category_id`) REFERENCES `categories` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- 5. Create product_images table (references products)
CREATE TABLE `product_images` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `created_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `image_data` longblob NOT NULL,
  `image_name` varchar(255) DEFAULT NULL,
  `image_type` varchar(255) DEFAULT NULL,
  `is_primary` bit(1) NOT NULL,
  `updated_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `product_id` bigint NOT NULL,
  PRIMARY KEY (`id`),
  KEY `FK_product_images_product` (`product_id`),
  CONSTRAINT `FK_product_images_product` FOREIGN KEY (`product_id`) REFERENCES `products` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- 6. Create product_rating table (references user_info and products)
CREATE TABLE `product_rating` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `created_date` datetime(6) NOT NULL,
  `product_id` bigint NOT NULL,
  `rating` int NOT NULL,
  `review` text,
  `updated_date` datetime(6) NOT NULL,
  `user_id` bigint NOT NULL,
  PRIMARY KEY (`id`),
  KEY `FK_product_rating_user` (`user_id`),
  KEY `FK_product_rating_product` (`product_id`),
  CONSTRAINT `FK_product_rating_user` FOREIGN KEY (`user_id`) REFERENCES `user_info` (`id`),
  CONSTRAINT `FK_product_rating_product` FOREIGN KEY (`product_id`) REFERENCES `products` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- 7. Create app_rating table (references user_info)
CREATE TABLE `app_rating` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `created_date` datetime(6) DEFAULT NULL,
  `message` varchar(255) DEFAULT NULL,
  `star` int DEFAULT NULL,
  `user_id` bigint DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FK_app_rating_user` (`user_id`),
  CONSTRAINT `FK_app_rating_user` FOREIGN KEY (`user_id`) REFERENCES `user_info` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- 8. Create notifications table
CREATE TABLE `notifications` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `date` datetime(6) NOT NULL,
  `image` longblob,
  `status` enum('HOT','NEW','NONE') DEFAULT NULL,
  `subtitle` varchar(255) DEFAULT NULL,
  `title` varchar(255) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- 9. Create image_file table
CREATE TABLE `image_file` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `image_data` varbinary(255) DEFAULT NULL,
  `name` varchar(255) DEFAULT NULL,
  `type` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;




INSERT INTO printbind.user_info (`active`, `created_date`, `email`, `first_name`, `last_modified_date`, `last_name`, `password`, `phone`, `profile_image`)
VALUES
(1, NOW(), 'john.doe@example.com', 'John', NOW(), 'Doe', 'password123', '1234567890', 'iVBORw0KGgoAAAANSUhEUgAAAAoAAAAKCAYAAACNMs+9AAAAFUlEQVR42mP8z8BQz0AEYBxVSF+FABJADveWkH6oAAAAAElFTkSuQmCC'),
(1, NOW(), 'jane.smith@example.com', 'Jane', NOW(), 'Smith', 'password456', '9876543210', 'iVBORw0KGgoAAAANSUhEUgAAAAoAAAAKCAYAAACNMs+9AAAAFUlEQVR42mP8z8BQz0AEYBxVSF+FABJADveWkH6oAAAAAElFTkSuQmCC');


INSERT INTO printbind.address (`address_line1`, `address_line2`, `city`, `country`, `postcode`, `state`, `user_id`)
VALUES 
('123 Main St', 'Apt 4B', 'New York', 'USA', '10001', 'NY', 1),
('456 Oak St', NULL, 'Los Angeles', 'USA', '90001', 'CA', 2);


INSERT INTO printbind.categories (`category_name`, `created_date`, `image`, `item_count`, `updated_date`)
VALUES 
('Electronics', NOW(), 'iVBORw0KGgoAAAANSUhEUgAAAAoAAAAKCAYAAACNMs+9AAAAFUlEQVR42mP8z8BQz0AEYBxVSF+FABJADveWkH6oAAAAAElFTkSuQmCC', 10, NOW()),
('Clothing', NOW(), 'iVBORw0KGgoAAAANSUhEUgAAAAoAAAAKCAYAAACNMs+9AAAAFUlEQVR42mP8z8BQz0AEYBxVSF+FABJADveWkH6oAAAAAElFTkSuQmCC', 15, NOW());


INSERT INTO printbind.products (`brand_name`, `created_date`, `features_and_benefits`, `product_image`, `product_max_price`, `product_min_price`, `product_name`, `product_other_details`, `size_chart`, `updated_date`, `category_id`)
VALUES 
('Apple', NOW(), 'High quality smartphone', NULL, 1200.00, 999.99, 'iPhone 14', 'Latest model', NULL, NOW(), 1),
('Nike', NOW(), 'Comfortable running shoes', NULL, 150.00, 99.99, 'Nike Air Max', 'Best for sports', NULL, NOW(), 2);


INSERT INTO printbind.product_images (`created_date`, `image_data`, `image_name`, `image_type`, `is_primary`, `updated_date`, `product_id`)
VALUES 
(NOW(), 'iVBORw0KGgoAAAANSUhEUgAAAAoAAAAKCAYAAACNMs+9AAAAFUlEQVR42mP8z8BQz0AEYBxVSF+FABJADveWkH6oAAAAAElFTkSuQmCC', 'iphone_image.jpg', 'image/png', 1, NOW(), 1),
(NOW(), 'iVBORw0KGgoAAAANSUhEUgAAAAoAAAAKCAYAAACNMs+9AAAAFUlEQVR42mP8z8BQz0AEYBxVSF+FABJADveWkH6oAAAAAElFTkSuQmCC', 'nike_shoes.jpg', 'image/png', 1, NOW(), 2);


INSERT INTO printbind.product_rating (`created_date`, `product_id`, `rating`, `review`, `updated_date`, `user_id`)
VALUES 
(NOW(), 1, 5, 'Amazing phone!', NOW(), 1),
(NOW(), 2, 4, 'Very comfortable shoes.', NOW(), 2);


INSERT INTO printbind.app_rating (`created_date`, `message`, `star`, `user_id`)
VALUES 
(NOW(), 'Great app experience!', 5, 1),
(NOW(), 'Needs some improvements.', 3, 2);


INSERT INTO printbind.notifications (`date`, `image`, `status`, `subtitle`, `title`)
VALUES 
(NOW(), NULL, 'HOT', 'Latest iPhone released', 'iPhone 14 Available!'),
(NOW(), NULL, 'NEW', 'New collection available', 'Nike Shoes Discount!');


INSERT INTO printbind.image_file (`image_data`, `name`, `type`)
VALUES 
('iVBORw0KGgoAAAANSUhEUgAAAAoAAAAKCAYAAACNMs+9AAAAFUlEQVR42mP8z8BQz0AEYBxVSF+FABJADveWkH6oAAAAAElFTkSuQmCC', 'logo.jpg', 'image/png'),
('iVBORw0KGgoAAAANSUhEUgAAAAoAAAAKCAYAAACNMs+9AAAAFUlEQVR42mP8z8BQz0AEYBxVSF+FABJADveWkH6oAAAAAElFTkSuQmCC', 'logoone.jpg', 'image/png');

