package com.ess.service;

import com.ess.Equipment;
import com.ess.EquipmentStatus;
import com.ess.exception.DuplicateEquipmentException;
import com.ess.repository.EquipmentRepository;

import java.util.Optional;
import java.util.List;

public class EquipmentService {
    private final EquipmentRepository equipmentRepo;
    
    public EquipmentService(EquipmentRepository repository) {
        this.equipmentRepo = repository;
    }

    public void addEquipment(Equipment equipment) throws IllegalArgumentException, DuplicateEquipmentException {
        if(equipment == null){
            throw new IllegalArgumentException();
        }else if(equipmentRepo.findEquipmentById(equipment.getId()).isPresent()){
            throw new DuplicateEquipmentException("Equipment with ID: " + equipment.getId() + " already exists");
        }else{
            equipmentRepo.saveEquipment(equipment);
        }
    }

    public Optional<Equipment> findEquipment(int id){
        return equipmentRepo.findEquipmentById(id);
    }

    public boolean deleteEquipment(int id){
        return equipmentRepo.deleteById(id);
    }

    public List<Equipment> getAllEquipment(){
        return equipmentRepo.getAllEquipment();
    }

    public boolean updateStatus(int id, EquipmentStatus newStatus){
        if (newStatus == null){
            throw new IllegalArgumentException("Input is invalid");
        }
        Optional<Equipment> foundEqt = equipmentRepo.findEquipmentById(id);
        if (foundEqt.isEmpty()){
            return false;
        }
        foundEqt.get().setEquipmentStatus(newStatus);
        return true;
    }

    public void displayAllEquipment(){
        for (Equipment eq: equipmentRepo.getAllEquipment()){
            System.out.println(eq.toString());
        }
    }
}