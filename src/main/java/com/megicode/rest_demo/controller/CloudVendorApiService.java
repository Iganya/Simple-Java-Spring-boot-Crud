package com.megicode.rest_demo.controller;


import com.megicode.rest_demo.model.CloudVendor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cloudvendor")
public class CloudVendorApiService {
    CloudVendor cloudVendor;

    @GetMapping("{vendorId}")
    public CloudVendor getCloudVendorDetails(String vendorId){
        return cloudVendor;
    }

    @PostMapping
    public String createCloudVendor(@RequestBody CloudVendor cloudVendor){
        System.out.println("Updated version running...");
        this.cloudVendor = cloudVendor;
        return "Cloud Vendor created Successfully";
    }

    @PutMapping
    public String updateCloudVendor(@RequestBody CloudVendor cloudVendor){
        System.out.println("Updated version running...");
        this.cloudVendor = cloudVendor;
        return "Cloud Vendor updated Successfully";
    }

    @DeleteMapping("{vendorId}")
    public String deleteCloudVendor(String vendorId){
        this.cloudVendor = null;
        return "Cloud Vendor deleted Successfully";
    }
}
