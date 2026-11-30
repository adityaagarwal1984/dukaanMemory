package com.dukaan;
import org.springframework.data.jpa.repository.JpaRepository;import java.util.*;
interface EventRepo extends JpaRepository<BusinessEvent,Long>{List<BusinessEvent> findAllByShopIdOrderByCreatedAtDesc(Long id); Optional<BusinessEvent> findByIdempotencyKey(String key);}
interface CustomerRepo extends JpaRepository<Customer,Long>{List<Customer> findAllByShopId(Long id);}
interface SupplierRepo extends JpaRepository<Supplier,Long>{List<Supplier> findAllByShopId(Long id);}
interface ProductRepo extends JpaRepository<Product,Long>{List<Product> findAllByShopId(Long id);}
interface ShopRepo extends JpaRepository<Shop,Long>{}
interface PurchaseOrderRepo extends JpaRepository<PurchaseOrder,Long>{List<PurchaseOrder> findAllByShopIdOrderByCommittedAtDesc(Long shopId);}
interface DamageRepo extends JpaRepository<DamageIncident,Long>{List<DamageIncident> findAllByShopIdOrderByDamageDateDesc(Long shopId);}
interface CustomerRequestRepo extends JpaRepository<CustomerRequestRecord,Long>{List<CustomerRequestRecord> findAllByShopIdOrderByRequestDateDesc(Long shopId);}
interface PreferenceRepo extends JpaRepository<CustomerPreferenceRecord,Long>{List<CustomerPreferenceRecord> findAllByShopIdOrderByUpdatedAtDesc(Long shopId);}
interface ReminderRepo extends JpaRepository<ReminderRecord,Long>{List<ReminderRecord> findAllByShopIdOrderByDueDateAsc(Long shopId);}
