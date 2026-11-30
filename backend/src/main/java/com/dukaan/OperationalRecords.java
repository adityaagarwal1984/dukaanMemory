package com.dukaan;

import jakarta.persistence.*;
import java.time.*;

@Entity @Table(name="purchase_orders")
class PurchaseOrder {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) Long id;
 Long shopId=1L; String supplierName; String productName; Double quantity; Double unitPrice; Double deliveredQuantity=0d;
 LocalDate expectedDate; LocalDateTime committedAt=LocalDateTime.now(); String status="CONFIRMED"; String notes;
 public Long getId(){return id;} public Long getShopId(){return shopId;} public String getSupplierName(){return supplierName;} public String getProductName(){return productName;} public Double getQuantity(){return quantity;} public Double getUnitPrice(){return unitPrice;} public Double getDeliveredQuantity(){return deliveredQuantity;} public LocalDate getExpectedDate(){return expectedDate;} public LocalDateTime getCommittedAt(){return committedAt;} public String getStatus(){return status;} public String getNotes(){return notes;}
}

@Entity @Table(name="damaged_goods")
class DamageIncident {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) Long id;
 Long shopId=1L; String productName; Double quantity; LocalDate damageDate=LocalDate.now(); String reason; Double estimatedLoss; String status="RECORDED"; LocalDateTime createdAt=LocalDateTime.now();
 public Long getId(){return id;} public Long getShopId(){return shopId;} public String getProductName(){return productName;} public Double getQuantity(){return quantity;} public LocalDate getDamageDate(){return damageDate;} public String getReason(){return reason;} public Double getEstimatedLoss(){return estimatedLoss;} public String getStatus(){return status;} public LocalDateTime getCreatedAt(){return createdAt;}
}

@Entity @Table(name="customer_requests")
class CustomerRequestRecord {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) Long id;
 Long shopId=1L; String customerName; String productName; Double quantity=1d; LocalDate requestDate=LocalDate.now(); String status="PENDING"; Double fulfilledQuantity; LocalDate fulfilledDate; String note; LocalDateTime createdAt=LocalDateTime.now();
 public Long getId(){return id;} public Long getShopId(){return shopId;} public String getCustomerName(){return customerName;} public String getProductName(){return productName;} public Double getQuantity(){return quantity;} public LocalDate getRequestDate(){return requestDate;} public String getStatus(){return status;} public Double getFulfilledQuantity(){return fulfilledQuantity;} public LocalDate getFulfilledDate(){return fulfilledDate;} public String getNote(){return note;} public LocalDateTime getCreatedAt(){return createdAt;}
}

@Entity @Table(name="customer_preferences")
class CustomerPreferenceRecord {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) Long id;
 Long shopId=1L; String customerName; String preference; String category="GENERAL"; LocalDateTime createdAt=LocalDateTime.now(); LocalDateTime updatedAt=LocalDateTime.now();
 public Long getId(){return id;} public Long getShopId(){return shopId;} public String getCustomerName(){return customerName;} public String getPreference(){return preference;} public String getCategory(){return category;} public LocalDateTime getCreatedAt(){return createdAt;} public LocalDateTime getUpdatedAt(){return updatedAt;}
}

@Entity @Table(name="reminders")
class ReminderRecord {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) Long id;
 Long shopId=1L; String title; String description; LocalDate dueDate; String priority="NORMAL"; String category="GENERAL"; String status="PENDING"; LocalDateTime createdAt=LocalDateTime.now(); LocalDateTime completedAt;
 public Long getId(){return id;} public Long getShopId(){return shopId;} public String getTitle(){return title;} public String getDescription(){return description;} public LocalDate getDueDate(){return dueDate;} public String getPriority(){return priority;} public String getCategory(){return category;} public String getStatus(){return status;} public LocalDateTime getCreatedAt(){return createdAt;} public LocalDateTime getCompletedAt(){return completedAt;}
}
