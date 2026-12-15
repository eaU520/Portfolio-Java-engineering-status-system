package com.ess.repository;

import com.ess.Equipment;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class InMemoryEquipmentRepositoryTest implements EquipmentRepository {

    private final Map<Integer, Equipment> equipmentMap = new HashMap<>();

    @Override
    public void saveEquipment(Equipment eq) {

    }

    @Override
    public Optional<Equipment> findEquipmentById(int id) {
        return Optional.empty();
    }

    @Override
    public List<Equipment> getAllEquipment() {
        return List.of();
    }

    @Override
    public boolean deleteById(int id) {
        return false;
    }
}