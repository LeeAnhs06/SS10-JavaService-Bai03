package org.example.ss10javaservicebai03.service;

import java.util.List;
import org.example.ss10javaservicebai03.entity.Product;

public interface InventoryService {

    Product importStock(String sku, Long quantity, Long keeperId);

    Product exportStock(String sku, Long quantity, Long keeperId);

    List<Product> lowStock();
}

