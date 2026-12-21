package main.java.entity;

import java.math.BigDecimal;
import java.util.List;

public class PurchaseRecord {
    private String productId;

    private long purchaseQuantity;

}

public BigDecimal calculateTotalAmount(List<PurchaseRecord> purchaseRecordList){
    for(PurchaseRecord purchaseRecord:purchaseRecordList){
        purchaseRecord.getProductId();
        producMap.get(purchaseRecord.getProductId());
        producMap.get(purchaseRecord.getProductId()).getProductName();
        producMap.get(purchaseRecord.getProductId()).getProductPrice();

    }

}