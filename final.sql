create database javasql;

-- SmartPhone Table --
Create table smartphones(
 smartphone_id INT IDENTITY(1,1) PRIMARY KEY,  -- Auto-increment
    model_name VARCHAR(100) NOT NULL,
    Price DECIMAL(10, 2) NOT NULL,
    storage VARCHAR(10) NOT NULL,
    ram INT NOT NULL,
    color VARCHAR(50) NOT NULL,
    operating_system VARCHAR(50) NOT NULL,
    release_date DATE NULL,
);
-- Customer Table --

Create Table Customers(
  customer_id int IDENTITY(1,1) PRIMARY KEY,
  first_name Varchar(50) NOT NULL CHECK(first_name Not Like '%[^A-Za Z]%'),
  last_name varchar(50) NOT NULL CHECK(last_name Not Like '%[^A-Za Z]%'),
  email varchar(100) UNIQUE NOT NULL,
  country varchar(50) NOT NULL,
  city varchar(50) NOT NULL,
  zipcode varchar(10) NOT NULL,
  username varchar(20) NOT NULL,
  password varchar(20) NOT NULL,
  role VARCHAR(50) DEFAULT 'customer'
);
select*from Customers;

-- Sales Table --
INSERT INTO Customers (first_name,last_name,email,country,city,zipcode,username,password,role) values
('Menelik', 'ahm','menelikahm@gmail.com', 'Ethiopia', 'Dire Dawa', '3000','mina','mina','admin');
('Samuel', 'Mulat','samuelmulat0@gmail.com', 'Ethiopia', 'Dire Dawa', '3000','sam','secure456','admin');
INSERT INTO Sales (date_of_sale, customer_id, smartphone_id, quantity, total_amount)
VALUES
('2025-01-15', 1, 1, 1, 999.99),  -- Sale of iPhone 14 to Customer 1
('2025-01-16', 4, 2, 2, 1599.98), -- Sale of 2 Samsung Galaxy S22 to Customer 2
('2025-01-17', 5, 3, 1, 599.99);  -- Sale of Google Pixel 6 to Customer 3
select * from Sales;
-- Inserting delivery records with valid sale_id references
INSERT INTO Delivery (sale_id, delivery_method, tracking_number, expected_delivery_date, delivery_status)
VALUES
(5, 'Standard Shipping', 'TRACK123456', '2025-01-20', 'shipped'),  -- Delivery for Sale 1
(6, 'Express Shipping', 'TRACK654321', '2025-01-19', 'shipped'),   -- Delivery for Sale 2
(7, 'Standard Shipping', 'TRACK987654', '2025-01-22', 'pending');   -- Delivery for Sale 3


Create Table Sales(
  sale_id int IDENTITY (1,1) PRIMARY KEY,
  date_of_sale date NOT NULL,
  customer_id int NOT NULL FOREIGN KEY(customer_id) REFERENCES Customers(customer_id),
  smartphone_id int NOT NULL FOREIGN KEY(smartphone_id) REFERENCES Smartphones(smartphone_id),
  quantity int NOT NULL CHECK (quantity>0),
  total_amount decimal(10, 2) NOT NULL
);


-- Inventory Table -- 

Create Table Inventory(
  inventory_id int  IDENTITY (1,1) PRIMARY KEY,
  smartphone_id int UNIQUE NOT NULL FOREIGN KEY(smartphone_id) REFERENCES Smartphones(smartphone_id),
  stockquantity int NOT NULL CHECK(stockquantity>=0),
);
-- Delivery Table --

Create Table Delivery(
  delivery_id int  IDENTITY (1,1) PRIMARY KEY,
  sale_id int UNIQUE NOT NULL FOREIGN KEY(sale_id) REFERENCES Sales(sale_id),
  delivery_method varchar(25) NOT NULL,
  tracking_number varchar(50) UNIQUE NOT NULL,
  expected_delivery_date date NOT NULL,
  delivery_status varchar(25) NOT NULL DEFAULT 'pending'
);
-- Smartphone Data --

INSERT INTO Smartphones VALUES 
( 'Model X', 599.99, '128GB', 8, 'Black', 'Android', '2021-01-15'),
( 'Model Y', 699.99, '256GB', 8, 'White', 'Android', '2021-02-20'),
( 'Model Z', 799.99, '512GB', 12, 'Blue', 'Android', '2022-03-18'),
( 'Model A', 899.99, '128GB', 16, 'Silver', 'Android', '2022-04-22'),
( 'Model B', 999.99, '256GB', 16, 'Gold', 'Android', '2023-05-30'),
( 'Model C', 1099.99, '512GB', 16, 'Red', 'Android', '2023-06-12'),
('Model D', 499.99, '64GB', 4, 'Green', 'Android', '2024-07-05'),
( 'Model E', 599.99, '128GB', 8, 'Black', 'Android', '2024-08-20'),
( 'Model F', 699.99, '256GB', 8, 'Blue', 'Android', '2025-09-10'),
( 'Model G', 799.99, '512GB', 12, 'White', 'Android', '2025-10-15');


select * from Smartphones;



-- Customer Data --

INSERT INTO Customers (first_name,last_name,email,country,city,zipcode,username,password) values
( 'Abebe', 'Kebede', 'abebe.kefirst_name bede@gmail.com', 'Ethiopia', 'Addis Ababa', '1000','abebe_k','pass123'),
( 'Alemu', 'Bekele', 'alemu.bekele@gmail.com', 'Ethiopia', 'Dire Dawa', '3000','alemu_b','secure456'),
( 'Mulu', 'Worku', 'mulu.worku@gmail.com', 'USA', 'New York', '2000','mulu_w','worku789'),
( 'Hana', 'Gebre', 'hana.gebre@gmail.com', 'UK', 'England ', '4000','hana_g','hana456'),
('Getachew', 'Tesfaye', 'getachew.tesfaye@gmail.com', 'USA', 'Texas', '5000','geta_t','tesfaye123'),
( 'Selam', 'Demeke', 'selam.demeke@gmail.com', 'USA', 'Texas', '6000','selam_d','demeke789'),
('Kebede', 'Abebe', 'kebede.abebe@gmail.com', 'Ethiopia', 'Gondar', '7000','kebede_a','abebe456'),
( 'Yonas', 'Haile', 'yonas.haile@gmail.com', 'Ethiopia', 'Adama', '8000','yonas_h','haile123'),
( 'Bethel', 'Wondimu', 'bethel.wondimu@gmail.com', 'Ethiopia', 'Harar', '9000','bethel_w','wondimu456'),
('Tigist', 'Assefa', 'tigist.assefa@gmail.com', 'Ethiopia', 'Shashemene', '1001','tigist_a','assefa789');
select*from Customers;
-- Update the Customers table to add username and password for existing records
select * from Customers;

-- Sales Data --

INSERT INTO Sales VALUES 
( '2024-12-20', 1, 1, 1, 1599),
( '2024-12-21', 2, 2, 2, 11399.),
( '2024-12-22', 3, 3, 1, 1799),
( '2024-12-23', 4, 4, 1, 899),
( '2024-12-24', 5, 5, 1, 1999),
( '2024-12-25', 6, 6, 1, 11099),
( '2024-12-26', 7, 7, 2, 999),
( '2024-12-27', 8, 8, 1, 599),
( '2024-12-28', 9, 9, 1, 699),
( '2024-12-29', 10, 10, 1, 799);

select * from Sales;

-- Inventory Data --

INSERT INTO Inventory VALUES 
( 1, 30),
( 2, 25),
( 3, 20),
( 4, 15),
( 5, 10),
( 6, 18),
( 7, 12),
( 8, 14),
( 9, 22),
(10, 11);

select * from Inventory;

-- Delivery Data --

INSERT INTO Delivery VALUES 
( 1, 'Courier', 'ET-100001', '2024-12-25', 'shipped'),
( 2, 'Courier', 'ET-100002', '2024-12-26', 'pending'),
( 3, 'Courier', 'ET-100003', '2024-12-27', 'processing'),
( 4, 'Courier', 'ET-100004', '2024-12-28', 'delivered'),
( 5, 'Postal', 'ET-100005', '2024-12-29', 'shipped'),
( 6, 'Postal', 'ET-100006', '2024-12-30', 'processing'),
( 7, 'Courier', 'ET-100007', '2025-01-01', 'pending'),
( 8, 'Postal', 'ET-100008', '2025-01-02', 'delivered'),
( 9, 'Courier', 'ET-100009', '2025-01-03', 'shipped'),
( 10, 'Postal', 'ET-100010', '2025-01-04', 'pending');

select * from Delivery;

GO

-- Create View -- 


-- View for Smartphone Table --

CREATE VIEW View_Smartphone AS
SELECT 
    smartphone_id, 
    model_name, 
    Price, 
    storage, 
    ram, 
    color, 
    operating_system, 
    release_date
FROM Smartphones;

GO

-- View for Customers Table
CREATE VIEW View_Customers AS
SELECT 
    customer_id, 
    first_name, 
    last_name, 
    email, 
    country, 
    city, 
    zipcode
FROM Customers;
GO

-- View for Sales Table
CREATE VIEW View_Sales AS
SELECT 
    sale_id, 
    date_of_sale, 
    customer_id, 
    smartphone_id, 
    quantity, 
    total_amount
FROM Sales;
GO

-- View for Inventory Table
CREATE VIEW View_Inventory AS
SELECT 
    inventory_id, 
    smartphone_id, 
    stockquantity
FROM Inventory;
GO

-- View for Delivery Table
CREATE VIEW View_Delivery AS
SELECT 
    delivery_id, 
    sale_id, 
    delivery_method, 
    tracking_number, 
    expected_delivery_date, 
    delivery_status
FROM Delivery;
GO


-- view Sales detail


-- VIEW inventory detail

CREATE VIEW View_InventoryDetails AS
SELECT 
    i.inventory_id,
    sm.model_name AS smartphone_model,
    sm.storage,
    sm.ram,
    sm.color,
    sm.Price AS smartphone_price,
    i.stockquantity AS available_stock
FROM Inventory i
JOIN Smartphones sm ON i.smartphone_id = sm.smartphone_id;
GO

--Delivery detail

CREATE VIEW View_DeliveryDetails AS
SELECT 
    d.delivery_id,
    d.tracking_number,
    d.delivery_method,
    d.expected_delivery_date,
    d.delivery_status,
    s.date_of_sale,
    c.first_name + ' ' + c.last_name AS customer_name,
    c.city AS delivery_city,
    c.country AS delivery_country
FROM Delivery d
JOIN Sales s ON d.sale_id = s.sale_id
JOIN Customers c ON s.customer_id = c.customer_id;

GO
-- customer History --
CREATE VIEW View_CustomerPurchaseHistory AS
SELECT 
    c.customer_id,
    c.first_name + ' ' + c.last_name AS customer_name,
    c.email,
    c.country,
    c.city,
    sm.model_name AS smartphone_model,
    sm.storage,
    sm.ram,
    sm.color,
    s.quantity,
    s.total_amount,
    s.date_of_sale
FROM Customers c
JOIN Sales s ON c.customer_id = s.customer_id
JOIN Smartphones sm ON s.smartphone_id = sm.smartphone_id;
GO

-- View_SmartphoneSalesPerformance

CREATE VIEW View_SmartphoneSalesPerformance AS
SELECT 
    sm.smartphone_id,
    sm.model_name,
    sm.storage,
    sm.ram,
    sm.color,
    sm.Price AS unit_price,
    COUNT(s.sale_id) AS total_sales,
    SUM(s.quantity) AS total_quantity_sold,
    SUM(s.total_amount) AS total_revenue
FROM Smartphones sm
JOIN Sales s ON sm.smartphone_id = s.smartphone_id
GROUP BY 
    sm.smartphone_id, 
    sm.model_name, 
    sm.storage, 
    sm.ram, 
    sm.color, 
    sm.Price;
GO
SELECT * FROM View_Smartphone;

SELECT * FROM View_SalesDetails;
SELECT * FROM View_SalesDetails WHERE total_amount > 1000;

SELECT * FROM View_InventoryDetails;
SELECT * FROM View_InventoryDetails WHERE available_stock < 18;

SELECT * FROM View_DeliveryDetails;
SELECT * FROM View_DeliveryDetails WHERE delivery_status = 'pending';

SELECT * FROM View_CustomerPurchaseHistory;

SELECT * FROM View_SmartphoneSalesPerformance ORDER BY total_revenue;


-- Creating procedures --

-- procedure  Search Sales by Total Amount
GO

CREATE PROCEDURE SearchSalesByAmount @MinAmount DECIMAL(10, 2)
AS
SELECT * 
FROM View_SalesDetails
WHERE total_amount >= @MinAmount;

GO

--  Search Customers by Name

CREATE PROCEDURE SearchCustomerByName @FirstName VARCHAR(50), @LastName VARCHAR(50)
AS
SELECT * 
FROM View_Customers
WHERE first_name = @FirstName AND last_name = @LastName;

GO
-- Search Inventory by Stock Quantity

CREATE PROCEDURE SearchInventoryByStock @MinStock INT
AS
SELECT * 
FROM View_InventoryDetails
WHERE available_stock <= @MinStock;
GO

--  Search Pending Deliveries

CREATE PROCEDURE SearchPendingDeliveries
AS
SELECT * 
FROM View_DeliveryDetails
WHERE delivery_status = 'pending';
GO


-- Search Sales by Customer Email

CREATE PROCEDURE SearchSalesByCustomerEmail @CustomerEmail VARCHAR(100)
AS
SELECT * 
FROM View_SalesDetails
WHERE customer_email = @CustomerEmail;
GO

--  Update Delivery Status

CREATE PROCEDURE UpdateDeliveryStatus @DeliveryID INT, @Status VARCHAR(25)
AS
UPDATE Delivery
SET delivery_status = @Status
WHERE delivery_id = @DeliveryID;

GO
--  Search Smartphone Sales Performance

CREATE PROCEDURE SearchTopSmartphoneSales
AS
SELECT * 
FROM View_SmartphoneSalesPerformance
ORDER BY total_revenue DESC;
GO

EXEC SearchSalesByAmount @MinAmount = 1000;

EXEC SearchCustomerByName @FirstName = 'Abebe', @LastName = 'Kebede';

EXEC SearchInventoryByStock @MinStock = 18;

EXEC SearchPendingDeliveries;

EXEC SearchSalesByCustomerEmail @CustomerEmail = 'abebe.kebede@gmail.com';

EXEC UpdateDeliveryStatus @DeliveryID = 1, @Status = 'delivered';

EXEC SearchTopSmartphoneSales;
