# readme responsi
- membuat database  
- membuat package controller untuk menyambungkan view ke database agar terhubung melewati DTO  
- membuat package config berisi class database untuk menghubunngkan prigram ke database  
- membaut RealCartRepository utnuk logika bisnisnya agar bprogarm berjalan dengan semestimya  
- memindahkan beberapa kode responsi.java yang harusnya tidak  ada di sana ke controller   

/sql
CREATE TABLE `cart` (
  `name` varchar(250) DEFAULT NULL,
  `price` double DEFAULT NULL,
  `quantity` int(100) DEFAULT NULL
)
