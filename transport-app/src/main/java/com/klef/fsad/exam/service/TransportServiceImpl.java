package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Transport;
import com.klef.fsad.exam.repository.TransportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TransportServiceImpl implements TransportService {

    @Autowired
    private TransportRepository transportRepository;

    @Override
    public String addTransport(Transport transport) {
        transportRepository.save(transport);
        return "Transport Added Successfully";
    }

    @Override
    public String deleteTransport(String transportId) {
        if (transportRepository.existsById(transportId)) {
            transportRepository.deleteById(transportId);
            return "Transport Deleted Successfully";
        } else {
            return "Transport Not Found with ID: " + transportId;
        }
    }
}
