package org.example.btthss10.repository;


import org.example.btthss10.model.Device;

import java.util.ArrayList;
import java.util.List;

public class FakeDatabase {

    public static List<Device> devices = new ArrayList<>();

    static {
        devices.add(new Device(1, "Màn hình", 5));
        devices.add(new Device(2, "Cáp HDMI", 10));
    }
}
//KHÔNG yêu cầu database thật (MySQL, SQL Server, …).Chỉ tập trung: Spring MVC + Validation + Flow
// Vì vậy dùng FakeDatabase là cách đơn giản nhất để mô phỏng dữ liệu
//Một cái List trong RAM;Giống database nhưng không lưu thật;Mỗi lần restart server → mất dữ liệu