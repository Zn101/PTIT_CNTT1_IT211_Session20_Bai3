package btvn.it211_ss20_ex3.repository;

import btvn.it211_ss20_ex3.entity.AppUser;
import btvn.it211_ss20_ex3.entity.PurchaseOrder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PurchaseOrderRepository extends JpaRepository<PurchaseOrder, Long> {

    List<PurchaseOrder> findAllByUser(AppUser user);
}