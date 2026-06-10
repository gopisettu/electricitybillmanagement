package service;

import entity.ElectricityBill;
import util.DBConnectionUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ElectricityBillServiceImpl implements ElectricityBillService {

    public String addBill(ElectricityBill bill) {

        if (bill.getConsumerName() == null || bill.getConsumerName().trim().isEmpty()
                || bill.getMeterNumber() == null || bill.getMeterNumber().trim().isEmpty()
                || bill.getConnectionType() == null || bill.getConnectionType().trim().isEmpty()
                || bill.getBillDate() == null || bill.getBillDate().trim().isEmpty()
                || bill.getUnitsConsumed() <= 0
                || bill.getAmount() <= 0) {

            return "Invalid bill details!";
        }

        String sql = "INSERT INTO electricity_bills (consumerName,meterNumber,connectionType,billDate,unitsConsumed,amount,paid) VALUES (?,?,?,?,?,?,?)";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, bill.getConsumerName());
            ps.setString(2, bill.getMeterNumber());
            ps.setString(3, bill.getConnectionType());
            ps.setString(4, bill.getBillDate());
            ps.setInt(5, bill.getUnitsConsumed());
            ps.setDouble(6, bill.getAmount());
            ps.setBoolean(7, bill.getPaid());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                return "Bill added successfully!";
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return "Failed to add bill!";
    }

    @Override
    public String updateBill(ElectricityBill bill) {

        String sql = "UPDATE electricity_bills SET consumerName=?, meterNumber=?, connectionType=?, billDate=?, unitsConsumed=?, amount=?, paid=? WHERE billid=?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, bill.getConsumerName());
            ps.setString(2, bill.getMeterNumber());
            ps.setString(3, bill.getConnectionType());
            ps.setString(4, bill.getBillDate());
            ps.setInt(5, bill.getUnitsConsumed());
            ps.setDouble(6, bill.getAmount());
            ps.setBoolean(7, bill.getPaid());
            ps.setInt(8, bill.getBillid());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                return "Bill updated successfully!";
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return "Bill not found!";
    }

    @Override
    public String deleteBill(int billid) {

        String sql = "DELETE FROM electricity_bills WHERE billid=?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, billid);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                return "Bill deleted successfully!";
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return "Bill not found!";
    }

    @Override
    public ElectricityBill getBillById(int billid) {

        String sql = "SELECT * FROM electricity_bills WHERE billid=?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, billid);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                ElectricityBill bill = new ElectricityBill();

                bill.setBillid(rs.getInt("billid"));
                bill.setConsumerName(rs.getString("consumerName"));
                bill.setMeterNumber(rs.getString("meterNumber"));
                bill.setConnectionType(rs.getString("connectionType"));
                bill.setBillDate(rs.getString("billDate"));
                bill.setUnitsConsumed(rs.getInt("unitsConsumed"));
                bill.setAmount(rs.getDouble("amount"));
                bill.setPaid(rs.getBoolean("paid"));

                return bill;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public List<ElectricityBill> getAllBills() {

        List<ElectricityBill> list = new ArrayList<>();

        String sql = "SELECT * FROM electricity_bills";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                ElectricityBill bill = new ElectricityBill();

                bill.setBillid(rs.getInt("billid"));
                bill.setConsumerName(rs.getString("consumerName"));
                bill.setMeterNumber(rs.getString("meterNumber"));
                bill.setConnectionType(rs.getString("connectionType"));
                bill.setBillDate(rs.getString("billDate"));
                bill.setUnitsConsumed(rs.getInt("unitsConsumed"));
                bill.setAmount(rs.getDouble("amount"));
                bill.setPaid(rs.getBoolean("paid"));

                list.add(bill);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public List<ElectricityBill> searchByConsumerName(String consumerName) {

        List<ElectricityBill> list = new ArrayList<>();

        String sql = "SELECT * FROM electricity_bills WHERE consumerName LIKE ?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + consumerName + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                ElectricityBill bill = new ElectricityBill();

                bill.setBillid(rs.getInt("billid"));
                bill.setConsumerName(rs.getString("consumerName"));
                bill.setMeterNumber(rs.getString("meterNumber"));
                bill.setConnectionType(rs.getString("connectionType"));
                bill.setBillDate(rs.getString("billDate"));
                bill.setUnitsConsumed(rs.getInt("unitsConsumed"));
                bill.setAmount(rs.getDouble("amount"));
                bill.setPaid(rs.getBoolean("paid"));

                list.add(bill);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public List<ElectricityBill> filterByConnectionType(String connectionType) {

        List<ElectricityBill> list = new ArrayList<>();

        String sql = "SELECT * FROM electricity_bills WHERE connectionType=?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, connectionType);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                ElectricityBill bill = new ElectricityBill();

                bill.setBillid(rs.getInt("billid"));
                bill.setConsumerName(rs.getString("consumerName"));
                bill.setMeterNumber(rs.getString("meterNumber"));
                bill.setConnectionType(rs.getString("connectionType"));
                bill.setBillDate(rs.getString("billDate"));
                bill.setUnitsConsumed(rs.getInt("unitsConsumed"));
                bill.setAmount(rs.getDouble("amount"));
                bill.setPaid(rs.getBoolean("paid"));

                list.add(bill);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}