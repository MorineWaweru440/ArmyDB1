/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author Morine
 */
public class Soldier {
    
    private String name;
    private String rank;
    private int unitId;
    private int yearsOfService;

    // Constructor
    public Soldier(String name, String rank, int unitId, int yearsOfService) {
        this.name = name;
        this.rank = rank;
        this.unitId = unitId;
        this.yearsOfService = yearsOfService;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getRank() {
        return rank;
    }

    public int getUnitId() {
        return unitId;
    }

    public int getYearsOfService() {
        return yearsOfService;
    }

    // Optional: Setters if you want to change values later
    public void setName(String name) {
        this.name = name;
    }

    public void setRank(String rank) {
        this.rank = rank;
    }

    public void setUnitId(int unitId) {
        this.unitId = unitId;
    }

    public void setYearsOfService(int yearsOfService) {
        this.yearsOfService = yearsOfService;
    }
}
