package com.ess.repository;

import com.ess.Equipment;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class InMemoryEquipmentRepository implements EquipmentRepository {

    private final Map<Integer, Equipment> equipmentMap = new HashMap<>();

    @Override
    public void saveEquipment(Equipment eq){
        if (eq == null){
            throw new EquipmentNotFoundException("The equipment can't be null");
        }
        if (equipmentMap.containsKey(eq.getId())){
            throw new 
            DuplicateEquipmentException("The euipment ID already exists");
        }

        equipmentMap.put(eq.getId(), eq);
    }

    @Override
    Optional<Equipment> findEquipmentById(int id){
        return Optional.ofNullable(equipmentMap.get(id));
    }

    @Override
    List<Equipment> getAllEquipment(){
        return List.copyOf(equipmentMap.values());
    }

    @Override
    boolean deleteById(int id){
        return equipmentMap.remove(id) != null;
    }
 
}