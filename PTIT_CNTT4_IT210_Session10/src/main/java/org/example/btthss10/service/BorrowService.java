package org.example.btthss10.service;


import org.example.btthss10.model.BorrowRequest;
import org.example.btthss10.model.Device;
import org.example.btthss10.repository.FakeDatabase;

public class BorrowService {

    public boolean checkQuantity(int deviceId, int quantity) {
        Device d = FakeDatabase.devices.stream()
                .filter(x -> x.getId() == deviceId)
                .findFirst().orElse(null);

        return d != null && quantity <= d.getQuantity();
    }

    public boolean checkDate(BorrowRequest req) {
        return req.getEndDate().isAfter(req.getStartDate());
    }
}