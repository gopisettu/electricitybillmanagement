package service;

import java.util.List;
import entity.ElectricityBill;

public interface ElectricityBillService {

    String addBill(ElectricityBill bill);

    String updateBill(ElectricityBill bill);

    String deleteBill(int billid);

    ElectricityBill getBillById(int billid);

    List<ElectricityBill> getAllBills();

    List<ElectricityBill> searchByConsumerName(String consumerName);

    List<ElectricityBill> filterByConnectionType(String connectionType);
}