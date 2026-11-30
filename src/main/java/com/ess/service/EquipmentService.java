package com.ess.service;

import com.ess.Equipment;
import com.ess.EquipmentStatus;
import com.ess.repository.EquipmentRepository;

import java.util.Optional;
import java.util.List;

public class EquipmentService {
    private final EquipmentRepository equipmentRepo;
    
    public EquipmentService(EquipmentRepository repository) {
        this.equipmentRepo = repository;
    }

    public void addEquipment(Equipment equipment) {
        equipmentRepo.save(equipment);
    }

    public Optional<Equipment> findEquipment(int id){
        return equipmentRepo.findById(id);
    }

    public boolean deleteEquipment(int id){
        return equipmentRepo.deleteById(id);
    }

    public List<Equipment> getAllEquipment(){
        return equipmentRepo.findAll();
    }

    public boolean updateStatus(int id, EquipmentStatus newStatus){
        if (newStatus == null){
            throw new IllegalArgumentException("Input is invalid");
        }
        Optional<Equipment> foundEqt = equipmentRepo.findById(id);
        if (foundEqt.isEmpty()){
            return false;
        }
        foundEqt.get().setStatus(newStatus);
        return true;
    }

    public void displayAllEquipment(){
        for (Equipment eq: equipmentList){
            System.out.println(eq.toString());
        }
    }
}