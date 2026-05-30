package com.wipro.doctorhospital.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wipro.doctorhospital.dto.HospitalDto;
import com.wipro.doctorhospital.entity.Hospital;
import com.wipro.doctorhospital.service.IHospitalService;

@RestController
@RequestMapping("/hospitals")
public class HospitalController {

    @Autowired
    private IHospitalService hospitalService;

    @PostMapping("/add")
    public Hospital registerHospital(@RequestBody HospitalDto hospital) {
        return hospitalService.registerHospital(hospital);
    }

    @GetMapping("/viewHospitals")
    public List<Hospital> viewAllHospitals() {
        return hospitalService.viewAllHospitals();
    }

    @GetMapping("/getHospitalById/{id}")
    public Hospital getHospitalById(@PathVariable int id) {
        return hospitalService.getHospitalById(id);
    }

    @GetMapping("/searchHospital/location/{location}")
    public List<Hospital> searchHospitalByLocation(@PathVariable String location) {
        return hospitalService.searchHospitalByLocation(location);
    }

    @PutMapping("/changeHospital/{id}/{location}")
    public Hospital changeHospitalLocation(@PathVariable int id, @PathVariable String location) {
        return hospitalService.changeHospitalLocation(id, location);
    }

    @DeleteMapping("/deleteHospital/{id}")
    public String removeHospital(@PathVariable int id) {
        return hospitalService.removeHospital(id);
    }

    @GetMapping("/hospital/count")
    public Integer getHospitalCount() {
        return hospitalService.getHospitalCount();
    }
}