CREATE DATABASE StarCubeContainers;

USE StarCubeContainers;

CREATE TABLE roles (
    role_id INT PRIMARY KEY AUTO_INCREMENT,
    role_name VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE customers (
    customer_id INT PRIMARY KEY AUTO_INCREMENT,
    customer_name VARCHAR(100) NOT NULL,
    company_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    phone VARCHAR(30) NOT NULL,
    address VARCHAR(255) NOT NULL,
    country VARCHAR(50) NOT NULL
);

CREATE TABLE suppliers (
    supplier_id INT PRIMARY KEY AUTO_INCREMENT,
    supplier_name VARCHAR(100) NOT NULL,
    contact_person VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    phone VARCHAR(30) NOT NULL,
    address VARCHAR(255) NOT NULL,
    country VARCHAR(50) NOT NULL
);

CREATE TABLE container_categories (
    category_id INT PRIMARY KEY AUTO_INCREMENT,
    category_name VARCHAR(100) NOT NULL,
    size_ft INT NOT NULL,
    container_type VARCHAR(50) NOT NULL,
    description VARCHAR(255)
);

CREATE TABLE yard_locations (
    location_id INT PRIMARY KEY AUTO_INCREMENT,
    yard_zone VARCHAR(50) NOT NULL,
    block_code VARCHAR(20) NOT NULL,
    slot_no INT NOT NULL,
    capacity INT NOT NULL,
    status VARCHAR(20) NOT NULL
);

CREATE TABLE users (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    role_id INT NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    username VARCHAR(50) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    phone VARCHAR(30) NOT NULL,
    status VARCHAR(20) NOT NULL,
    FOREIGN KEY (role_id) REFERENCES roles(role_id)
);

CREATE TABLE backup_log (
    backup_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL,
    file_path VARCHAR(255) NOT NULL,
    status VARCHAR(20) NOT NULL,
    backup_date DATETIME NOT NULL,
    FOREIGN KEY (user_id) REFERENCES users(user_id)
);


CREATE TABLE purchase_orders (
    po_id INT PRIMARY KEY AUTO_INCREMENT,
    supplier_id INT NOT NULL,
    user_id INT NOT NULL,
    order_date DATE NOT NULL,
    status VARCHAR(20) NOT NULL,
    total_amount DECIMAL(12,2) NOT NULL,
    FOREIGN KEY (supplier_id) REFERENCES suppliers(supplier_id),
    FOREIGN KEY (user_id) REFERENCES users(user_id)
);

CREATE TABLE purchase_order_items (
    po_item_id INT PRIMARY KEY AUTO_INCREMENT,
    po_id INT NOT NULL,
    category_id INT NOT NULL,
    condition_grade VARCHAR(20) NOT NULL,
    quantity INT NOT NULL,
    unit_cost DECIMAL(12,2) NOT NULL,
    FOREIGN KEY (po_id) REFERENCES purchase_orders(po_id),
    FOREIGN KEY (category_id) REFERENCES container_categories(category_id)
);

CREATE TABLE supplier_payments (
    supplier_payment_id INT PRIMARY KEY AUTO_INCREMENT,
    po_id INT NOT NULL,
    user_id INT NOT NULL,
    amount DECIMAL(12,2) NOT NULL,
    payment_method VARCHAR(30) NOT NULL,
    payment_date DATE NOT NULL,
    reference_no VARCHAR(50) NOT NULL,
    FOREIGN KEY (po_id) REFERENCES purchase_orders(po_id),
    FOREIGN KEY (user_id) REFERENCES users(user_id)
);


CREATE TABLE containers (
    container_id INT PRIMARY KEY AUTO_INCREMENT,
    container_no VARCHAR(20) NOT NULL UNIQUE,
    category_id INT NOT NULL,
    location_id INT NOT NULL,
    po_id INT,
    condition_grade VARCHAR(20) NOT NULL,
    status VARCHAR(20) NOT NULL,
    purchase_cost DECIMAL(12,2) NOT NULL,
    selling_price DECIMAL(12,2) NOT NULL,
    FOREIGN KEY (category_id) REFERENCES container_categories(category_id),
    FOREIGN KEY (location_id) REFERENCES yard_locations(location_id),
    FOREIGN KEY (po_id) REFERENCES purchase_orders(po_id)
);

CREATE TABLE inventory_stock (
    stock_id INT PRIMARY KEY AUTO_INCREMENT,
    category_id INT NOT NULL,
    condition_grade VARCHAR(20) NOT NULL,
    qty_on_hand INT NOT NULL,
    reorder_level INT NOT NULL,
    FOREIGN KEY (category_id) REFERENCES container_categories(category_id)
);

CREATE TABLE stock_movements (
    movement_id INT PRIMARY KEY AUTO_INCREMENT,
    container_id INT NOT NULL,
    from_location_id INT NOT NULL,
    to_location_id INT NOT NULL,
    user_id INT NOT NULL,
    movement_type VARCHAR(30) NOT NULL,
    moved_at DATETIME NOT NULL,
    FOREIGN KEY (container_id) REFERENCES containers(container_id),
    FOREIGN KEY (from_location_id) REFERENCES yard_locations(location_id),
    FOREIGN KEY (to_location_id) REFERENCES yard_locations(location_id),
    FOREIGN KEY (user_id) REFERENCES users(user_id)
);

CREATE TABLE quotations (
    quotation_id INT PRIMARY KEY AUTO_INCREMENT,
    customer_id INT NOT NULL,
    user_id INT NOT NULL,
    quotation_date DATE NOT NULL,
    valid_until DATE NOT NULL,
    status VARCHAR(20) NOT NULL,
    total_amount DECIMAL(12,2) NOT NULL,
    FOREIGN KEY (customer_id) REFERENCES customers(customer_id),
    FOREIGN KEY (user_id) REFERENCES users(user_id)
);

CREATE TABLE quotation_items (
    quotation_item_id INT PRIMARY KEY AUTO_INCREMENT,
    quotation_id INT NOT NULL,
    container_id INT NOT NULL,
    unit_price DECIMAL(12,2) NOT NULL,
    FOREIGN KEY (quotation_id) REFERENCES quotations(quotation_id),
    FOREIGN KEY (container_id) REFERENCES containers(container_id)
);

CREATE TABLE sales (
    sale_id INT PRIMARY KEY AUTO_INCREMENT,
    customer_id INT NOT NULL,
    user_id INT NOT NULL,
    quotation_id INT,
    sale_date DATE NOT NULL,
    discount DECIMAL(12,2) NOT NULL,
    total_amount DECIMAL(12,2) NOT NULL,
    payment_status VARCHAR(20) NOT NULL,
    FOREIGN KEY (customer_id) REFERENCES customers(customer_id),
    FOREIGN KEY (user_id) REFERENCES users(user_id),
    FOREIGN KEY (quotation_id) REFERENCES quotations(quotation_id)
);

CREATE TABLE sale_items (
    sale_item_id INT PRIMARY KEY AUTO_INCREMENT,
    sale_id INT NOT NULL,
    container_id INT NOT NULL,
    unit_price DECIMAL(12,2) NOT NULL,
    FOREIGN KEY (sale_id) REFERENCES sales(sale_id),
    FOREIGN KEY (container_id) REFERENCES containers(container_id)
);

CREATE TABLE customer_payments (
    payment_id INT PRIMARY KEY AUTO_INCREMENT,
    sale_id INT NOT NULL,
    user_id INT NOT NULL,
    amount DECIMAL(12,2) NOT NULL,
    payment_method VARCHAR(30) NOT NULL,
    payment_date DATE NOT NULL,
    reference_no VARCHAR(50) NOT NULL,
    FOREIGN KEY (sale_id) REFERENCES sales(sale_id),
    FOREIGN KEY (user_id) REFERENCES users(user_id)
);



