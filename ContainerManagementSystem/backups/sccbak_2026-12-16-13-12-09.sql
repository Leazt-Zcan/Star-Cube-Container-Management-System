-- MySQL dump 10.13  Distrib 9.7.1, for Linux (x86_64)
--
-- Host: localhost    Database: StarCubeContainers
-- ------------------------------------------------------
-- Server version	9.7.1

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Current Database: `StarCubeContainers`
--

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `StarCubeContainers` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;

USE `StarCubeContainers`;

--
-- Table structure for table `backup_log`
--

DROP TABLE IF EXISTS `backup_log`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `backup_log` (
  `backup_id` int NOT NULL AUTO_INCREMENT,
  `user_id` int NOT NULL,
  `file_path` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `backup_date` datetime NOT NULL,
  PRIMARY KEY (`backup_id`),
  KEY `user_id` (`user_id`),
  CONSTRAINT `backup_log_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `backup_log`
--

LOCK TABLES `backup_log` WRITE;
/*!40000 ALTER TABLE `backup_log` DISABLE KEYS */;
INSERT INTO `backup_log` VALUES (1,1,'/home/leazt/Documents/ITS1066_Coursework/ContainerManagementSystem/backups/sccbak_2026-12-16-13-05-00.sql','RESTORE SUCCESS','2026-12-16 13:05:47'),(2,1,'/home/leazt/Documents/ITS1066_Coursework/ContainerManagementSystem/backups/sccbak_2026-12-16-13-12-06.sql','SUCCESS','2026-12-16 13:12:06');
/*!40000 ALTER TABLE `backup_log` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `container_categories`
--

DROP TABLE IF EXISTS `container_categories`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `container_categories` (
  `category_id` int NOT NULL AUTO_INCREMENT,
  `category_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `size_ft` int NOT NULL,
  `container_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `description` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`category_id`)
) ENGINE=InnoDB AUTO_INCREMENT=36 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `container_categories`
--

LOCK TABLES `container_categories` WRITE;
/*!40000 ALTER TABLE `container_categories` DISABLE KEYS */;
INSERT INTO `container_categories` VALUES (6,'20ft Dry Storage',20,'Dry Storage','Fully enclosed, weatherproof'),(7,'40ft Dry Storage',40,'Dry Storage','Fully enclosed, weatherproof'),(8,'45ft Dry Storage',45,'Dry Storage','Fully enclosed, weatherproof'),(9,'20ft High Cube',20,'High Cube','30cm taller than standard'),(10,'40ft High Cube',40,'High Cube','30cm taller than standard'),(11,'45ft High Cube',45,'High Cube','30cm taller than standard'),(12,'20ft Flat Rack',20,'Flat Rack','Collapsible end walls'),(13,'40ft Flat Rack',40,'Flat Rack','Collapsible end walls'),(15,'20ft Open Top',20,'Open Top','Removable tarpaulin roof'),(16,'40ft Open Top',40,'Open Top','Removable tarpaulin roof'),(18,'20ft Open Side',20,'Open Side','Full-length side doors'),(19,'40ft Open Side',40,'Open Side','Full-length side doors'),(20,'45ft Open Side',45,'Open Side','Full-length side doors'),(21,'20ft Double Door',20,'Double Door','Doors on both ends'),(22,'40ft Double Door',40,'Double Door','Doors on both ends'),(24,'20ft Reefer',20,'Reefer','Active cooling, needs shore power'),(25,'40ft Reefer',40,'Reefer','Active cooling, needs shore power'),(26,'45ft Reefer',45,'Reefer','Active cooling, needs shore power'),(27,'20ft Tank',20,'Tank','Cylindrical tank in ISO frame'),(28,'40ft Tank',40,'Tank','Cylindrical tank in ISO frame'),(30,'20ft Flat Bed',20,'Flat Bed','No walls or roof'),(31,'40ft Flat Bed',40,'Flat Bed','No walls or roof'),(33,'20ft Ventilated',20,'Ventilated','Passive/active air circulation'),(34,'40ft Ventilated',40,'Ventilated','Passive/active air circulation');
/*!40000 ALTER TABLE `container_categories` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `containers`
--

DROP TABLE IF EXISTS `containers`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `containers` (
  `container_id` int NOT NULL AUTO_INCREMENT,
  `container_no` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `category_id` int NOT NULL,
  `location_id` int DEFAULT NULL,
  `po_id` int DEFAULT NULL,
  `condition_grade` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `purchase_cost` decimal(12,2) NOT NULL,
  `selling_price` decimal(12,2) NOT NULL,
  PRIMARY KEY (`container_id`),
  UNIQUE KEY `container_no` (`container_no`),
  KEY `category_id` (`category_id`),
  KEY `location_id` (`location_id`),
  KEY `po_id` (`po_id`),
  CONSTRAINT `containers_ibfk_1` FOREIGN KEY (`category_id`) REFERENCES `container_categories` (`category_id`),
  CONSTRAINT `containers_ibfk_2` FOREIGN KEY (`location_id`) REFERENCES `yard_locations` (`location_id`),
  CONSTRAINT `containers_ibfk_3` FOREIGN KEY (`po_id`) REFERENCES `purchase_orders` (`po_id`)
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `containers`
--

LOCK TABLES `containers` WRITE;
/*!40000 ALTER TABLE `containers` DISABLE KEYS */;
INSERT INTO `containers` VALUES (1,'SCC00000001',7,5,NULL,'New','Available',0.00,11000.00),(2,'SCC00000002',7,18,NULL,'New','Reserved',0.00,9700.00),(3,'SCC00000003',21,6,NULL,'One Trip','Available',0.00,3500.00),(4,'SCC00000004',10,8,NULL,'Multi Trip','Available',0.00,8600.00),(5,'SCC00000005',24,7,NULL,'New','Reserved',0.00,4000.00),(7,'SCC10005001',18,15,NULL,'New','Available',0.00,4200.00),(8,'SCC12345678',9,10,NULL,'One Trip','Available',0.00,4100.00),(9,'SCC10002000',24,6,NULL,'New','Available',0.00,3800.00),(10,'SCC80008000',7,9,NULL,'New','Available',0.00,10000.00),(11,'SCC20202020',30,11,NULL,'New','Reserved',0.00,4000.00),(12,'SCC20222022',30,12,NULL,'New','Reserved',0.00,4000.00);
/*!40000 ALTER TABLE `containers` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `customer_payments`
--

DROP TABLE IF EXISTS `customer_payments`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `customer_payments` (
  `payment_id` int NOT NULL AUTO_INCREMENT,
  `sale_id` int NOT NULL,
  `user_id` int NOT NULL,
  `amount` decimal(12,2) NOT NULL,
  `payment_method` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `payment_date` date NOT NULL,
  `reference_no` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  PRIMARY KEY (`payment_id`),
  KEY `sale_id` (`sale_id`),
  KEY `user_id` (`user_id`),
  CONSTRAINT `customer_payments_ibfk_1` FOREIGN KEY (`sale_id`) REFERENCES `sales` (`sale_id`),
  CONSTRAINT `customer_payments_ibfk_2` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `customer_payments`
--

LOCK TABLES `customer_payments` WRITE;
/*!40000 ALTER TABLE `customer_payments` DISABLE KEYS */;
/*!40000 ALTER TABLE `customer_payments` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `customers`
--

DROP TABLE IF EXISTS `customers`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `customers` (
  `customer_id` int NOT NULL AUTO_INCREMENT,
  `customer_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `company_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `email` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `phone` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `country` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  PRIMARY KEY (`customer_id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `customers`
--

LOCK TABLES `customers` WRITE;
/*!40000 ALTER TABLE `customers` DISABLE KEYS */;
INSERT INTO `customers` VALUES (1,'Ravindu Fernando','ABC (Pvt)Ltd','rnfernando@gmail.com','+94772469697','Wadduwa','Sri Lanka'),(2,'Kane Williamson','Coral Reef (Pvt)Ltd','kanewilliam@gmail.com','+94777666222','Colombo','Sri Lanka'),(3,'Ravindra Perera','Wayland (Pvt)Ltd','pereraravindra123@gmail.com','+94777232643','Galle','Sri Lanka'),(6,'William Pellen','Team Cherry','wptc2000@gmail.com','+94771345126','Queensland','Australia'),(7,'David Martin','Amazon','davemartin135@gmail.com','+94773281921','Texas','USA'),(9,'Takanashi Rei','Japan Sails (Pvt)Ltd','takanashireijp10@gmail.com','+94772123444','Tokyo','Japan');
/*!40000 ALTER TABLE `customers` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `inventory_stock`
--

DROP TABLE IF EXISTS `inventory_stock`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `inventory_stock` (
  `stock_id` int NOT NULL AUTO_INCREMENT,
  `category_id` int NOT NULL,
  `condition_grade` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `qty_on_hand` int NOT NULL,
  `reorder_level` int NOT NULL,
  PRIMARY KEY (`stock_id`),
  UNIQUE KEY `uq_inventory_category_condition` (`category_id`,`condition_grade`),
  KEY `category_id` (`category_id`),
  CONSTRAINT `inventory_stock_ibfk_1` FOREIGN KEY (`category_id`) REFERENCES `container_categories` (`category_id`)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `inventory_stock`
--

LOCK TABLES `inventory_stock` WRITE;
/*!40000 ALTER TABLE `inventory_stock` DISABLE KEYS */;
INSERT INTO `inventory_stock` VALUES (1,7,'New',2,0),(2,21,'One Trip',1,1),(3,10,'Multi Trip',1,2),(4,31,'New',0,0),(5,18,'New',1,0),(6,24,'New',1,0),(7,9,'One Trip',1,0),(9,30,'New',0,0);
/*!40000 ALTER TABLE `inventory_stock` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `purchase_order_items`
--

DROP TABLE IF EXISTS `purchase_order_items`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `purchase_order_items` (
  `po_item_id` int NOT NULL AUTO_INCREMENT,
  `po_id` int NOT NULL,
  `category_id` int NOT NULL,
  `condition_grade` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `quantity` int NOT NULL,
  `unit_cost` decimal(12,2) NOT NULL,
  PRIMARY KEY (`po_item_id`),
  KEY `po_id` (`po_id`),
  KEY `category_id` (`category_id`),
  CONSTRAINT `purchase_order_items_ibfk_1` FOREIGN KEY (`po_id`) REFERENCES `purchase_orders` (`po_id`),
  CONSTRAINT `purchase_order_items_ibfk_2` FOREIGN KEY (`category_id`) REFERENCES `container_categories` (`category_id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `purchase_order_items`
--

LOCK TABLES `purchase_order_items` WRITE;
/*!40000 ALTER TABLE `purchase_order_items` DISABLE KEYS */;
INSERT INTO `purchase_order_items` VALUES (1,2,21,'New',2,4000.00),(2,2,7,'One Trip',3,9000.00),(3,2,9,'Multi Trip',5,3000.00);
/*!40000 ALTER TABLE `purchase_order_items` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `purchase_orders`
--

DROP TABLE IF EXISTS `purchase_orders`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `purchase_orders` (
  `po_id` int NOT NULL AUTO_INCREMENT,
  `po_no` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `supplier_id` int NOT NULL,
  `user_id` int NOT NULL,
  `order_date` date NOT NULL,
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `total_amount` decimal(12,2) NOT NULL,
  PRIMARY KEY (`po_id`),
  UNIQUE KEY `po_no` (`po_no`),
  KEY `supplier_id` (`supplier_id`),
  KEY `user_id` (`user_id`),
  CONSTRAINT `purchase_orders_ibfk_1` FOREIGN KEY (`supplier_id`) REFERENCES `suppliers` (`supplier_id`),
  CONSTRAINT `purchase_orders_ibfk_2` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `purchase_orders`
--

LOCK TABLES `purchase_orders` WRITE;
/*!40000 ALTER TABLE `purchase_orders` DISABLE KEYS */;
INSERT INTO `purchase_orders` VALUES (2,'PO-00001',1,1,'2026-11-30','Pending',50000.00);
/*!40000 ALTER TABLE `purchase_orders` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `quotation_items`
--

DROP TABLE IF EXISTS `quotation_items`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `quotation_items` (
  `quotation_item_id` int NOT NULL AUTO_INCREMENT,
  `quotation_id` int NOT NULL,
  `container_id` int NOT NULL,
  `unit_price` decimal(12,2) NOT NULL,
  PRIMARY KEY (`quotation_item_id`),
  KEY `quotation_id` (`quotation_id`),
  KEY `container_id` (`container_id`),
  CONSTRAINT `quotation_items_ibfk_1` FOREIGN KEY (`quotation_id`) REFERENCES `quotations` (`quotation_id`),
  CONSTRAINT `quotation_items_ibfk_2` FOREIGN KEY (`container_id`) REFERENCES `containers` (`container_id`)
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `quotation_items`
--

LOCK TABLES `quotation_items` WRITE;
/*!40000 ALTER TABLE `quotation_items` DISABLE KEYS */;
INSERT INTO `quotation_items` VALUES (1,1,1,11000.00),(2,1,2,9700.00),(3,1,9,3800.00),(4,2,4,8600.00),(5,2,8,4100.00),(6,3,11,4000.00),(7,3,12,4000.00),(8,4,2,9700.00),(9,4,5,4000.00),(10,4,11,4000.00),(11,4,12,4000.00);
/*!40000 ALTER TABLE `quotation_items` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `quotations`
--

DROP TABLE IF EXISTS `quotations`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `quotations` (
  `quotation_id` int NOT NULL AUTO_INCREMENT,
  `quotation_no` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `customer_id` int NOT NULL,
  `user_id` int NOT NULL,
  `quotation_date` date NOT NULL,
  `valid_until` date NOT NULL,
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `total_amount` decimal(12,2) NOT NULL,
  PRIMARY KEY (`quotation_id`),
  UNIQUE KEY `quotation_no` (`quotation_no`),
  KEY `customer_id` (`customer_id`),
  KEY `user_id` (`user_id`),
  CONSTRAINT `quotations_ibfk_1` FOREIGN KEY (`customer_id`) REFERENCES `customers` (`customer_id`),
  CONSTRAINT `quotations_ibfk_2` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `quotations`
--

LOCK TABLES `quotations` WRITE;
/*!40000 ALTER TABLE `quotations` DISABLE KEYS */;
INSERT INTO `quotations` VALUES (1,'Q-00001',1,1,'2026-12-01','2026-12-25','Rejected',24500.00),(2,'Q-00002',6,1,'2026-12-01','2026-12-22','Rejected',12700.00),(3,'Q-00003',7,1,'2026-12-10','2026-12-17','Rejected',8000.00),(4,'Q-00004',6,1,'2026-12-10','2026-12-25','Accepted',21700.00);
/*!40000 ALTER TABLE `quotations` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `roles`
--

DROP TABLE IF EXISTS `roles`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `roles` (
  `role_id` int NOT NULL AUTO_INCREMENT,
  `role_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  PRIMARY KEY (`role_id`),
  UNIQUE KEY `role_name` (`role_name`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `roles`
--

LOCK TABLES `roles` WRITE;
/*!40000 ALTER TABLE `roles` DISABLE KEYS */;
INSERT INTO `roles` VALUES (2,'Administrator'),(4,'Manager'),(5,'Staff'),(1,'Super Admin');
/*!40000 ALTER TABLE `roles` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sale_items`
--

DROP TABLE IF EXISTS `sale_items`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `sale_items` (
  `sale_item_id` int NOT NULL AUTO_INCREMENT,
  `sale_id` int NOT NULL,
  `container_id` int NOT NULL,
  `unit_price` decimal(12,2) NOT NULL,
  PRIMARY KEY (`sale_item_id`),
  KEY `sale_id` (`sale_id`),
  KEY `container_id` (`container_id`),
  CONSTRAINT `sale_items_ibfk_1` FOREIGN KEY (`sale_id`) REFERENCES `sales` (`sale_id`),
  CONSTRAINT `sale_items_ibfk_2` FOREIGN KEY (`container_id`) REFERENCES `containers` (`container_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sale_items`
--

LOCK TABLES `sale_items` WRITE;
/*!40000 ALTER TABLE `sale_items` DISABLE KEYS */;
/*!40000 ALTER TABLE `sale_items` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sales`
--

DROP TABLE IF EXISTS `sales`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `sales` (
  `sale_id` int NOT NULL AUTO_INCREMENT,
  `invoice_no` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `customer_id` int NOT NULL,
  `user_id` int NOT NULL,
  `quotation_id` int DEFAULT NULL,
  `sale_date` date NOT NULL,
  `discount` decimal(12,2) NOT NULL,
  `total_amount` decimal(12,2) NOT NULL,
  `payment_status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  PRIMARY KEY (`sale_id`),
  UNIQUE KEY `invoice_no` (`invoice_no`),
  KEY `customer_id` (`customer_id`),
  KEY `user_id` (`user_id`),
  KEY `quotation_id` (`quotation_id`),
  CONSTRAINT `sales_ibfk_1` FOREIGN KEY (`customer_id`) REFERENCES `customers` (`customer_id`),
  CONSTRAINT `sales_ibfk_2` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`),
  CONSTRAINT `sales_ibfk_3` FOREIGN KEY (`quotation_id`) REFERENCES `quotations` (`quotation_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sales`
--

LOCK TABLES `sales` WRITE;
/*!40000 ALTER TABLE `sales` DISABLE KEYS */;
/*!40000 ALTER TABLE `sales` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `stock_movements`
--

DROP TABLE IF EXISTS `stock_movements`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `stock_movements` (
  `movement_id` int NOT NULL AUTO_INCREMENT,
  `container_id` int NOT NULL,
  `from_location_id` int DEFAULT NULL,
  `to_location_id` int DEFAULT NULL,
  `user_id` int NOT NULL,
  `movement_type` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `moved_at` datetime NOT NULL,
  PRIMARY KEY (`movement_id`),
  KEY `container_id` (`container_id`),
  KEY `from_location_id` (`from_location_id`),
  KEY `to_location_id` (`to_location_id`),
  KEY `user_id` (`user_id`),
  CONSTRAINT `stock_movements_ibfk_1` FOREIGN KEY (`container_id`) REFERENCES `containers` (`container_id`),
  CONSTRAINT `stock_movements_ibfk_2` FOREIGN KEY (`from_location_id`) REFERENCES `yard_locations` (`location_id`),
  CONSTRAINT `stock_movements_ibfk_3` FOREIGN KEY (`to_location_id`) REFERENCES `yard_locations` (`location_id`),
  CONSTRAINT `stock_movements_ibfk_4` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `stock_movements`
--

LOCK TABLES `stock_movements` WRITE;
/*!40000 ALTER TABLE `stock_movements` DISABLE KEYS */;
INSERT INTO `stock_movements` VALUES (2,2,6,18,1,'Moved','2026-11-26 13:12:17'),(3,9,11,6,1,'Moved','2026-11-26 18:28:37'),(4,7,9,15,2,'Moved','2026-11-28 13:15:52'),(5,5,7,24,1,'Moved','2026-12-10 11:21:37'),(6,5,24,7,1,'Moved','2026-12-14 15:19:04');
/*!40000 ALTER TABLE `stock_movements` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `supplier_payments`
--

DROP TABLE IF EXISTS `supplier_payments`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `supplier_payments` (
  `supplier_payment_id` int NOT NULL AUTO_INCREMENT,
  `po_id` int NOT NULL,
  `user_id` int NOT NULL,
  `amount` decimal(12,2) NOT NULL,
  `payment_method` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `payment_date` date NOT NULL,
  `reference_no` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  PRIMARY KEY (`supplier_payment_id`),
  KEY `po_id` (`po_id`),
  KEY `user_id` (`user_id`),
  CONSTRAINT `supplier_payments_ibfk_1` FOREIGN KEY (`po_id`) REFERENCES `purchase_orders` (`po_id`),
  CONSTRAINT `supplier_payments_ibfk_2` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `supplier_payments`
--

LOCK TABLES `supplier_payments` WRITE;
/*!40000 ALTER TABLE `supplier_payments` DISABLE KEYS */;
INSERT INTO `supplier_payments` VALUES (1,2,1,50000.00,'Bank Transfer','2026-11-30','20261130194357');
/*!40000 ALTER TABLE `supplier_payments` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `suppliers`
--

DROP TABLE IF EXISTS `suppliers`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `suppliers` (
  `supplier_id` int NOT NULL AUTO_INCREMENT,
  `supplier_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `contact_person` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `email` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `phone` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `country` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  PRIMARY KEY (`supplier_id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `suppliers`
--

LOCK TABLES `suppliers` WRITE;
/*!40000 ALTER TABLE `suppliers` DISABLE KEYS */;
INSERT INTO `suppliers` VALUES (1,'Ceylon Containers (Pvt)Ltd','Ramiru Hevavithana','ramiruheva23@gmail.com','+94773336666','Colombo','Sri Lanka'),(2,'Rogue Wave (Pvt)Ltd','Jason Smith','jasonsmith111@gmail.com','+94777283762','Florida','USA'),(3,'HC Containers (Pvt)Ltd','Aaron Warner','aaronwarner099@gmail.com','+94775234098','Sydney','Australia'),(4,'Marine Way Containers','Jeanne Fernando','jeannefernando77@gmail.com','+94774563200','Kaluthara','Sri Lanka');
/*!40000 ALTER TABLE `suppliers` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `users` (
  `user_id` int NOT NULL AUTO_INCREMENT,
  `role_id` int NOT NULL,
  `full_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `password_hash` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `email` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `phone` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  PRIMARY KEY (`user_id`),
  UNIQUE KEY `username` (`username`),
  UNIQUE KEY `email` (`email`),
  KEY `role_id` (`role_id`),
  CONSTRAINT `users_ibfk_1` FOREIGN KEY (`role_id`) REFERENCES `roles` (`role_id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `users`
--

LOCK TABLES `users` WRITE;
/*!40000 ALTER TABLE `users` DISABLE KEYS */;
INSERT INTO `users` VALUES (1,1,'Ravindu Fernando','ravindu','$2a$12$EfryUph5FXep4OCuYQW8BuRri7Dk1sFsKBG3Ucx1CieH1uHvGCA2y','jrnfernando135@gmail.com','+94772600300','Active'),(2,2,'Sandeepa Hansana','sandeepa10','$2a$12$pbtUSF8LI6Vri1G1z7ponul.e0Lasw8jEk8cyWjM4.WRjusTWf1s6','sandeepahansana999@gmail.com','+94777231000','Active'),(3,4,'Chandana Perera','perera120','$2a$12$Iqkk42sXSn6XBVWQldyK2u.QWzW6UjLjs2nC7jO1PHhJsfofZmfRC','chinthakaperera1000@gmail.com','+94777575575','Active'),(4,5,'Ryan Carter','ryancarter','$2a$12$VAyJb4IyyBblbuqb9PIvoeuWh2BXr9gVf06giTh65pgEh8bpG8xMC','ryancarterdubai@gmail.com','+94771345355','Inactive'),(5,5,'Aurora Lewis','lewisaurora','$2a$12$jfZYBvG0FKKVVrUs4FLbNOLtiD9/Y.oCwNjnJ9dUa5OSKaEmbYzWW','aurorastaffscc@gmail.com','+94772980780','Active');
/*!40000 ALTER TABLE `users` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `yard_locations`
--

DROP TABLE IF EXISTS `yard_locations`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `yard_locations` (
  `location_id` int NOT NULL AUTO_INCREMENT,
  `yard_zone` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `block_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `slot_no` int NOT NULL,
  `capacity` int NOT NULL,
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  PRIMARY KEY (`location_id`)
) ENGINE=InnoDB AUTO_INCREMENT=45 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `yard_locations`
--

LOCK TABLES `yard_locations` WRITE;
/*!40000 ALTER TABLE `yard_locations` DISABLE KEYS */;
INSERT INTO `yard_locations` VALUES (5,'A','A-1',1,1,'Occupied'),(6,'A','A-2',2,1,'Occupied'),(7,'A','A-3',3,1,'Occupied'),(8,'A','A-4',4,1,'Occupied'),(9,'A','A-5',5,1,'Occupied'),(10,'A','A-6',6,1,'Occupied'),(11,'A','A-7',7,1,'Occupied'),(12,'A','A-8',8,1,'Occupied'),(13,'A','A-9',9,1,'Free'),(14,'A','A-10',10,1,'Occupied'),(15,'B','B-1',1,1,'Occupied'),(16,'B','B-2',2,1,'Free'),(17,'B','B-3',3,1,'Free'),(18,'B','B-4',4,1,'Occupied'),(19,'B','B-5',5,1,'Free'),(20,'B','B-6',6,1,'Free'),(21,'B','B-7',7,1,'Free'),(22,'B','B-8',8,1,'Free'),(23,'B','B-9',9,1,'Free'),(24,'B','B-10',10,1,'Free'),(25,'C','C-1',1,1,'Free'),(26,'C','C-2',2,1,'Free'),(27,'C','C-3',3,1,'Free'),(28,'C','C-4',4,1,'Free'),(29,'C','C-5',5,1,'Free'),(30,'C','C-6',6,1,'Free'),(31,'C','C-7',7,1,'Free'),(32,'C','C-8',8,1,'Free'),(33,'C','C-9',9,1,'Free'),(34,'C','C-10',10,1,'Free'),(35,'D','D-1',1,1,'Free'),(36,'D','D-2',2,1,'Free'),(37,'D','D-3',3,1,'Free'),(38,'D','D-4',4,1,'Free'),(39,'D','D-5',5,1,'Free'),(40,'D','D-6',6,1,'Free'),(41,'D','D-7',7,1,'Free'),(42,'D','D-8',8,1,'Free'),(43,'D','D-9',9,1,'Free'),(44,'D','D-10',10,1,'Free');
/*!40000 ALTER TABLE `yard_locations` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-16 13:12:09
