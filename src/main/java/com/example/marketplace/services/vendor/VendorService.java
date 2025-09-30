package com.example.marketplace.services.vendor;

import com.example.marketplace.dto.vendor.VendorDtoRequest;
import com.example.marketplace.dto.vendor.VendorDtoResponse;

import java.util.List;

public interface VendorService {
    VendorDtoResponse createVendor(VendorDtoRequest vendorDtoRequest);
    VendorDtoResponse updateVendor(Long id, VendorDtoRequest vendorDtoRequest);
    void deleteVendor(Long id);
    VendorDtoResponse getVendorById(Long id);
    List<VendorDtoResponse> getAllVendors();
}
